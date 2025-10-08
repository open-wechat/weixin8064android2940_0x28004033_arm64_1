package dt;

import android.text.SpannableString;
import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class x0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f215923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpannableString f215924e;

    public x0(TextView textView, SpannableString spannableString) {
        this.f215923d = textView;
        this.f215924e = spannableString;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f215923d.setText(this.f215924e);
    }
}
