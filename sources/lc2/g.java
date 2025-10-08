package lc2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.ic2;

/* loaded from: classes.dex */
public abstract class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f297456d;

    /* renamed from: e, reason: collision with root package name */
    public ic2 f297457e;

    public g(ViewGroup root) {
        o.g(root, "root");
        this.f297456d = root;
        root.setOnClickListener(this);
        root.setVisibility(c());
    }

    public void a(ic2 response) {
        o.g(response, "response");
        this.f297457e = response;
    }

    public final String b() {
        String string;
        Context context = this.f297456d.getContext();
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        return (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) ? "" : string;
    }

    public abstract int c();

    public abstract void d();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/personal/LivePersonalItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f297456d.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            d();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/personal/LivePersonalItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
