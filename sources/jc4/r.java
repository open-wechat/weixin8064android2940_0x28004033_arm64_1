package jc4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fn0.b f279223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(fn0.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f279223d = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f279223d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kk3.c0 c0Var = kk3.c0.f290904a;
        String videoPath = this.f279223d.f231923a;
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        if (!j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true)) {
            return null;
        }
        String strH = s63.d.h("mp4");
        m2.j("MicroMsg.MediaFileUtil", "auto save " + videoPath + " exportPath " + strH, videoPath, strH);
        ((m70.g) ((n70.b0) n0.c(n70.b0.class))).fa(a3.f181960a, videoPath, strH);
        mt4.c.f(strH, a3.f181960a);
        return strH;
    }
}
