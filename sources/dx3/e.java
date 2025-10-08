package dx3;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import pw3.q0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f216962d;

    /* renamed from: e, reason: collision with root package name */
    public Object f216963e;

    /* renamed from: f, reason: collision with root package name */
    public Object f216964f;

    /* renamed from: g, reason: collision with root package name */
    public int f216965g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f216966h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q84 f216967i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z16, q84 q84Var, Continuation continuation) {
        super(2, continuation);
        this.f216966h = z16;
        this.f216967i = q84Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        e eVar = new e(this.f216966h, this.f216967i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        Object objInvokeSuspend = ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strI;
        int i16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f216965g;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f216966h;
            q84 q84Var = this.f216967i;
            String strW = z16 ? pw3.x0.W(q84Var) : pw3.x0.L(q84Var);
            if (z16) {
                strI = i1.t(q84Var);
            } else {
                strI = w6.i(f6.d(l4.ga(), q84Var.f408099d) + strW, false);
            }
            if (w6.k(strI)) {
                m2.e("MicroMsg.SnsImageLoader", "getImagePathFromMedia fileExists path:" + strI, null);
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
                return strI;
            }
            q0 q0Var = new q0(q84Var);
            if (z16) {
                q0Var.d(1);
                i16 = q84Var.f408100e == 6 ? 5 : 1;
            } else {
                q0Var.d(3);
                i16 = 2;
            }
            q0Var.e(q84Var.f408099d);
            m0 m0VarZb = l4.Zb();
            m2.j("MicroMsg.SnsImageLoader", "start downloading mediaId=" + q84Var.f408099d, null);
            m0VarZb.d(q84Var, i16, q0Var, com.tencent.mm.storage.w6.f183861g);
            this.f216962d = strI;
            this.f216963e = m0VarZb;
            this.f216964f = q84Var;
            this.f216965g = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            d dVar = new d(q84Var, strI, m0VarZb, rVar);
            m0VarZb.c(dVar);
            rVar.l(new c(m0VarZb, dVar));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
                return aVar;
            }
        } else {
            if (i17 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImagePathFromMedia$2");
        return obj;
    }
}
