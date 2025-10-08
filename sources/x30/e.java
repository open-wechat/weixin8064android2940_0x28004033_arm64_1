package x30;

import android.os.SystemClock;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.f3;
import com.tencent.mm.storage.g3;
import com.tencent.mm.vfs.w6;
import d30.o0;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f419705d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419706e;

    /* renamed from: f, reason: collision with root package name */
    public int f419707f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k30.g f419708g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f419709h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f419710i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k30.g gVar, f fVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f419708g = gVar;
        this.f419709h = fVar;
        this.f419710i = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f419708g, this.f419709h, this.f419710i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j16;
        i30.a aVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f419707f;
        k30.g gVar = this.f419708g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("sendRawImgAsync[");
            sb6.append(gVar.f285958f);
            sb6.append("] imgPath:");
            String str = gVar.f285953a;
            sb6.append(str);
            sb6.append(" compressType:");
            sb6.append(gVar.f285954b);
            m2.j("MicroMsg.ImgUpload.MsgImgAsyncSendFSC", sb6.toString(), null);
            r.f419768f.a().K3(new k30.c(gVar, k30.d.f285937d));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Map map = gVar.f285960h;
            String str2 = gVar.f285958f;
            ((HashMap) map).put("send_id", str2);
            ((HashMap) map).put("send_img_path", str);
            ((HashMap) map).put("send_img_length", new Long(w6.l(str)));
            ((HashMap) map).put("send_inner_version", new Integer(47));
            ((HashMap) map).put("send_compress_type", new Integer(gVar.f285954b));
            f3 f3Var = g3.f183404a;
            ((HashMap) map).put("send_from_user_type", f3Var.a(gVar.f285955c));
            String str3 = gVar.f285956d;
            ((HashMap) map).put("send_to_user_type", f3Var.a(str3));
            o0 o0Var = gVar.f285957e;
            ((HashMap) map).put("send_source", new Integer(o0Var.f207679a));
            ((HashMap) map).put("send_rotate", new Integer(gVar.f285959g));
            i30.a aVar3 = new i30.a(str, gVar.f285954b, str3, o0Var);
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            aVar3.f266527e = str2;
            aVar3.f266529g = null;
            aVar3.f266530h = o0Var.f207697s;
            v30.e eVarA = v30.e.f377995f.a();
            this.f419706e = aVar3;
            this.f419705d = jElapsedRealtime;
            this.f419707f = 1;
            Object objI3 = eVarA.I3(aVar3, this);
            if (objI3 == aVar2) {
                return aVar2;
            }
            j16 = jElapsedRealtime;
            aVar = aVar3;
            obj = objI3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j17 = this.f419705d;
            aVar = (i30.a) this.f419706e;
            ResultKt.throwOnFailure(obj);
            j16 = j17;
        }
        i30.b bVar = (i30.b) obj;
        ((HashMap) gVar.f285960h).putAll(aVar.f266528f);
        ((HashMap) gVar.f285960h).put("send_prepare_cost", new Long(SystemClock.elapsedRealtime() - j16));
        us4.i.d((SequenceLifecycleScope) ((oh5.n) this.f419709h.f419711f).getValue(), null, new d(this.f419708g, bVar, j16, this.f419710i, null), 1, null);
        return f0.f319900a;
    }
}
