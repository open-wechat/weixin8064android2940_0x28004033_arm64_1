package bd4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f14624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f14626f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14627g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ImageView imageView, View view, View view2, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f14624d = imageView;
        this.f14625e = view;
        this.f14626f = view2;
        this.f14627g = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f14624d, this.f14625e, this.f14626f, this.f14627g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImageView imageView = this.f14624d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        View view = this.f14626f;
        layoutParams.width = view.getWidth();
        layoutParams.height = view.getHeight();
        imageView.setLayoutParams(layoutParams);
        View view2 = this.f14625e;
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        layoutParams2.width = view.getWidth();
        layoutParams2.height = view.getHeight();
        view2.setLayoutParams(layoutParams2);
        view2.setBackground(new BitmapDrawable(view.getResources(), this.f14627g));
        return oh5.f0.f319900a;
    }
}
