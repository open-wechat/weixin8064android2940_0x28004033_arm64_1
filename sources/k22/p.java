package k22;

import android.graphics.Bitmap;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f285828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f285829e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s0 s0Var, Bitmap bitmap) {
        super(0);
        this.f285828d = s0Var;
        this.f285829e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = (ImageView) this.f285828d.itemView.findViewById(R.id.t3g);
        if (imageView != null) {
            imageView.setImageBitmap(this.f285829e);
        }
        return f0.f319900a;
    }
}
