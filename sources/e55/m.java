package e55;

import android.view.ActionMode;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f218838d;

    public m(e0 e0Var) {
        this.f218838d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f218838d;
        if (e0Var.f218741a0) {
            e0Var.F();
        }
        ActionMode actionMode = e0Var.f218743c;
        if (actionMode != null) {
            actionMode.hide(0L);
            m2.j("cmEdit.Editor", "mTextActionMode.hide(0)", null);
        }
    }
}
