package pw2;

import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.TouchableLayout;
import org.json.JSONException;
import tw4.t4;

/* loaded from: classes9.dex */
public final class n implements d, View.OnCreateContextMenuListener, t4, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final di5.a f331309d;

    /* renamed from: e */
    public iw2.i f331310e;

    /* renamed from: f */
    public int f331311f;

    /* renamed from: g */
    public int f331312g;

    public n(di5.a callBack) {
        kotlin.jvm.internal.o.g(callBack, "callBack");
        this.f331309d = callBack;
    }

    public void a(View view, int i16, iw2.i conv, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(conv, "conv");
        this.f331310e = conv;
        this.f331311f = i16;
        this.f331312g = i17;
        o55.r rVar = new o55.r(view.getContext());
        rVar.L = this;
        int i18 = TouchableLayout.f200170d;
        rVar.g(view, i16, 0L, this, this, TouchableLayout.f200170d, TouchableLayout.f200171e);
        rVar.m();
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo menuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        iw2.i iVar = this.f331310e;
        if ((iVar != null ? Boolean.valueOf(iVar.D0()) : null) != null) {
            iw2.i iVar2 = this.f331310e;
            if (iVar2 != null && iVar2.D0()) {
                menu.add(0, 3, 0, R.string.bl9);
                return;
            }
        }
        iw2.i iVar3 = this.f331310e;
        if (iVar3 != null && iVar3.field_unReadCount == 0) {
            menu.add(0, 1, 0, R.string.bla);
        } else {
            menu.add(0, 0, 0, R.string.bl_);
        }
        menu.add(0, 3, 0, R.string.bl9);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f331310e = null;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        boolean z16;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        Object[] objArr = new Object[2];
        boolean zUpdate = false;
        objArr[0] = Integer.valueOf(menuItem.getItemId());
        iw2.i iVar = this.f331310e;
        objArr[1] = iVar != null ? iVar.field_sessionId : null;
        m2.j("GameLife.ConversationOnLongClickListener", "menuItem.itemId:%d,sessionId:%s", objArr);
        iw2.i iVar2 = this.f331310e;
        if (iVar2 != null) {
            int itemId = menuItem.getItemId();
            di5.a aVar = this.f331309d;
            if (itemId == 0) {
                iw2.t tVarYa = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya();
                String field_sessionId = iVar2.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                if (tVarYa.x0(field_sessionId)) {
                    if (aVar != null) {
                        return;
                    }
                    return;
                } else {
                    m2.e("GameLife.ConversationOnLongClickListener", "clearUnreadCount failed. sessionId=" + iVar2.field_sessionId, null);
                    return;
                }
            }
            if (itemId == 1) {
                iw2.t tVarYa2 = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya();
                String field_sessionId2 = iVar2.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
                if (d3.T3(field_sessionId2)) {
                    z16 = true;
                } else {
                    m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
                    z16 = false;
                }
                if (z16) {
                    iw2.i iVarG0 = tVarYa2.G0(field_sessionId2);
                    iVarG0.field_unReadCount = 1;
                    zUpdate = tVarYa2.update(iVarG0.systemRowid, iVarG0, false);
                    tVarYa2.doNotify("single", 5, iVarG0);
                    m2.j("GameLife.ConversationStorage", "[addUnreadCount] ret=" + zUpdate + " sessionId=" + field_sessionId2, null);
                }
                if (zUpdate) {
                    if (aVar != null) {
                        return;
                    }
                    return;
                } else {
                    m2.e("GameLife.ConversationOnLongClickListener", "markUnread failed. sessionId=" + iVar2.field_sessionId, null);
                    return;
                }
            }
            if (itemId != 3) {
                return;
            }
            boolean zD0 = iVar2.D0();
            com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
            if (zD0) {
                int i17 = this.f331311f + 1;
                int i18 = this.f331312g;
                String field_sessionId3 = iVar2.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId3, "field_sessionId");
                dVar.e(i17, 1L, i18, field_sessionId3, 0L, "", 0L, "", iVar2.y0(), nw2.a.f314870a, (1024 & 1024) != 0 ? null : null);
            } else {
                hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(iVar2.field_selfUserName);
                if (mVarGa != null) {
                    int i19 = this.f331311f + 1;
                    int i26 = this.f331312g;
                    String field_sessionId4 = iVar2.field_sessionId;
                    kotlin.jvm.internal.o.f(field_sessionId4, "field_sessionId");
                    long j16 = mVarGa.field_accountType;
                    String field_selfUserName = iVar2.field_selfUserName;
                    kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
                    hw2.m mVar = iVar2.F;
                    kotlin.jvm.internal.o.d(mVar);
                    long j17 = mVar.field_accountType;
                    String field_talker = iVar2.field_talker;
                    kotlin.jvm.internal.o.f(field_talker, "field_talker");
                    dVar.e(i19, 92L, i26, field_sessionId4, j16, field_selfUserName, j17, field_talker, iVar2.y0(), nw2.a.f314870a, (1024 & 1024) != 0 ? null : null);
                }
            }
            ContextMenu.ContextMenuInfo menuInfo = menuItem.getMenuInfo();
            kotlin.jvm.internal.o.e(menuInfo, "null cannot be cast to non-null type android.widget.AdapterView.AdapterContextMenuInfo");
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) menuInfo;
            boolean zFa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).fa(iVar2.field_sessionId);
            if (!zFa) {
                m2.e("GameLife.ConversationOnLongClickListener", "longclick delete conversation fail", null);
            } else if (iVar2.D0()) {
                ma5.h.a().l(m.f331307a).B();
            } else {
                ma5.h.a().l(new l(iVar2, zFa, adapterContextMenuInfo)).B();
            }
        }
    }
}
