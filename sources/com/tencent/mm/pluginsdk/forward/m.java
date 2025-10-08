package com.tencent.mm.pluginsdk.forward;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import bv4.w;
import bw.m1;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.transmit.recent.ForwardConversationInfo;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import i40.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o55.r;
import ph5.d0;
import qo4.k2;
import qo4.w1;
import tw4.g4;
import tw4.h4;
import tw4.k4;
import tw4.t4;
import tw4.v5;
import wq4.n85;

@cv4.b
/* loaded from: classes6.dex */
public final class m extends w implements w1 {

    /* renamed from: e */
    public int f178507e;

    /* renamed from: f */
    public t4 f178508f;

    /* renamed from: g */
    public r f178509g;

    /* renamed from: h */
    public i1 f178510h;

    /* renamed from: i */
    public g4 f178511i;

    /* renamed from: m */
    public Context f178512m;

    /* renamed from: n */
    public boolean f178513n;

    /* renamed from: d */
    public ArrayList f178506d = new ArrayList();

    /* renamed from: o */
    public int f178514o = 1;

    /* renamed from: p */
    public final int f178515p = 2;

    public List Ba() {
        ArrayList arrayList = this.f178506d;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ForwardConversationInfo) it.next()).f197681d);
        }
        return arrayList2;
    }

    public final void Ca() {
        this.f178506d.clear();
        ArrayList arrayListA = a3.q() ? new com.tencent.mm.ui.transmit.recent.i().a() : new com.tencent.mm.ui.transmit.recent.i().b();
        this.f178506d = arrayListA;
        this.f178507e = arrayListA.size();
        this.f178513n = false;
    }

    public boolean Fa(h4 menu, di5.l callback) {
        n85 n85Var;
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(callback, "callback");
        int i16 = menu.f367654g + ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;
        if (menu instanceof v5) {
            if (((v5) menu).f367834J == 1) {
                this.f178513n = !r1.I;
                g4 g4Var = this.f178511i;
                if (g4Var != null) {
                    Pa(g4Var, false);
                }
                i1 i1Var = this.f178510h;
                if (i1Var == null) {
                    return false;
                }
                i1Var.j();
                return false;
            }
        }
        if (this.f178513n) {
            if (this.f178506d.size() <= i16 || i16 < 0) {
                return false;
            }
            i1 i1Var2 = this.f178510h;
            Context context = this.f178512m;
            if (i1Var2 == null || context == null) {
                return false;
            }
            Na(i1Var2, context, menu, this.f178514o);
            return false;
        }
        if (this.f178506d.size() <= i16 || i16 < 0) {
            return false;
        }
        Context context2 = this.f178512m;
        if (context2 != null && (n85Var = (n85) ((y80.e) ((z80.e) n0.c(z80.e.class))).da(context2, 14, n85.class)) != null) {
            n85Var.f405503g = i16 + 1;
        }
        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196127e = i16 < wu4.b.a() ? 8 : 4;
        String str = ((ForwardConversationInfo) this.f178506d.get(i16)).f197681d;
        if (str == null) {
            str = "";
        }
        callback.invoke(str);
        return true;
    }

    public boolean Ia(i1 bottomSheet, h4 menu) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(menu, "menu");
        return Ka(bottomSheet, menu, 1);
    }

    public boolean Ka(i1 bottomSheet, h4 menu, int i16) throws Resources.NotFoundException {
        boolean z16;
        RecyclerView.LayoutManager layoutManager;
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (this.f178513n) {
            return false;
        }
        int size = this.f178506d.size();
        boolean z17 = false;
        for (int i17 = 0; i17 < size; i17++) {
            if (kotlin.jvm.internal.o.b(((ForwardConversationInfo) this.f178506d.get(i17)).f197681d, menu.f367670z)) {
                r rVar = this.f178509g;
                if (rVar != null) {
                    rVar.a();
                }
                RecyclerView recyclerView = bottomSheet.f198482w1;
                View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i17);
                View viewFindViewById = viewFindViewByPosition != null ? viewFindViewByPosition.findViewById(R.id.h62) : null;
                View view = viewFindViewById == null ? viewFindViewByPosition : viewFindViewById;
                if (view != null) {
                    r rVar2 = new r(view.getContext());
                    rVar2.C = true;
                    rVar2.L = new k(this);
                    this.f178509g = rVar2;
                    int[] iArr = {0, 0};
                    view.getLocationInWindow(iArr);
                    this.f178508f = new l(this, bottomSheet, view, menu, i16);
                    int iF = is4.a.f(view.getContext(), R.dimen.bl);
                    r rVar3 = this.f178509g;
                    if (rVar3 != null) {
                        t4 t4Var = this.f178508f;
                        int width = (int) (iArr[0] + (view.getWidth() / 2.0f));
                        z16 = true;
                        int i18 = iArr[1] - iF;
                        rVar3.f316750x = t4Var;
                        rVar3.f316735f = viewFindViewByPosition;
                        if (!(viewFindViewByPosition instanceof TextView) && (width == 0 || i18 == 0)) {
                            rVar3.l();
                        }
                        rVar3.f316752z.clear();
                        g4 g4Var = rVar3.f316752z;
                        if (g4Var != null) {
                            g4Var.b(0, R.string.ify, R.raw.icons_filled_delete);
                        }
                        if (width == 0 && i18 == 0) {
                            rVar3.m();
                        } else {
                            rVar3.n(width, i18);
                        }
                    } else {
                        z16 = true;
                    }
                } else {
                    z16 = true;
                }
                z17 = z16;
            }
        }
        return z17;
    }

    public void Ma(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        Iterator it = this.f178506d.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (kotlin.jvm.internal.o.b(((ForwardConversationInfo) next).f197681d, userName)) {
                it.remove();
                break;
            }
        }
        ma(userName);
    }

    public final void Na(i1 i1Var, Context context, h4 h4Var, int i16) {
        n85 n85Var;
        String str;
        Iterator it = this.f178506d.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (kotlin.jvm.internal.o.b(((ForwardConversationInfo) next).f197681d, h4Var.f367670z)) {
                it.remove();
                break;
            }
        }
        g4 g4Var = this.f178511i;
        if (g4Var != null) {
            Pa(g4Var, false);
        }
        i1Var.j();
        if (this.f178506d.size() == 0) {
            if (i16 == 3) {
                TextView textView = i1Var.f198480v1;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else if (i16 != 6) {
                LinearLayout linearLayout = i1Var.S;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                com.tencent.mm.ui.transmit.recent.k.f197694a.a(context, i1Var, i16);
            }
        }
        String str2 = h4Var.f367670z;
        kotlin.jvm.internal.o.f(str2, "getWebUrl(...)");
        ma(str2);
        Context context2 = this.f178512m;
        if (context2 == null || (n85Var = (n85) ((y80.e) ((z80.e) n0.c(z80.e.class))).da(context2, 14, n85.class)) == null) {
            return;
        }
        n85Var.f405501e++;
        String str3 = n85Var.f405502f;
        if (str3 == null || wk5.n0.K(str3)) {
            str = h4Var.f367670z;
        } else {
            str = n85Var.f405502f + '\uff5c' + h4Var.f367670z;
        }
        n85Var.f405502f = str;
    }

    public final void Pa(g4 g4Var, boolean z16) {
        Context context;
        ((ArrayList) g4Var.f367632d).clear();
        int size = this.f178506d.size();
        if (size > 0) {
            int i16 = 0;
            while (i16 < size) {
                v5 v5Var = new v5(this.f178512m, i16 + 10000, 0);
                String str = ((ForwardConversationInfo) this.f178506d.get(i16)).f197684g;
                if (x8.K0(str)) {
                    str = ((ForwardConversationInfo) this.f178506d.get(i16)).f197682e;
                }
                if (x8.K0(str)) {
                    str = ((ForwardConversationInfo) this.f178506d.get(i16)).f197683f;
                }
                v5Var.f367658n = str;
                v5Var.f367670z = ((ForwardConversationInfo) this.f178506d.get(i16)).f197681d;
                v5Var.f367662r = z16;
                v5Var.I = this.f178513n;
                m1 m1Var = (m1) n0.c(m1.class);
                String str2 = v5Var.f367670z;
                ((bw.d0) m1Var).getClass();
                if ((!d3.I4(str2) ? false : pg.a.i("clicfg_enable_yuanbao_show_openim_info_android", false)) && (context = this.f178512m) != null) {
                    v5Var.E = context.getResources().getDrawable(R.drawable.d5i);
                }
                g4Var.v(v5Var);
                i16++;
            }
            v5 v5Var2 = new v5(this.f178512m, i16 + 10000, 0);
            v5Var2.f367662r = z16;
            v5Var2.I = this.f178513n;
            v5Var2.f367834J = 1;
            g4Var.v(v5Var2);
        }
    }

    public void aa(Context context, g4 menu, i1 sheet) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        da(context, menu, sheet, 1, null);
    }

    public void da(Context context, g4 menu, i1 sheet, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        fa(context, menu, sheet, null, i16, lVar);
    }

    public void fa(Context context, g4 menu, i1 sheet, k4 k4Var, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        this.f178512m = context;
        this.f178510h = sheet;
        this.f178511i = menu;
        this.f178514o = i16;
        sheet.f198457f = new e(context, this);
        Ca();
        if (this.f178506d.size() == 0) {
            m2.j("MircoMsg.RecentForwardMenuHelper", "addMenus return for conversationList empty!", null);
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        com.tencent.mm.ui.transmit.recent.k.f197694a.a(context, sheet, i16);
        if (k4Var != null) {
            sheet.I = k4Var;
        } else {
            sheet.I = com.tencent.mm.ui.transmit.recent.j.f197693a;
        }
        Pa(menu, false);
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public void ga(Context context, i1 bottomSheet, int i16, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        bottomSheet.f198464n = new f(this, context, bottomSheet, i16, lVar);
        bottomSheet.f198477u = new h(this, lVar2);
        bottomSheet.f198479v = new i(this, bottomSheet);
    }

    public final void ma(String str) {
        wu4.j jVarDa;
        if (!a3.q()) {
            df0.a.c(new IPCString(str), j.f178499d, null, 4, null);
            return;
        }
        PluginMessengerFoundation pluginMessengerFoundation = (PluginMessengerFoundation) n0.c(PluginMessengerFoundation.class);
        if (pluginMessengerFoundation == null || (jVarDa = pluginMessengerFoundation.da()) == null) {
            return;
        }
        jVarDa.a(str);
    }

    public void sa(i1 sheet, g4 menu) {
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (sheet.i()) {
            Pa(menu, true);
            sheet.j();
        }
    }

    public ArrayList ya() {
        Ca();
        ArrayList arrayList = new ArrayList();
        if (!this.f178506d.isEmpty()) {
            Iterator it = this.f178506d.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                ForwardConversationInfo forwardConversationInfo = (ForwardConversationInfo) next;
                String str = forwardConversationInfo.f197684g;
                if (x8.K0(str)) {
                    str = forwardConversationInfo.f197682e;
                }
                if (x8.K0(str)) {
                    str = forwardConversationInfo.f197683f;
                }
                String str2 = z9.f182649a;
                String str3 = forwardConversationInfo.f197681d;
                IPCString iPCString = new IPCString(str3);
                ((g0) n0.c(g0.class)).getClass();
                IPCString iPCString2 = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(str2, iPCString, s03.d.class);
                kotlin.jvm.internal.o.d(str3);
                String value = iPCString2.f64406d;
                kotlin.jvm.internal.o.f(value, "value");
                arrayList.add(new k2(str3, str, value));
            }
        }
        return arrayList;
    }
}
