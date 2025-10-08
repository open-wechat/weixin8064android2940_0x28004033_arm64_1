package q9;

import android.graphics.drawable.GradientDrawable;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import s0.b;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialCardView f333704a;

    /* renamed from: b, reason: collision with root package name */
    public int f333705b;

    /* renamed from: c, reason: collision with root package name */
    public int f333706c;

    public a(MaterialCardView materialCardView) {
        this.f333704a = materialCardView;
    }

    public final void a() {
        MaterialCardView materialCardView = this.f333704a;
        materialCardView.f6063f.set(materialCardView.getContentPaddingLeft() + this.f333706c, materialCardView.getContentPaddingTop() + this.f333706c, materialCardView.getContentPaddingRight() + this.f333706c, materialCardView.getContentPaddingBottom() + this.f333706c);
        ((b) CardView.f6060m).c(materialCardView.f6065h);
    }

    public void b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        MaterialCardView materialCardView = this.f333704a;
        gradientDrawable.setCornerRadius(materialCardView.getRadius());
        int i16 = this.f333705b;
        if (i16 != -1) {
            gradientDrawable.setStroke(this.f333706c, i16);
        }
        materialCardView.setForeground(gradientDrawable);
    }
}
