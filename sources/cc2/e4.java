package cc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.g50;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f22193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22194e;

    public e4(f4 f4Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22193d = f4Var;
        this.f22194e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorWhiteListOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f4 f4Var = this.f22193d;
        f4Var.u(2);
        this.f22194e.h();
        y62.m mVar = (y62.m) f4Var.f209953a.e(y62.m.class);
        if (mVar != null) {
            g50 g50Var = mVar.f431223q;
            if (g50Var == null) {
                g50Var = new g50(mVar.B3(), mVar.getStore());
                mVar.f431223q = g50Var;
            }
            com.tencent.mm.plugin.finder.live.widget.d0.J(g50Var, null, false, 0, 7, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorWhiteListOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
