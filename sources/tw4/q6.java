package tw4;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class q6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f367765d;

    /* renamed from: e */
    public final /* synthetic */ s6 f367766e;

    public q6(s6 s6Var, View view) {
        this.f367766e = s6Var;
        this.f367765d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367766e.f367791d.C.f(((TextView) this.f367765d).getText().toString());
    }
}
