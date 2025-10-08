package gv;

import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.event.OnBrandServiceEvent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cv.g2;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fv.x f256251d;

    /* renamed from: e */
    public final /* synthetic */ f0 f256252e;

    /* renamed from: f */
    public final /* synthetic */ g2 f256253f;

    /* renamed from: g */
    public final /* synthetic */ int f256254g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(fv.x xVar, f0 f0Var, g2 g2Var, int i16) {
        super(0);
        this.f256251d = xVar;
        this.f256252e = f0Var;
        this.f256253f = g2Var;
        this.f256254g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        fv.x xVar = fv.x.f233753f;
        f0 f0Var = this.f256252e;
        fv.x xVar2 = this.f256251d;
        if (xVar2 == xVar || xVar2 == fv.x.f233752e) {
            f0Var.ga(11);
        }
        g2 g2Var = this.f256253f;
        g2Var.getClass();
        lf0.g gVar = new lf0.g();
        gVar.p("sessionId", g2Var.f206221a);
        gVar.h("unreadMsgCount", g2Var.f206222b);
        gVar.h("unExposeMsgCount", g2Var.f206223c);
        gVar.h("unValidExposeMsgCount", g2Var.f206224d);
        gVar.h("unreadMsgTimeStampList", g2Var.f206225e);
        gVar.h("covBoxIndex", g2Var.f206226f);
        gVar.h("digestMsgBizUin", g2Var.f206227g);
        gVar.h("digestMsgId", g2Var.f206228h);
        gVar.h("digestMsgIdx", g2Var.f206229i);
        gVar.h("digestWording", g2Var.f206230j);
        gVar.h("eventName", xVar2.f233756d);
        gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f256254g);
        gVar.p("mbReceiveTimeStamp", System.currentTimeMillis());
        v0 v0Var = f0Var.f256284e;
        if (v0Var != null) {
            OnBrandServiceEvent onBrandServiceEvent = new OnBrandServiceEvent();
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            v0Var.d0(onBrandServiceEvent.f139165d, string);
        }
        ((rd5.t0) rd5.t0.f344539d).p(new e0(xVar2, f0Var));
        return oh5.f0.f319900a;
    }
}
