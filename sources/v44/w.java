package v44;

import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.view.TouchableLayout;
import e54.x;
import tw4.t4;

/* loaded from: classes9.dex */
public final class w implements di5.q, View.OnCreateContextMenuListener, t4, PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f378338d;

    /* renamed from: e, reason: collision with root package name */
    public y44.e f378339e;

    public w(di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this.f378338d = (i16 & 1) != 0 ? null : aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        y44.e item = (y44.e) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        this.f378339e = item;
        o55.r rVar = new o55.r(view.getContext());
        rVar.L = this;
        rVar.g(view, iIntValue, 0L, this, this, TouchableLayout.f200170d, TouchableLayout.f200171e);
        rVar.m();
        y44.k kVar = y44.m.f429761f;
        String field_session_id = item.field_session_id;
        kotlin.jvm.internal.o.f(field_session_id, "field_session_id");
        kVar.d(field_session_id, 106);
        return Boolean.TRUE;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo menuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        menu.add(0, 2, 0, R.string.f46338t0);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f378339e = null;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        y44.e eVar = this.f378339e;
        if (eVar == null || menuItem.getItemId() != 2) {
            return;
        }
        y44.k kVar = y44.m.f429761f;
        String field_session_id = eVar.field_session_id;
        kotlin.jvm.internal.o.f(field_session_id, "field_session_id");
        kVar.d(field_session_id, 107);
        if (!x.f218689d.p().delete(eVar, new String[0]) || (aVar = this.f378338d) == null) {
            return;
        }
    }
}
