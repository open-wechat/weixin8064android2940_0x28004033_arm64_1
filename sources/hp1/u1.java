package hp1;

import android.widget.Toast;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.c60;
import wq4.v35;

/* loaded from: classes10.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toast f264097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v35 f264098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c60 f264099f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264100g;

    public u1(CollectMainUI collectMainUI, Toast toast, v35 v35Var, c60 c60Var) {
        this.f264100g = collectMainUI;
        this.f264097d = toast;
        this.f264098e = v35Var;
        this.f264099f = c60Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f264097d.cancel();
        CollectMainUI collectMainUI = this.f264100g;
        v35 v35Var = this.f264098e;
        if (v35Var != null) {
            int i16 = CollectMainUI.Y1;
            collectMainUI.i7(v35Var);
        }
        c60 c60Var = this.f264099f;
        if (c60Var != null) {
            int i17 = CollectMainUI.Y1;
            collectMainUI.j7(c60Var);
        }
    }
}
