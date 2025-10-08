package az0;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.MultiTouchImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f10435e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f10436f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f10435e = wVar;
        this.f10436f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f10435e, this.f10436f, continuation);
        sVar.f10434d = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f10434d;
        StringBuilder sb6 = new StringBuilder("load bitmap finish >> height: ");
        h0 h0Var = this.f10436f;
        sb6.append(((Bitmap) h0Var.f292782d).getHeight());
        sb6.append(" width: ");
        sb6.append(((Bitmap) h0Var.f292782d).getWidth());
        String string = sb6.toString();
        w wVar = this.f10435e;
        wVar.f(string);
        boolean zH = y0.h(x0Var);
        f0 f0Var = f0.f319900a;
        if (!zH) {
            wVar.g("load bitmap job is cancel");
            return f0Var;
        }
        r rVar = (r) wVar.a(r.class);
        int width = ((Bitmap) h0Var.f292782d).getWidth();
        int height = ((Bitmap) h0Var.f292782d).getHeight();
        rVar.f("onThumbShowToChangeTagViewLocation >> width: " + width + " thumbHeight: " + height);
        rVar.f10431m = height;
        rVar.f10430l = width;
        zy0.f fVar = rVar.f10428j;
        if (fVar != null) {
            int iB = fVar.b();
            rVar.f("onGetLocationCallback >> bottomHeight: " + iB);
            rVar.k(iB);
        }
        MultiTouchImageView multiTouchImageView = wVar.f10441f;
        if (multiTouchImageView == null) {
            kotlin.jvm.internal.o.o("thumbView");
            throw null;
        }
        multiTouchImageView.setEnableHorLongBmpMode(true);
        MultiTouchImageView multiTouchImageView2 = wVar.f10441f;
        if (multiTouchImageView2 == null) {
            kotlin.jvm.internal.o.o("thumbView");
            throw null;
        }
        int width2 = ((Bitmap) h0Var.f292782d).getWidth();
        int height2 = ((Bitmap) h0Var.f292782d).getHeight();
        multiTouchImageView2.f186055o = width2;
        multiTouchImageView2.f186056p = height2;
        MultiTouchImageView multiTouchImageView3 = wVar.f10441f;
        if (multiTouchImageView3 != null) {
            multiTouchImageView3.setImageBitmap((Bitmap) h0Var.f292782d);
            return f0Var;
        }
        kotlin.jvm.internal.o.o("thumbView");
        throw null;
    }
}
