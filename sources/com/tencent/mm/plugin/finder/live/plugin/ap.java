package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ap extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(nr nrVar) {
        super(0);
        this.f106006d = nrVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "onTouch", null);
        nr nrVar = this.f106006d;
        nrVar.P1();
        nrVar.R1();
        Context context = nrVar.T;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).hideVKB();
        nrVar.C1(true);
        return oh5.f0.f319900a;
    }
}
