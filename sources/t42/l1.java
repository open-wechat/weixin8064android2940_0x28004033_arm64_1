package t42;

import android.text.Layout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f361060d;

    /* renamed from: e */
    public final /* synthetic */ d2 f361061e;

    public l1(TextView textView, d2 d2Var) {
        this.f361060d = textView;
        this.f361061e = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Layout layout;
        int ellipsisCount = 0;
        TextView textView = this.f361060d;
        if (textView != null && (layout = textView.getLayout()) != null) {
            ellipsisCount = layout.getEllipsisCount(0);
        }
        if (ellipsisCount > 0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f361061e.j(), "bindBigCard: infoAfterWording is empty", null);
        }
    }
}
