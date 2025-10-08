package xf4;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f423068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f423069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f423070f;

    public i(boolean z16, TextView textView, Context context) {
        this.f423068d = z16;
        this.f423069e = textView;
        this.f423070f = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView;
        if (this.f423068d && (textView = this.f423069e) != null && eo.h.c(28)) {
            textView.requestFocus();
        }
        ((MMActivity) this.f423070f).showVKB();
    }
}
