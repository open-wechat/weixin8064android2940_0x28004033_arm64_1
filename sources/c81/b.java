package c81;

import com.tencent.mm.ui.tools.m5;
import wq4.jg3;

/* loaded from: classes6.dex */
public class b implements w80.f2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20659d;

    public b(m mVar) {
        this.f20659d = mVar;
    }

    @Override // w80.f2
    public void B(String str, jg3 jg3Var) {
        m mVar = this.f20659d;
        m5 m5Var = mVar.f20728h;
        if (m5Var == null || !m5Var.f197254e.i()) {
            return;
        }
        mVar.f20650d.runOnUiThread(new e(mVar));
    }
}
