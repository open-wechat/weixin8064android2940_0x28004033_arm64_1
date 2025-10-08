package t42;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v5 f360755d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f360756e;

    /* renamed from: f */
    public final /* synthetic */ View f360757f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f360758g;

    /* renamed from: h */
    public final /* synthetic */ c75.s0 f360759h;

    public a5(v5 v5Var, y42.l0 l0Var, View view, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f360755d = v5Var;
        this.f360756e = l0Var;
        this.f360757f = view;
        this.f360758g = baseFinderFeed;
        this.f360759h = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$bindBigCard$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseFinderFeed baseFinderFeed = this.f360758g;
        String field_username = baseFinderFeed.getFeedObject().field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        String field_username2 = baseFinderFeed.getFeedObject().field_username;
        kotlin.jvm.internal.o.f(field_username2, "field_username");
        v5 v5Var = this.f360755d;
        y42.l0 l0Var = this.f360756e;
        rv1 rv1VarN = v5Var.N(field_username2, l0Var);
        View view2 = this.f360757f;
        v5Var.R(l0Var, view2, field_username, rv1VarN);
        l0Var.G = true;
        y42.u2 u2Var = v5Var.f12662n;
        y42.b bVar = u2Var instanceof y42.b ? (y42.b) u2Var : null;
        c75.s0 s0Var = this.f360759h;
        if (bVar != null) {
            bVar.B(s0Var, view2, l0Var, 0);
        }
        y42.u2 u2Var2 = v5Var.f12662n;
        y42.b bVar2 = u2Var2 instanceof y42.b ? (y42.b) u2Var2 : null;
        if (bVar2 != null) {
            bVar2.r(s0Var, view2, l0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$bindBigCard$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
