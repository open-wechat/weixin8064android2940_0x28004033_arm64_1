package tw4;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class r6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f367779d;

    /* renamed from: e */
    public final /* synthetic */ s6 f367780e;

    public r6(s6 s6Var, View view) {
        this.f367780e = s6Var;
        this.f367779d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367780e.f367791d.C.f(((TextView) this.f367779d).getText().toString());
    }
}
