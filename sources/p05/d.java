package p05;

import android.view.MenuItem;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.p3;
import nt0.f0;
import rg0.j1;
import tw4.e1;
import tw4.t4;

/* loaded from: classes7.dex */
public class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f323592d;

    public d(g gVar) {
        this.f323592d = gVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, IllegalArgumentException {
        int itemId = menuItem.getItemId();
        g gVar = this.f323592d;
        if (itemId == 0) {
            long j16 = gVar.f323602m;
            m2.j("BizChatConversationPresenter", "deleteChatroom", null);
            x2.ya().G0(j16);
            gVar.f323598f = false;
            i iVar = gVar.f323603n;
            BaseConversationUI baseConversationUI = iVar.f323604d;
            gVar.f323599g = e1.P(baseConversationUI, baseConversationUI.getString(R.string.f46545yv), iVar.f323604d.getString(R.string.f46576zq), true, true, new e(gVar));
            j1.e().j(new f0(gVar.f323601i, j16, new f(gVar, j16)));
            return;
        }
        if (itemId == 1) {
            cu0.b bVarR0 = x2.Fa().R0(gVar.f323602m);
            bVarR0.field_unReadCount = 1;
            bVarR0.field_atCount = 0;
            bVarR0.field_atAll = 0;
            x2.Fa().J1(bVarR0);
            ((i50.a) ((j50.v) n0.c(j50.v.class))).ma(true, bVarR0.field_brandUserName, true);
            return;
        }
        if (itemId == 2) {
            x2.Fa().K1(gVar.f323602m);
            cu0.b bVarR02 = x2.Fa().R0(gVar.f323602m);
            ((i50.a) ((j50.v) n0.c(j50.v.class))).ma(true, bVarR02.field_brandUserName, false);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            p3.b(gVar.f323603n.f323604d, new c(this));
            return;
        }
        cu0.b bVarR03 = x2.Fa().R0(gVar.f323602m);
        cu0.g gVarFa = x2.Fa();
        if (gVarFa.r1(gVarFa.R0(gVar.f323602m))) {
            g.a(gVar, false, 16);
            x2.Fa().G1(gVar.f323602m);
            ((i50.a) ((j50.v) n0.c(j50.v.class))).ga(true, bVarR03.field_brandUserName, false);
            return;
        }
        g.a(gVar, true, 16);
        x2.Fa().v1(gVar.f323602m);
        ((i50.a) ((j50.v) n0.c(j50.v.class))).ga(true, bVarR03.field_brandUserName, true);
    }
}
