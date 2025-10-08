package r55;

import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f342619d;

    public e(t tVar) {
        this.f342619d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        kk.a("SelectableTextHelper", "dismiss all runnable.", new Object[0]);
        q qVar = this.f342619d.R;
        if (qVar != null) {
            qVar.a();
        }
    }
}
