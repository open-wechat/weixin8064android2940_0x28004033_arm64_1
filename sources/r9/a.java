package r9;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import w3.p;

/* loaded from: classes12.dex */
public class a extends p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f343403a;

    public a(Chip chip) {
        this.f343403a = chip;
    }

    @Override // w3.p
    public void c(int i16) {
    }

    @Override // w3.p
    public void d(Typeface typeface) {
        Chip chip = this.f343403a;
        chip.setText(chip.getText());
        chip.requestLayout();
        chip.invalidate();
    }
}
