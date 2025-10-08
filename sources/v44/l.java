package v44;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.conversation.ui.TextStatusConversationFragment;
import com.tencent.mm.plugin.textstatus.ui.qe;
import com.tencent.mm.view.TouchableLayout;
import d05.z;
import e54.x;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import nt0.g9;
import oh5.f0;
import tw4.t4;

/* loaded from: classes9.dex */
public final class l implements di5.q, View.OnCreateContextMenuListener, t4, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final TextStatusConversationFragment f378316d;

    /* renamed from: e */
    public final di5.a f378317e;

    /* renamed from: f */
    public y44.a f378318f;

    public l(TextStatusConversationFragment fragment, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        aVar = (i16 & 2) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f378316d = fragment;
        this.f378317e = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        y44.a conv = (y44.a) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(conv, "conv");
        this.f378318f = conv;
        o55.r rVar = new o55.r(view.getContext());
        rVar.L = this;
        rVar.g(view, iIntValue, 0L, this, this, TouchableLayout.f200170d, TouchableLayout.f200171e);
        rVar.m();
        y44.k kVar = y44.m.f429761f;
        String field_sessionId = conv.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        kVar.d(field_sessionId, 54);
        return f0.f319900a;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo menuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        y44.a aVar = this.f378318f;
        if (kotlin.jvm.internal.o.b(aVar != null ? aVar.field_sessionId : null, "textstatussayhisessionholder")) {
            return;
        }
        menu.add(0, 2, 0, R.string.gqi);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f378318f = null;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        y44.a aVar = this.f378318f;
        if (aVar == null || menuItem.getItemId() != 2) {
            return;
        }
        ContextMenu.ContextMenuInfo menuInfo = menuItem.getMenuInfo();
        kotlin.jvm.internal.o.e(menuInfo, "null cannot be cast to non-null type android.widget.AdapterView.AdapterContextMenuInfo");
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) menuInfo;
        x xVar = x.f218689d;
        boolean zDeleteNotify = xVar.n().deleteNotify(aVar.systemRowid, false);
        if (zDeleteNotify) {
            c54.d dVarR = xVar.r();
            String field_sessionId = aVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            dVarR.getClass();
            y44.n nVarX0 = dVarR.x0(field_sessionId);
            dVarR.f19704f.remove(field_sessionId);
            dVarR.f19703e.remove(nVarX0.field_talker + '_' + nVarX0.field_senderUserName);
            SystemClock.uptimeMillis();
            dVarR.delete((ht4.f0) nVarX0, false, "sessionId");
            xVar.n().doNotify(aVar.field_sessionId, 6, aVar);
            di5.a aVar2 = this.f378317e;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            FragmentActivity activity = this.f378316d.getActivity();
            if (activity != null) {
                xVar.t();
                z zVar = z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((qe) zVar.a((AppCompatActivity) activity).a(qe.class)).I3(1);
                y44.k kVar = y44.m.f429761f;
                String field_sessionId2 = aVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
                kVar.d(field_sessionId2, 55);
            }
        }
        g9.h(aVar.field_sessionId, new k(zDeleteNotify, adapterContextMenuInfo));
    }
}
