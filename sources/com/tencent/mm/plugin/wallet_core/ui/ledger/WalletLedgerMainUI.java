package com.tencent.mm.plugin.wallet_core.ui.ledger;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import fe4.h;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import ph5.b1;
import ph5.n0;
import tw4.e1;
import uf4.p;
import uf4.q;
import uf4.t;
import wf4.a0;
import wf4.b0;
import wf4.c0;
import wf4.h0;
import wf4.i;
import wf4.j;
import wf4.j0;
import wf4.k;
import wf4.k0;
import wf4.u;
import wf4.u1;
import wf4.v;
import wf4.w;
import wf4.x;
import wf4.y;
import wf4.z;
import xf4.s0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class WalletLedgerMainUI extends WalletBaseUI {
    public TextView A;
    public RecyclerView B;
    public View C;
    public TextView D;
    public u E;

    /* renamed from: f, reason: collision with root package name */
    public int f170396f;

    /* renamed from: g, reason: collision with root package name */
    public int f170397g;

    /* renamed from: h, reason: collision with root package name */
    public int f170398h;

    /* renamed from: i, reason: collision with root package name */
    public int f170399i;

    /* renamed from: n, reason: collision with root package name */
    public boolean f170401n;

    /* renamed from: o, reason: collision with root package name */
    public k f170402o;

    /* renamed from: q, reason: collision with root package name */
    public int f170404q;

    /* renamed from: s, reason: collision with root package name */
    public u1 f170406s;

    /* renamed from: t, reason: collision with root package name */
    public s0 f170407t;

    /* renamed from: v, reason: collision with root package name */
    public i f170409v;

    /* renamed from: w, reason: collision with root package name */
    public Dialog f170410w;

    /* renamed from: x, reason: collision with root package name */
    public p f170411x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f170412y;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f170413z;

    /* renamed from: e, reason: collision with root package name */
    public String f170395e = "";

    /* renamed from: m, reason: collision with root package name */
    public int f170400m = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f170403p = 2;

    /* renamed from: r, reason: collision with root package name */
    public int f170405r = 1;

    /* renamed from: u, reason: collision with root package name */
    public final List f170408u = new ArrayList();
    public final x F = new x(this);
    public final h0 G = new h0(this);
    public final c0 H = new c0(this);
    public final DialogInterface.OnCancelListener I = new w(this);

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void L6(com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI r8, int r9) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI.L6(com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI, int):void");
    }

    public final int M6(List list, List list2) {
        k kVar = list2.isEmpty() ? null : ((j) n0.g0(list2)).f391668b;
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            t tVar = (t) it.next();
            k kVar2 = new k();
            kVar2.f391672a = this.f170405r;
            kVar2.f391673b = tVar.f372693a;
            kVar2.f391674c = tVar.f372694b;
            kVar2.f391676e = tVar.f372695c;
            kVar2.f391675d = tVar.f372696d;
            int i16 = kVar != null ? kVar.f391678g : 0;
            kVar2.f391677f = i16;
            LinkedHashMap linkedHashMap = tVar.f372697e;
            kVar2.f391678g = i16 + linkedHashMap.size() + 1;
            size += linkedHashMap.size() + 1;
            list2.add(new j(1, kVar2, null));
            Iterator it5 = b1.f(linkedHashMap, new v()).entrySet().iterator();
            while (it5.hasNext()) {
                list2.add(new j(2, kVar2, (q) ((Map.Entry) it5.next()).getValue()));
            }
            kVar = kVar2;
        }
        return size;
    }

    public final void N6(int i16) {
        List list = this.f170408u;
        if (i16 >= ((ArrayList) list).size() || i16 < 0) {
            m2.e("MicroMsg.WalletLedgerMainUI", "jumpToIndex invalid index:" + i16, null);
            return;
        }
        m2.j("MicroMsg.WalletLedgerMainUI", "jumpToIndex index:" + i16, null);
        RecyclerView recyclerView = this.B;
        if (recyclerView == null) {
            o.o("listView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "jumpToIndex", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "jumpToIndex", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        k kVar = ((j) ((ArrayList) list).get(i16)).f391668b;
        this.f170402o = kVar;
        u uVar = this.E;
        if (uVar == null) {
            o.o("header");
            throw null;
        }
        o.d(kVar);
        int i17 = kVar.f391673b;
        k kVar2 = this.f170402o;
        o.d(kVar2);
        int i18 = kVar2.f391674c;
        k kVar3 = this.f170402o;
        o.d(kVar3);
        long j16 = kVar3.f391675d;
        k kVar4 = this.f170402o;
        o.d(kVar4);
        uVar.b(i17, i18, j16, kVar4.f391676e);
    }

    public final void O6(int i16) {
        List listM;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z16;
        ArrayList arrayList = new ArrayList();
        if (this.f170405r == 1) {
            p pVar = this.f170411x;
            if (pVar == null) {
                o.o("ledgerDataCenter");
                throw null;
            }
            List listN = pVar.n("", this.f170404q, this.f170396f, 5, true);
            if (!((ArrayList) listN).isEmpty()) {
                this.f170396f = ((uf4.u) n0.g0(listN)).f372698a;
            } else {
                this.f170396f = this.f170397g;
            }
            int i17 = this.f170396f;
            Calendar calendar = Calendar.getInstance();
            calendar.set(i17 / 10000, ((i17 % 10000) / 100) - 1, i17 % 100);
            int i18 = this.f170397g;
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(i18 / 10000, ((i18 % 10000) / 100) - 1, i18 % 100);
            while (calendar.compareTo(calendar2) <= 0) {
                Object objClone = calendar.clone();
                o.e(objClone, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar3 = (Calendar) objClone;
                calendar.set(5, calendar.getActualMaximum(5));
                if (calendar.compareTo(calendar2) > 0) {
                    calendar.set(5, calendar2.get(5));
                }
                int iT = r1.t(calendar3.getTimeInMillis());
                int iT2 = r1.t(calendar.getTimeInMillis());
                t tVar = new t();
                tVar.f372693a = ((iT / 100) * 100) + 1;
                Calendar calendar4 = Calendar.getInstance();
                calendar4.set(iT2 / 10000, ((iT2 % 10000) / 100) - 1, 1);
                tVar.f372694b = ((iT2 / 100) * 100) + calendar4.getActualMaximum(5);
                arrayList.add(0, tVar);
                calendar.add(5, 1);
            }
        } else {
            t tVar2 = new t();
            tVar2.f372693a = this.f170396f;
            tVar2.f372694b = this.f170397g;
            arrayList.add(0, tVar2);
        }
        if (this.f170403p == 1) {
            p pVar2 = this.f170411x;
            if (pVar2 == null) {
                o.o("ledgerDataCenter");
                throw null;
            }
            listM = pVar2.l(this.f170404q, arrayList);
        } else {
            p pVar3 = this.f170411x;
            if (pVar3 == null) {
                o.o("ledgerDataCenter");
                throw null;
            }
            listM = pVar3.m(this.f170404q, arrayList);
        }
        List list = this.f170408u;
        ArrayList arrayList2 = (ArrayList) list;
        arrayList2.clear();
        RecyclerView recyclerView = this.B;
        if (recyclerView == null) {
            o.o("listView");
            throw null;
        }
        recyclerView.setVisibility(0);
        StringBuilder sb6 = new StringBuilder("updateRecyclerView start:");
        sb6.append(this.f170396f);
        sb6.append(" end:");
        sb6.append(this.f170397g);
        sb6.append(" MODE_DAY:");
        sb6.append(this.f170403p == 1);
        m2.j("MicroMsg.WalletLedgerMainUI", sb6.toString(), null);
        if (listM.isEmpty()) {
            LinearLayout linearLayout = this.f170413z;
            if (linearLayout == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout.setVisibility(0);
            RecyclerView recyclerView2 = this.B;
            if (recyclerView2 == null) {
                o.o("listView");
                throw null;
            }
            recyclerView2.setVisibility(8);
            TextView textView = this.A;
            if (textView == null) {
                o.o("lastMonthBtn");
                throw null;
            }
            textView.setVisibility(8);
            View view = this.C;
            if (view == null) {
                o.o("headerLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            k kVar = new k();
            kVar.f391672a = this.f170405r;
            kVar.f391673b = this.f170396f;
            kVar.f391674c = this.f170397g;
            arrayList2.add(new j(1, kVar, null));
            this.f170402o = kVar;
            u uVar = this.E;
            if (uVar == null) {
                o.o("header");
                throw null;
            }
            uVar.f391736c = this.f170405r;
            int i19 = kVar.f391673b;
            int i26 = kVar.f391674c;
            k kVar2 = this.f170402o;
            o.d(kVar2);
            str2 = "headerLayout";
            long j16 = kVar2.f391675d;
            k kVar3 = this.f170402o;
            o.d(kVar3);
            str = "listView";
            uVar.b(i19, i26, j16, kVar3.f391676e);
            str3 = "noTradeLayout";
            str4 = "lastMonthBtn";
        } else {
            str = "listView";
            str2 = "headerLayout";
            LinearLayout linearLayout2 = this.f170413z;
            if (linearLayout2 == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout2.setVisibility(8);
            RecyclerView recyclerView3 = this.B;
            if (recyclerView3 == null) {
                o.o(str);
                throw null;
            }
            recyclerView3.setVisibility(0);
            TextView textView2 = this.A;
            if (textView2 == null) {
                o.o("lastMonthBtn");
                throw null;
            }
            textView2.setVisibility(8);
            View view2 = this.C;
            if (view2 == null) {
                o.o(str2);
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            u uVar2 = this.E;
            if (uVar2 == null) {
                o.o("header");
                throw null;
            }
            uVar2.f391736c = this.f170405r;
            str3 = "noTradeLayout";
            str4 = "lastMonthBtn";
            uVar2.b(((t) listM.get(0)).f372693a, ((t) listM.get(0)).f372694b, ((t) listM.get(0)).f372696d, ((t) listM.get(0)).f372695c);
            M6(listM, list);
        }
        i iVar = this.f170409v;
        if (iVar == null) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            i iVar2 = new i(context, list);
            this.f170409v = iVar2;
            String str5 = this.f170395e;
            o.g(str5, "<set-?>");
            iVar2.f391660f = str5;
            i iVar3 = this.f170409v;
            o.d(iVar3);
            iVar3.f391665n = new k0(this);
            RecyclerView recyclerView4 = this.B;
            if (recyclerView4 == null) {
                o.o(str);
                throw null;
            }
            recyclerView4.setAdapter(this.f170409v);
            RecyclerView recyclerView5 = this.B;
            if (recyclerView5 == null) {
                o.o(str);
                throw null;
            }
            recyclerView5.setLayoutManager(new LinearLayoutManager(getContext()));
            RecyclerView recyclerView6 = this.B;
            if (recyclerView6 == null) {
                o.o(str);
                throw null;
            }
            recyclerView6.f(this.H);
        } else {
            o.g(list, "<set-?>");
            iVar.f391659e = list;
        }
        i iVar4 = this.f170409v;
        if (iVar4 != null) {
            iVar4.f391661g = 0;
        }
        if (iVar4 != null && iVar4.f391661g == 1) {
            RecyclerView recyclerView7 = this.B;
            if (recyclerView7 == null) {
                o.o(str);
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView7.getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(1);
            Collections.reverse(arrayList5);
            a.d(linearLayoutManager, arrayList5.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            linearLayoutManager.scrollToPosition(((Integer) arrayList5.get(0)).intValue());
            a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        }
        if (this.f170405r == 1) {
            i iVar5 = this.f170409v;
            if (iVar5 != null) {
                iVar5.f391662h = ((j) n0.g0(list)).f391668b.f391673b <= this.f170398h ? 0 : 1;
            }
        } else {
            i iVar6 = this.f170409v;
            if (iVar6 != null) {
                iVar6.f391662h = 0;
            }
        }
        i iVar7 = this.f170409v;
        o.d(iVar7);
        iVar7.notifyDataSetChanged();
        if (i16 > 0) {
            int i27 = -1;
            this.f170400m = -1;
            Iterator it = arrayList2.iterator();
            int i28 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i29 = i28 + 1;
                if (i28 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                j jVar = (j) next;
                if (jVar.f391667a == 1) {
                    int i36 = jVar.f391668b.f391673b / 100;
                    if (i36 == i16) {
                        i27 = i28;
                        break;
                    } else if (i36 < i16) {
                        this.f170400m = i36;
                        break;
                    }
                }
                i28 = i29;
            }
            m2.j("MicroMsg.WalletLedgerMainUI", "scrollToPosition total:" + arrayList2.size() + " selectMonth:" + i16 + " targetIndex:" + i27 + " lastTradeMonth:" + this.f170400m, null);
            if (i27 >= 0) {
                TextView textView3 = this.A;
                if (textView3 == null) {
                    o.o(str4);
                    throw null;
                }
                textView3.setVisibility(8);
                N6(i27);
            } else {
                LinearLayout linearLayout3 = this.f170413z;
                if (linearLayout3 == null) {
                    o.o(str3);
                    throw null;
                }
                linearLayout3.setVisibility(0);
                RecyclerView recyclerView8 = this.B;
                if (recyclerView8 == null) {
                    o.o(str);
                    throw null;
                }
                recyclerView8.setVisibility(8);
                TextView textView4 = this.A;
                if (textView4 == null) {
                    o.o(str4);
                    throw null;
                }
                textView4.setVisibility(0);
                arrayList2.clear();
                k kVar4 = new k();
                kVar4.f391672a = this.f170405r;
                int i37 = i16 * 100;
                kVar4.f391673b = i37 + 1;
                kVar4.f391674c = i37 + 31;
                arrayList2.add(new j(1, kVar4, null));
                this.f170402o = kVar4;
                View view3 = this.C;
                if (view3 == null) {
                    o.o(str2);
                    throw null;
                }
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "updateRecyclerView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                u uVar3 = this.E;
                if (uVar3 == null) {
                    o.o("header");
                    throw null;
                }
                uVar3.f391736c = this.f170405r;
                k kVar5 = this.f170402o;
                o.d(kVar5);
                int i38 = kVar5.f391673b;
                k kVar6 = this.f170402o;
                o.d(kVar6);
                int i39 = kVar6.f391674c;
                k kVar7 = this.f170402o;
                o.d(kVar7);
                long j17 = kVar7.f391675d;
                k kVar8 = this.f170402o;
                o.d(kVar8);
                uVar3.b(i38, i39, j17, kVar8.f391676e);
            }
            z16 = false;
        } else {
            z16 = false;
            N6(0);
        }
        r4 r4VarH = r4.H("mmkv.wallet");
        if (r4VarH.getBoolean("MMKV_KEY_WALLET_LEDGER_HAS_EXPLAIN", z16)) {
            return;
        }
        o3 o3Var = new o3(getContext(), 2, 2);
        o3Var.v(1);
        o3Var.w(getContext().getString(R.string.f46425vi));
        o3Var.x(getContext().getResources().getColor(R.color.FG_0));
        o3Var.q(getContext().getString(R.string.lhe));
        oj.o0(o3Var.f198552x.getPaint(), 0.8f);
        oj.o0(o3Var.C.getPaint(), 0.8f);
        o3Var.F = new j0(o3Var);
        View viewInflate = View.inflate(getContext(), R.layout.ddz, null);
        oj.o0(((TextView) viewInflate.findViewById(R.id.gw8)).getPaint(), 0.8f);
        o3Var.j(viewInflate);
        o3Var.A();
        r4VarH.putBoolean("MMKV_KEY_WALLET_LEDGER_HAS_EXPLAIN", true);
    }

    public final void P6(int i16) {
        int i17 = this.f170403p;
        if (i17 == 1) {
            TextView textView = this.D;
            if (textView != null) {
                textView.setText(getContext().getString(R.string.m2m));
                return;
            } else {
                o.o("switchBtn");
                throw null;
            }
        }
        if (i17 != 2) {
            return;
        }
        TextView textView2 = this.D;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R.string.m2l));
        } else {
            o.o("switchBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45605de3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideLoading() {
        Dialog dialog = this.f170410w;
        if (dialog != null) {
            o.d(dialog);
            if (dialog.isShowing()) {
                Dialog dialog2 = this.f170410w;
                o.d(dialog2);
                dialog2.dismiss();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int iU = r1.u(0L, "yyyyMM");
        int i16 = iU * 100;
        this.f170396f = i16 + 1;
        Calendar calendar = Calendar.getInstance();
        calendar.set(iU / 100, (iU % 100) - 1, 1);
        this.f170397g = i16 + calendar.getActualMaximum(5);
        View viewFindViewById = findViewById(R.id.pym);
        o.f(viewFindViewById, "findViewById(...)");
        ((LinearLayout) viewFindViewById).setOnClickListener(this.F);
        View viewFindViewById2 = findViewById(R.id.pyo);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f170412y = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.py5);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f170413z = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q2v);
        o.f(viewFindViewById4, "findViewById(...)");
        this.B = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.qxw);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.A = textView;
        textView.setOnClickListener(new z(this));
        TextView textView2 = this.A;
        if (textView2 == null) {
            o.o("lastMonthBtn");
            throw null;
        }
        r1.d(textView2);
        View viewFindViewById6 = findViewById(R.id.qxx);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        this.D = textView3;
        r1.d(textView3);
        TextView textView4 = this.D;
        if (textView4 == null) {
            o.o("switchBtn");
            throw null;
        }
        textView4.setOnClickListener(new a0(this));
        P6(this.f170403p);
        View viewFindViewById7 = findViewById(R.id.q2n);
        o.f(viewFindViewById7, "findViewById(...)");
        this.C = viewFindViewById7;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        View view = this.C;
        if (view == null) {
            o.o("headerLayout");
            throw null;
        }
        u uVar = new u(context, view);
        this.E = uVar;
        uVar.a(new b0(this));
        u uVar2 = this.E;
        if (uVar2 == null) {
            o.o("header");
            throw null;
        }
        uVar2.f391736c = this.f170405r;
        View view2 = this.C;
        if (view2 == null) {
            o.o("headerLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35701jf));
        hideActionbarLine();
        setMMTitle(getResources().getString(R.string.f49286lh0));
        m2.j("MicroMsg.WalletLedgerMainUI", "onCreate", null);
        String stringExtra = getIntent().getStringExtra("key_talker");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f170395e = stringExtra;
        initView();
        WeakReference weakReference = new WeakReference(this);
        p pVarA = p.f372672f.a(this.f170395e);
        this.f170411x = pVarA;
        pVarA.p(new y(weakReference));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void showLoading() {
        Dialog dialog = this.f170410w;
        if (dialog == null) {
            this.f170410w = e1.P(this, "", getString(R.string.ggd), false, true, this.I);
            return;
        }
        o.d(dialog);
        if (dialog.isShowing()) {
            return;
        }
        Dialog dialog2 = this.f170410w;
        o.d(dialog2);
        dialog2.show();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h.class);
    }
}
