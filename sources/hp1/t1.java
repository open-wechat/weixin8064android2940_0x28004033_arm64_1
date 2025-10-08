package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.ul;
import wq4.w35;

/* loaded from: classes10.dex */
public class t1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul f264086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264087e;

    public t1(CollectMainUI collectMainUI, ul ulVar) {
        this.f264087e = collectMainUI;
        this.f264086d = ulVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        w35 w35Var = (w35) this.f264086d.f411710e.get(menuItem.getItemId());
        CollectMainUI collectMainUI = this.f264087e;
        collectMainUI.f90971i = 2;
        CollectMainUI.O6(collectMainUI, w35Var);
    }
}
