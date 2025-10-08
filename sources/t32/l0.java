package t32;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import dz0.w6;
import tw4.t4;

/* loaded from: classes9.dex */
public final class l0 implements v, View.OnCreateContextMenuListener, t4, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final di5.a f360455d;

    /* renamed from: e */
    public t f360456e;

    public l0(di5.a callBack) {
        kotlin.jvm.internal.o.g(callBack, "callBack");
        this.f360455d = callBack;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo menuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        t tVar = this.f360456e;
        if (!kotlin.jvm.internal.o.b(tVar != null ? tVar.field_sessionId : null, "findersayhisessionholder")) {
            t tVar2 = this.f360456e;
            if (!kotlin.jvm.internal.o.b(tVar2 != null ? tVar2.field_sessionId : null, "finder_system_message")) {
                t tVar3 = this.f360456e;
                if (!kotlin.jvm.internal.o.b(tVar3 != null ? tVar3.field_sessionId : null, "finderaliassessionholder")) {
                    menu.add(0, 2, 0, R.string.t0);
                }
            }
        }
        t tVar4 = this.f360456e;
        String str = tVar4 != null ? tVar4.field_senderUserName : null;
        if (str == null) {
            str = "";
        }
        if (!d3.M3(str)) {
            t tVar5 = this.f360456e;
            if (!kotlin.jvm.internal.o.b(tVar5 != null ? tVar5.field_sessionId : null, "finderaliassessionholder")) {
                return;
            }
        }
        menu.add(0, 4, 0, R.string.gq8);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f360456e = null;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        t tVar = this.f360456e;
        if (tVar != null) {
            int itemId = menuItem.getItemId();
            if (itemId != 2) {
                if (itemId != 4) {
                    return;
                }
                ((w6) bv4.n0.c(w6.class)).Jc().deleteNotify(tVar.systemRowid, false);
                ((w6) bv4.n0.c(w6.class)).Jc().doNotify(tVar.field_sessionId, 6, tVar);
                return;
            }
            ContextMenu.ContextMenuInfo menuInfo = menuItem.getMenuInfo();
            kotlin.jvm.internal.o.e(menuInfo, "null cannot be cast to non-null type android.widget.AdapterView.AdapterContextMenuInfo");
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) menuInfo;
            String str = tVar.field_senderRoleType == 3 ? tVar.field_senderUserName : "";
            kotlin.jvm.internal.o.d(str);
            String field_sessionId = tVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            new g32.g(str, field_sessionId).j().K(new k0(tVar, this, adapterContextMenuInfo));
        }
    }
}
