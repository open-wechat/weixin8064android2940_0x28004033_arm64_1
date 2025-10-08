package k83;

import android.widget.TextView;

/* loaded from: classes13.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f287608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f287609e;

    public s1(u1 u1Var, String str) {
        this.f287608d = u1Var;
        this.f287609e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f287609e;
        if (str == null) {
            str = "";
        }
        u1 u1Var = this.f287608d;
        u1Var.b(str);
        u1Var.e().setVisibility(8);
        TextView textView = u1Var.f287627b;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
