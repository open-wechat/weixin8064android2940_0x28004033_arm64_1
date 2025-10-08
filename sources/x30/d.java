package x30;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import lq1.v;
import oh5.f0;

/* loaded from: classes7.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f419700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k30.g f419701e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i30.b f419702f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f419703g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f419704h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k30.g gVar, i30.b bVar, long j16, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f419701e = gVar;
        this.f419702f = bVar;
        this.f419703g = j16;
        this.f419704h = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f419701e, this.f419702f, this.f419703g, this.f419704h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419700d;
        k30.g gVar = this.f419701e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVarA = r.f419768f.a();
            this.f419700d = 1;
            obj = rVarA.Q3(gVar, this.f419702f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        k30.h hVar = (k30.h) obj;
        ((HashMap) gVar.f285960h).put("send_result_type", hVar.f285962a.toString());
        ((HashMap) gVar.f285960h).put("send_total_cost", new Long(SystemClock.elapsedRealtime() - this.f419703g));
        boolean zOb = ((kq1.a) ((v) n0.c(v.class))).ob(32785, gVar.f285960h, 10);
        k30.i iVar = k30.i.f285966d;
        k30.i iVar2 = hVar.f285962a;
        if ((iVar2 != iVar && iVar2 != k30.i.f285967e) || zOb) {
            ((kq1.a) ((v) n0.c(v.class))).lc(gVar.f285961i, gVar.f285960h, 32785);
            m2.j("MicroMsg.ImgUpload.MsgImgAsyncSendFSC", "report " + gVar.f285961i + ' ' + gVar.f285960h, null);
        }
        this.f419700d = 2;
        if (this.f419704h.emit(hVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
