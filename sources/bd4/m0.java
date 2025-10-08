package bd4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f14582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14584f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ImageView imageView, View view, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f14582d = imageView;
        this.f14583e = view;
        this.f14584f = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f14582d, this.f14583e, this.f14584f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f14583e.getResources(), this.f14584f);
        bitmapDrawable.setAlpha(x61.a1.CTRL_INDEX);
        bitmapDrawable.setFilterBitmap(true);
        this.f14582d.setBackground(bitmapDrawable);
        return oh5.f0.f319900a;
    }
}
