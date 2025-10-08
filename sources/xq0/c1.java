package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJRecordingFinishInfo f426255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MJRecordingFinishInfo mJRecordingFinishInfo, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f426255d = mJRecordingFinishInfo;
        this.f426256e = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f426255d, this.f426256e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c1 c1Var = (c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJRecordingFinishInfo mJRecordingFinishInfo = this.f426255d;
        if (mJRecordingFinishInfo != null) {
            e1 e1Var = this.f426256e;
            c0 c0Var = e1Var.f426321f;
            if (c0Var != null) {
                boolean z16 = e1Var.f426322g;
                jr0.u5 u5Var = (jr0.u5) c0Var;
                di5.p pVar = u5Var.f282934a;
                vt2 vt2VarX = u5Var.f282935b.X(mJRecordingFinishInfo, jr0.w.f282985d);
                MJCamMusicDesc mJCamMusicDesc = u5Var.f282935b.Q;
                pVar.invoke(new cr0.j(0, z16, mJRecordingFinishInfo, vt2VarX, mJCamMusicDesc != null ? mJCamMusicDesc.getMusicID() : null, u5Var.f282935b.R, mJRecordingFinishInfo.f29335f), Boolean.FALSE);
            }
        } else {
            c0 c0Var2 = this.f426256e.f426321f;
            if (c0Var2 != null) {
                ((jr0.u5) c0Var2).f282934a.invoke(null, Boolean.FALSE);
            }
        }
        this.f426256e.f426321f = null;
        return oh5.f0.f319900a;
    }
}
