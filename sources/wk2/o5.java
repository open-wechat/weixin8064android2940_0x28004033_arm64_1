package wk2;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u5 f393011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(u5 u5Var) {
        super(0);
        this.f393011d = u5Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = (ImageView) this.f393011d.f393100i.findViewById(R.id.muh);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = is4.a.a(imageView.getContext(), 16.0f);
        }
        return imageView;
    }
}
