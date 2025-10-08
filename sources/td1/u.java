package td1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public class u extends c2 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandDesktopView f363674d;

    public u(AppBrandDesktopView appBrandDesktopView, m mVar) {
        this.f363674d = appBrandDesktopView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f363674d.f85826a2.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        AppBrandDesktopView appBrandDesktopView = this.f363674d;
        n0 n0Var = (i16 >= appBrandDesktopView.f85826a2.size() || i16 < 0) ? null : (n0) appBrandDesktopView.f85826a2.get(i16);
        if (n0Var != null) {
            return n0Var.f363665b;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        if (list.size() == 0) {
            onBindViewHolder(h3Var, i16);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        AppBrandDesktopView appBrandDesktopView = this.f363674d;
        if (i16 == 2 || i16 == 1) {
            return new z(ad.b(appBrandDesktopView.getContext()).inflate(R.layout.ig, viewGroup, false));
        }
        if (i16 == 3) {
            View view = new View(appBrandDesktopView.getContext());
            view.setLayoutParams(new RecyclerView.LayoutParams(-1, appBrandDesktopView.f85842q2));
            return new s(appBrandDesktopView, view);
        }
        if (i16 == 4) {
            appBrandDesktopView.f85843r2 = ad.b(appBrandDesktopView.getContext()).inflate(R.layout.em, viewGroup, false);
            return new w(appBrandDesktopView, appBrandDesktopView.f85843r2);
        }
        if (i16 != 6) {
            return new s(appBrandDesktopView, ad.b(appBrandDesktopView.getContext()).inflate(R.layout.c5r, viewGroup, false));
        }
        View viewInflate = ad.b(appBrandDesktopView.getContext()).inflate(R.layout.el, viewGroup, false);
        appBrandDesktopView.f85831f2 = (ThreeDotsLoadingView) viewInflate.findViewById(R.id.imn);
        return new s(appBrandDesktopView, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        ThreeDotsLoadingView threeDotsLoadingView;
        int itemViewType = h3Var.getItemViewType();
        AppBrandDesktopView appBrandDesktopView = this.f363674d;
        if (itemViewType == 3) {
            View view = h3Var.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$ItemAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$ItemAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) h3Var.itemView.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = appBrandDesktopView.f85842q2;
            h3Var.itemView.setLayoutParams(layoutParams);
            return;
        }
        if (itemViewType == 6 && (threeDotsLoadingView = appBrandDesktopView.f85831f2) != null) {
            threeDotsLoadingView.e();
        }
        if (itemViewType == 4) {
            if (h3Var.itemView != null) {
                String str = appBrandDesktopView.f85844s2;
                Object objM = j1.u().d().m(y2.USERINFO_WXA_SEARCH_FROM_DESKTOP_INPUT_HINT_CONTENT_STRING_SYNC, null);
                if (objM instanceof String) {
                    String str2 = (String) objM;
                    String str3 = appBrandDesktopView.f85844s2;
                    boolean z16 = x8.f182599a;
                    if (str2 == null) {
                        str2 = str3;
                    }
                    appBrandDesktopView.f85844s2 = str2;
                }
                m2.j("MicroMsg.AppBrandDesktopView", "updateSearchWording last: %s, new: %s", str, appBrandDesktopView.f85844s2);
                return;
            }
            int i17 = AppBrandDesktopView.X0;
            appBrandDesktopView.getClass();
            return;
        }
        if (itemViewType == 1 || itemViewType == 2) {
            z zVar = (z) h3Var;
            n0 n0Var = (i16 >= appBrandDesktopView.f85826a2.size() || i16 < 0) ? null : (n0) appBrandDesktopView.f85826a2.get(i16);
            if (n0Var == null) {
                return;
            }
            zVar.f363625d = n0Var;
            zVar.h(new t(this, zVar, n0Var), null);
            if (appBrandDesktopView.f85840o2 == 0) {
                View view2 = h3Var.itemView;
                view2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                m2.j("MicroMsg.AppBrandDesktopView", "onBindViewHolder itemHeight: %d, itemWidth: %d", Integer.valueOf(view2.getMeasuredHeight()), Integer.valueOf(view2.getMeasuredWidth()));
                appBrandDesktopView.f85840o2 = view2.getMeasuredHeight();
            }
            boolean z17 = itemViewType == 2;
            if (i16 > appBrandDesktopView.f85839n2 && i16 <= appBrandDesktopView.f85838m2) {
                appBrandDesktopView.Y1.u(n0Var, z17, true, true, i16);
            } else {
                appBrandDesktopView.Y1.u(n0Var, z17, true, false, i16);
            }
            appBrandDesktopView.f85839n2 = Math.max(appBrandDesktopView.f85839n2, i16);
        }
        if (appBrandDesktopView.getDragRubbishView() == null || appBrandDesktopView.getDragRubbishView().getRecyclerView() != appBrandDesktopView) {
            return;
        }
        appBrandDesktopView.getDragRubbishView().h(h3Var, i16);
    }
}
