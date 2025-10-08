package q03;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f332067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f332068e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ImageView imageView, h0 h0Var) {
        super(0);
        this.f332067d = imageView;
        this.f332068e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f332067d;
        imageView.setVisibility(8);
        ViewParent parent = imageView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(imageView);
        }
        imageView.setImageDrawable(null);
        h0 h0Var = this.f332068e;
        Object obj = h0Var.f292782d;
        kotlin.jvm.internal.o.d(obj);
        if (!((Bitmap) obj).isRecycled()) {
            Object obj2 = h0Var.f292782d;
            kotlin.jvm.internal.o.d(obj2);
            ((Bitmap) obj2).recycle();
        }
        h0Var.f292782d = null;
        m2.j("LiteAppMultiTaskHelper", "coverBitmapToAvoidWhiteScreen remove coverBitmap", null);
        return f0.f319900a;
    }
}
