package as2;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes3.dex */
public final class x extends h3 implements View.OnCreateContextMenuListener, t4 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f8998d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f8999e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f9000f;

    /* renamed from: g, reason: collision with root package name */
    public final View f9001g;

    /* renamed from: h, reason: collision with root package name */
    public String f9002h;

    /* renamed from: i, reason: collision with root package name */
    public String f9003i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f9004m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ForceNotifyListUI forceNotifyListUI, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f9004m = forceNotifyListUI;
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.d(viewFindViewById);
        View viewFindViewById2 = itemView.findViewById(R.id.odf);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        View viewFindViewById3 = itemView.findViewById(R.id.o7u);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        this.f8998d = (TextView) viewFindViewById3;
        this.f8999e = (TextView) itemView.findViewById(R.id.ovc);
        View viewFindViewById4 = itemView.findViewById(R.id.m06);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
        this.f9000f = linearLayout;
        View viewFindViewById5 = itemView.findViewById(R.id.lqy);
        kotlin.jvm.internal.o.d(viewFindViewById5);
        this.f9001g = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.cgi);
        viewFindViewById6.setOnTouchListener(new t(forceNotifyListUI));
        viewFindViewById6.setOnLongClickListener(new u(forceNotifyListUI, this));
        linearLayout.setOnClickListener(new w(forceNotifyListUI, this));
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.add(this.f9004m.getContext().getResources().getString(R.string.fet));
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        boolean zS = w4.s(a3.f181960a);
        ForceNotifyListUI forceNotifyListUI = this.f9004m;
        if (!zS) {
            co.a.makeText(forceNotifyListUI.getContext(), forceNotifyListUI.getResources().getText(R.string.f46471wu), 1).show();
            return;
        }
        forceNotifyListUI.f129144m.remove(getAdapterPosition());
        s sVar = forceNotifyListUI.f129141g;
        kotlin.jvm.internal.o.d(sVar);
        sVar.notifyItemRemoved(getAdapterPosition());
        ((xr2.l0) bv4.n0.c(xr2.l0.class)).aa(this.f9003i, 4);
        if (forceNotifyListUI.f129144m.isEmpty()) {
            RecyclerView recyclerView = forceNotifyListUI.f129140f;
            kotlin.jvm.internal.o.d(recyclerView);
            recyclerView.setVisibility(8);
            View view = forceNotifyListUI.f129143i;
            kotlin.jvm.internal.o.d(view);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
