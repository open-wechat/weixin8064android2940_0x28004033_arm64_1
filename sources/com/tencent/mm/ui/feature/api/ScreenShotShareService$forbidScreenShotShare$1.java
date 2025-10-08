package com.tencent.mm.ui.feature.api;

import a15.a1;
import a15.c0;
import android.content.Context;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vr.b2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/ui/feature/api/ScreenShotShareService$forbidScreenShotShare$1", "Landroidx/lifecycle/f;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ScreenShotShareService$forbidScreenShotShare$1 implements f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f195485d;

    public ScreenShotShareService$forbidScreenShotShare$1(a1 a1Var) {
        this.f195485d = a1Var;
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onDestroy(y owner) {
        o.g(owner, "owner");
        m2.j(a1.f577r, "forbidScreenShotShare, registerScreenShotCallback", null);
        b2 b2Var = (b2) n0.c(b2.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((c0) b2Var).aa(context, this.f195485d);
    }
}
