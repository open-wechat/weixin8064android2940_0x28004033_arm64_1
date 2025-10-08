package com.tencent.mm.plugin.appbrand.video.player.thumb;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f85642d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        try {
            o oVar = o.f85643a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            oVar.d(context, true, false);
            z16 = true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrand.ThumbPlayerInitLogic", th6, "initializer#isThumbPlayerAvailable, initIfNeed fail", new Object[0]);
        }
        return Boolean.valueOf(z16);
    }
}
