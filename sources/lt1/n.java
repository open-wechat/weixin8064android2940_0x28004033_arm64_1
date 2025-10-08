package lt1;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpringLuckyEggActivity f300373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f300374f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mv0.d0 f300375g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(SpringLuckyEggActivity springLuckyEggActivity, String str, mv0.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f300373e = springLuckyEggActivity;
        this.f300374f = str;
        this.f300375g = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f300373e, this.f300374f, this.f300375g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300372d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293216c;
            m mVar = new m(this.f300374f, this.f300375g, null);
            this.f300372d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, mVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        SpringLuckyEggActivity springLuckyEggActivity = this.f300373e;
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300395h.setImageBitmap(bitmap);
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            z zVar2 = springLuckyEggActivity.f92064g;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = zVar2.f300395h.getLayoutParams();
            float width = bitmap.getWidth() / bitmap.getHeight();
            if (springLuckyEggActivity.f92064g == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            layoutParams.height = (int) (r7.f300395h.getWidth() / width);
            z zVar3 = springLuckyEggActivity.f92064g;
            if (zVar3 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar3.f300395h.requestLayout();
        }
        return oh5.f0.f319900a;
    }
}
