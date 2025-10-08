package b92;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class p implements i82.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13342a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13343b;

    public p(KTVInteractiveWidget kTVInteractiveWidget, Context context) {
        this.f13342a = kTVInteractiveWidget;
        this.f13343b = context;
    }

    @Override // i82.h
    public void a(String giftId, int i16, String str) {
        r82.r rVar;
        kotlin.jvm.internal.o.g(giftId, "giftId");
        m2.j("KTVInteractiveWidget", "on gift batch send, giftId: " + giftId + ", batchNum: " + i16, null);
        KTVInteractiveWidget kTVInteractiveWidget = this.f13342a;
        ka2.w wVar = kTVInteractiveWidget.f105783r;
        if (wVar != null && (rVar = (r82.r) wVar.T0(r82.r.class)) != null) {
            rVar.P3(2, giftId, i16);
        }
        k82.l1 l1Var = kTVInteractiveWidget.f105790y;
        if (l1Var != null) {
            l1Var.f287199e.dismiss();
        }
        if (KTVInteractiveWidget.a(kTVInteractiveWidget, this.f13343b, i16, giftId)) {
            KTVInteractiveWidget.b(kTVInteractiveWidget, giftId, i16);
        }
    }

    @Override // i82.h
    public void b(ViewGroup view, String giftId) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftId, "giftId");
    }

    @Override // i82.h
    public void c(ViewGroup view, String giftId, boolean z16, z52.h hVar, boolean z17) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftId, "giftId");
    }

    @Override // i82.h
    public void d(ViewGroup view, String giftId) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftId, "giftId");
    }

    @Override // i82.h
    public void f(ViewGroup view, z52.h giftInfo) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
    }
}
