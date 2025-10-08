package i22;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class e extends b22.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.k
    public void J3() {
    }

    @Override // b22.k
    public void K3(boolean z16) {
        super.K3(z16);
        ViewGroup viewGroup = this.f11274i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ImageView imageView = this.f11272g;
        if (imageView != null) {
            imageView.setBackgroundColor(getResources().getColor(R.color.aaz));
        }
    }
}
