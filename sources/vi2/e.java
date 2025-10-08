package vi2;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m12.b;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f382219d;

    public e(f fVar) {
        this.f382219d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/FinderPostAccountUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f382219d;
        fVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostAccountUIC", "[onClickSwitch]", null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = fVar.f382228f.iterator();
        while (it.hasNext()) {
            q12.b bVar = (q12.b) it.next();
            arrayList2.add(new n12.a(bVar, kotlin.jvm.internal.o.b(bVar.field_username, fVar.f382226d)));
        }
        fVar.f382233n = arrayList2;
        if (fVar.f382232m == null) {
            l12.b bVar2 = FinderAccountSwitchDrawer.f95991y;
            Activity context = fVar.getContext();
            Window window = fVar.getContext().getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            FinderAccountSwitchDrawer finderAccountSwitchDrawerA = bVar2.a(context, window, new m32.b());
            fVar.f382232m = finderAccountSwitchDrawerA;
            RecyclerView recyclerView = finderAccountSwitchDrawerA.getRecyclerView();
            recyclerView.setLayoutManager(new LinearLayoutManager(fVar.getContext()));
            ArrayList arrayList3 = fVar.f382233n;
            if (arrayList3 != null) {
                fVar.f382234o = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.post.FinderPostAccountUIC$buildConvert$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        return new b(null, false);
                    }
                }, arrayList3, false);
            }
            recyclerView.setAdapter(fVar.f382234o);
            WxRecyclerAdapter wxRecyclerAdapter = fVar.f382234o;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.f20416o = new d(fVar);
            }
        } else {
            WxRecyclerAdapter wxRecyclerAdapter2 = fVar.f382234o;
            if (wxRecyclerAdapter2 != null) {
                List data = wxRecyclerAdapter2.getData();
                data.clear();
                ArrayList arrayList4 = fVar.f382233n;
                if (arrayList4 != null) {
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        data.add((n12.a) it5.next());
                    }
                }
                wxRecyclerAdapter2.notifyDataSetChanged();
            }
        }
        ArrayList arrayList5 = fVar.f382233n;
        int size = arrayList5 != null ? arrayList5.size() : 0;
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = fVar.f382232m;
        if (finderAccountSwitchDrawer != null) {
            finderAccountSwitchDrawer.setTopPadding(size);
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer2 = fVar.f382232m;
        if (finderAccountSwitchDrawer2 != null) {
            RecyclerViewDrawer.s(finderAccountSwitchDrawer2, false, false, 0, 7, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/FinderPostAccountUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
