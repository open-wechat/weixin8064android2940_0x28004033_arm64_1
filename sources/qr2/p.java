package qr2;

import com.tencent.mm.sdk.platformtools.m2;
import jt.r0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nd4.m0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ t f339351d;

    /* renamed from: e */
    public final /* synthetic */ boolean f339352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f339351d = tVar;
        this.f339352e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f339351d, this.f339352e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rr2.m mVar = this.f339351d.f339363m;
        if (mVar != null) {
            boolean z16 = this.f339352e;
            mVar.m0(z16 ? 3 : 4);
            mVar.x0(z16 ? "Speaker" : "Receiver", 20);
            m2.j("MicroMsg.Voip.NewVoipMgr", "onSpeakerStateChanged, isSpeakerOn: %b", Boolean.valueOf(z16));
            m0 m0Var = (m0) mVar.f166321d;
            m0Var.getClass();
            if (tl3.f0.h()) {
                if (m0Var.C) {
                    m0Var.f310471s = z16 ? new r0(1, null, 0, 6, null) : new r0(2, null, 0, 6, null);
                    m0Var.f310470r = z16 ? new r0(1, null, 0, 6, null) : new r0(2, null, 0, 6, null);
                } else {
                    m0Var.f310471s = z16 ? new r0(1, null, 0, 6, null) : new r0(2, null, 0, 6, null);
                }
            }
            if (z16) {
                m0Var.l(1, true);
            } else {
                m0Var.l(2, true);
            }
            m0Var.f310468p = true;
        }
        return f0.f319900a;
    }
}
