package h05;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalContactInfo;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import nt0.b2;
import v55.c1;

/* loaded from: classes7.dex */
public final class j implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final g f257310d;

    /* renamed from: e, reason: collision with root package name */
    public final int f257311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MvvmAddressUIFragment f257312f;

    public j(MvvmAddressUIFragment mvvmAddressUIFragment, g dataItem, int i16) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        this.f257312f = mvvmAddressUIFragment;
        this.f257310d = dataItem;
        this.f257311e = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenuInfo instanceof AdapterView.AdapterContextMenuInfo) {
            g gVar = this.f257310d;
            if (gVar instanceof g) {
                d3 d3Var = gVar.f257296d;
                boolean zK = b2.K(d3Var.h1());
                MvvmAddressUIFragment mvvmAddressUIFragment = this.f257312f;
                int i16 = this.f257311e;
                if (zK) {
                    if (contextMenu != null) {
                        x90.x xVar = (x90.x) n0.c(x90.x.class);
                        Activity context = mvvmAddressUIFragment.getContext();
                        String strL2 = d3Var.l2();
                        ((w90.e) xVar).getClass();
                        contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strL2));
                    }
                    if (contextMenu != null) {
                        contextMenu.add(i16, 2, 0, R.string.f45866eq);
                        return;
                    }
                    return;
                }
                if (d3.q4(d3Var.h1()) || d3.K3(d3Var.h1())) {
                    return;
                }
                if (contextMenu != null) {
                    x90.x xVar2 = (x90.x) n0.c(x90.x.class);
                    Activity context2 = mvvmAddressUIFragment.getContext();
                    String strL22 = d3Var.l2();
                    ((w90.e) xVar2).getClass();
                    contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, strL22));
                }
                if (d3Var.u2() && d3Var.L0() != 1 && contextMenu != null) {
                    contextMenu.add(i16, 7, 0, R.string.bf9);
                }
                if (c1.f378898a.g(new RepairerConfigGlobalContactInfo()) != 1 || contextMenu == null) {
                    return;
                }
                contextMenu.add(i16, 8, 0, "Debug");
            }
        }
    }
}
