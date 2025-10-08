package y45;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.ui.tools.h7;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f429931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f429932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f429933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f429934g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MenuItem f429935h;

    public u3(boolean z16, h7 h7Var, x3 x3Var, Activity activity, MenuItem menuItem) {
        this.f429931d = z16;
        this.f429932e = h7Var;
        this.f429933f = x3Var;
        this.f429934g = activity;
        this.f429935h = menuItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/WXActionMenuView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f429931d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WXActionMenuView", "makeMMActionSearchMenuView, onclick, isSearchViewIsSameUI: %s.", Boolean.valueOf(z16));
        if (z16) {
            h7 h7Var = this.f429932e;
            if (h7Var != null) {
                h7Var.expandActionView();
            }
        } else {
            x3 x3Var = this.f429933f;
            if (x3Var != null) {
                x3Var.a(this.f429934g, this.f429935h);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/WXActionMenuView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
