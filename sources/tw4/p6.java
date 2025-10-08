package tw4;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class p6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f367753d;

    /* renamed from: e */
    public final /* synthetic */ s6 f367754e;

    public p6(s6 s6Var, View view) {
        this.f367754e = s6Var;
        this.f367753d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367754e.f367791d.C.h(((TextView) this.f367753d).getText().toString());
    }
}
