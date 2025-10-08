package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes6.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264146d;

    public z0(CollectMainUI collectMainUI) {
        this.f264146d = collectMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CollectMainUI collectMainUI = this.f264146d;
        co.a.makeText(collectMainUI.getContext(), collectMainUI.getString(R.string.b_v), 1).show();
    }
}
