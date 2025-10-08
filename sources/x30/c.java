package x30;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.f3;
import com.tencent.mm.storage.g3;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import lq1.v;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f419695d;

    /* renamed from: e, reason: collision with root package name */
    public int f419696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k30.g f419697f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h30.l f419698g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f419699h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k30.g gVar, h30.l lVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f419697f = gVar;
        this.f419698g = lVar;
        this.f419699h = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f419697f, this.f419698g, this.f419699h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419696e;
        k30.g gVar = this.f419697f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImgUpload.MsgImgAsyncSendFSC", "sendRawImgAsyncWithPreBuild[" + gVar.f285958f + "] imgPath:" + gVar.f285953a + " compressType:" + gVar.f285954b, null);
            jElapsedRealtime = SystemClock.elapsedRealtime();
            ((HashMap) gVar.f285960h).put("send_id", gVar.f285958f);
            ((HashMap) gVar.f285960h).put("send_img_path", gVar.f285953a);
            ((HashMap) gVar.f285960h).put("send_img_length", new Long(w6.l(gVar.f285953a)));
            ((HashMap) gVar.f285960h).put("send_inner_version", new Integer(47));
            ((HashMap) gVar.f285960h).put("send_compress_type", new Integer(gVar.f285954b));
            Map map = gVar.f285960h;
            f3 f3Var = g3.f183404a;
            ((HashMap) map).put("send_from_user_type", f3Var.a(gVar.f285955c));
            ((HashMap) gVar.f285960h).put("send_to_user_type", f3Var.a(gVar.f285956d));
            ((HashMap) gVar.f285960h).put("send_source", new Integer(gVar.f285957e.f207679a));
            ((HashMap) gVar.f285960h).put("send_rotate", new Integer(gVar.f285959g));
            h30.l lVar = this.f419698g;
            i30.b bVar = new i30.b(w6.k(lVar.f258669f) ? i30.c.f266533d : i30.c.f266538i);
            bVar.f266532b = lVar;
            r rVarA = r.f419768f.a();
            this.f419695d = jElapsedRealtime;
            this.f419696e = 1;
            obj = rVarA.Q3(gVar, bVar, this);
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
            jElapsedRealtime = this.f419695d;
            ResultKt.throwOnFailure(obj);
        }
        k30.h hVar = (k30.h) obj;
        ((HashMap) gVar.f285960h).put("send_result_type", hVar.f285962a.toString());
        ((HashMap) gVar.f285960h).put("send_total_cost", new Long(SystemClock.elapsedRealtime() - jElapsedRealtime));
        boolean zOb = ((kq1.a) ((v) n0.c(v.class))).ob(32785, gVar.f285960h, 10);
        k30.i iVar = k30.i.f285966d;
        k30.i iVar2 = hVar.f285962a;
        if ((iVar2 != iVar && iVar2 != k30.i.f285967e) || zOb) {
            ((kq1.a) ((v) n0.c(v.class))).lc(gVar.f285961i, gVar.f285960h, 32785);
            m2.j("MicroMsg.ImgUpload.MsgImgAsyncSendFSC", "report: " + gVar.f285961i + ' ' + gVar.f285960h, null);
        }
        this.f419696e = 2;
        if (this.f419699h.emit(hVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
