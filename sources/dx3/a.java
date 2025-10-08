package dx3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import cw3.q0;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class a extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f216949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f216950e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f216951f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(q84 q84Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f216950e = q84Var;
        this.f216951f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        a aVar = new a(this.f216950e, this.f216951f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        Object objInvokeSuspend = ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f216949d;
        boolean z16 = this.f216951f;
        q84 q84Var = this.f216950e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f216949d = 1;
            SnsMethodCalculate.markStartTimeMs("getImagePathFromMedia", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
            Object objG = kotlinx.coroutines.l.g(p1.f293216c, new e(z16, q84Var, null), this);
            SnsMethodCalculate.markEndTimeMs("getImagePathFromMedia", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion");
            if (objG == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
                return aVar;
            }
            obj = objG;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (!w6.k(str)) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
            return null;
        }
        if (z16) {
            Bitmap bitmapS = ((i1) q0.d()).s(q84Var);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
            return bitmapS;
        }
        Bitmap bitmapP = ((i1) q0.d()).p(str, q84Var.f408099d);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.SnsImageLoader$Companion$getImageFromMedia$2");
        return bitmapP;
    }
}
