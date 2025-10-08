package s0;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;

/* loaded from: classes12.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public Drawable f351260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardView f351261b;

    public a(CardView cardView) {
        this.f351261b = cardView;
    }

    public void a(int i16, int i17, int i18, int i19) {
        CardView cardView = this.f351261b;
        cardView.f6064g.set(i16, i17, i18, i19);
        Rect rect = cardView.f6063f;
        super/*android.view.View*/.setPadding(i16 + rect.left, i17 + rect.top, i18 + rect.right, i19 + rect.bottom);
    }
}
