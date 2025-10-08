package androidx.appcompat.app;

import android.view.View;
import g4.g2;

/* loaded from: classes12.dex */
public class w0 implements g2 {

    /* renamed from: a */
    public final /* synthetic */ y0 f5081a;

    public w0(y0 y0Var) {
        this.f5081a = y0Var;
    }

    @Override // g4.g2
    public void a(View view) {
        ((View) this.f5081a.f5094e.getParent()).invalidate();
    }
}
