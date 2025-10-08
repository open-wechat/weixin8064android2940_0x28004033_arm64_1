package sf2;

import android.graphics.Bitmap;
import com.tencent.mm.ui.oj;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w5 f355520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355521f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(w5 w5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f355520e = w5Var;
        this.f355521f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p5(this.f355520e, this.f355521f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355519d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f355519d = 1;
            this.f355520e.getClass();
            Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.q(this.f355521f, 4, 4, false, false);
            if (bitmapQ == null || bitmapQ.isRecycled()) {
                obj = new Integer(-1);
            } else {
                b5.i iVar = new b5.f(bitmapQ).b().f12534d;
                Integer num = iVar != null ? new Integer(iVar.f12524d) : null;
                int i17 = oj.c(bitmapQ, 4, 4)[0];
                int iIntValue = num != null ? num.intValue() : i17;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SetProfileCoverViewModel", "rgbColor domainRgb:" + num + "  bgRgb:" + i17, null);
                int i18 = (int) (((float) 255) * 0.0f);
                int i19 = i18 > 0 ? i18 : 0;
                obj = new Integer(((255 > i19 ? i19 : 255) << 24) + (iIntValue & 16777215));
            }
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
