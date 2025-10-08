package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public class mm extends fy3.e {
    public String B;
    public boolean C;
    public long D;
    public String E;
    public final pm F;
    public final rm G;
    public long H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f159930J;
    public final uu K;
    public int L;

    public mm(boolean z16, Activity activity, fy3.v vVar, String str, lm lmVar) {
        super(z16, activity, vVar, str);
        this.B = "";
        this.C = false;
        this.D = 0L;
        this.E = "";
        this.H = 0L;
        this.I = false;
        this.f159930J = false;
        this.L = 0;
        uu uuVar = new uu(activity, str, this.f234109n);
        this.K = uuVar;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        if (qy3.b.f340926a.a()) {
            uuVar.f160732i.alive();
        }
        uuVar.f160729f = uuVar.f160724a.getIntent().getIntExtra("sns_source", 0);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        this.F = new pm(new jm(this, lmVar), str, this.f234109n);
        this.G = new rm(new km(this, lmVar), str, this.f234109n);
        R(0L);
        P(false);
    }

    public static /* synthetic */ boolean H(mm mmVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = mmVar.I;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z16;
    }

    public static void I(mm mmVar) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        mmVar.getClass();
        SnsMethodCalculate.markStartTimeMs("findOutCorrectRecentLimitId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        if (mmVar.H != 0) {
            int i16 = 0;
            int i17 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) mmVar.f234103e;
                if (i17 >= arrayList.size()) {
                    break;
                }
                long j16 = ((SnsInfo) arrayList.get(i17)).field_snsId;
                if (j16 <= mmVar.H) {
                    mmVar.f234112q = j16;
                    i16 = i17;
                    break;
                }
                i17++;
            }
            if (i16 == 0 && !mmVar.f159930J) {
                mmVar.f234112q = 0L;
            }
        }
        SnsMethodCalculate.markEndTimeMs("findOutCorrectRecentLimitId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    public static /* synthetic */ uu J(mm mmVar) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        uu uuVar = mmVar.K;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return uuVar;
    }

    @Override // fy3.e
    public boolean A() {
        SnsMethodCalculate.markStartTimeMs("isSearchModeEnd", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = this.I;
        boolean z17 = !z16 || (z16 && this.f159930J);
        SnsMethodCalculate.markEndTimeMs("isSearchModeEnd", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z17;
    }

    public void K() {
        long j16;
        SnsMethodCalculate.markStartTimeMs("addSize", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        List list = this.f234103e;
        if (((ArrayList) list).isEmpty()) {
            j16 = 0;
        } else {
            j16 = ((SnsInfo) ((ArrayList) list).get(((ArrayList) list).size() - 1)).field_snsId;
        }
        R(j16);
        SnsMethodCalculate.markEndTimeMs("addSize", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    public String L() {
        SnsMethodCalculate.markStartTimeMs("getLimtiSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        String str = this.E;
        SnsMethodCalculate.markEndTimeMs("getLimtiSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return str;
    }

    public boolean M() {
        SnsMethodCalculate.markStartTimeMs("isSearchMode", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = this.I;
        SnsMethodCalculate.markEndTimeMs("isSearchMode", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z16;
    }

    public ArrayList N(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("makeGalleryItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        ArrayList arrayList = new ArrayList();
        this.L = i17;
        int i18 = 0;
        while (true) {
            List list = this.f234103e;
            if (i18 >= ((ArrayList) list).size()) {
                SnsMethodCalculate.markEndTimeMs("makeGalleryItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                return arrayList;
            }
            SnsInfo snsInfo = (SnsInfo) ((ArrayList) list).get(i18);
            int i19 = snsInfo.localid;
            if (snsInfo.getTimeLine() != null && snsInfo.getTimeLine().ContentObj != null && snsInfo.getTimeLine().ContentObj.f408750h.size() != 0 && (snsInfo.isPhoto() || snsInfo.getTimeLine().ContentObj.f408747e == 15)) {
                if (i19 == i16) {
                    this.L = arrayList.size();
                }
                Iterator it = snsInfo.getTimeLine().ContentObj.f408750h.iterator();
                int i26 = 0;
                while (it.hasNext()) {
                    q84 q84Var = (q84) it.next();
                    nu2 nu2Var = new nu2();
                    nu2Var.f406016d = q84Var;
                    nu2Var.f406017e = com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i19);
                    nu2Var.f406018f = snsInfo.getCreateTime();
                    nu2Var.f406019g = i26;
                    arrayList.add(nu2Var);
                    i26++;
                }
            }
            i18++;
        }
    }

    public void O(String str) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        P(true);
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    public void P(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        String str = this.E;
        pm pmVar = this.F;
        if (pmVar != null) {
            if (this.I) {
                rm rmVar = this.G;
                rmVar.getClass();
                SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                rmVar.a(z16);
                SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
            } else {
                boolean z17 = this.C;
                pmVar.getClass();
                SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                pmVar.f160233h = str;
                pmVar.f160234i = z17;
                pmVar.a(z16);
                SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q(java.util.List r13, java.util.Map r14, java.util.Map r15, java.util.Map r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.mm.Q(java.util.List, java.util.Map, java.util.Map, java.util.Map, int, int):void");
    }

    public final void R(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
        com.tencent.mm.plugin.sns.model.d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
        String str = this.f234114s;
        String strS0 = pw3.x0.s0(a2VarIc.P3(j16, d6VarJc.j(str), this.f234114s, this.f234109n));
        if (this.B.equals("")) {
            this.E = strS0;
        } else {
            if (strS0.compareTo(this.B) >= 0) {
                strS0 = this.B;
            }
            this.E = strS0;
        }
        long j17 = com.tencent.mm.plugin.sns.model.l4.hc().R0(str).y0().f412592e;
        if (j17 == 0) {
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return;
        }
        String strS02 = pw3.x0.s0(j17);
        if (this.E.equals("")) {
            this.E = strS02;
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else {
            if (strS02.compareTo(this.E) <= 0) {
                strS02 = this.E;
            }
            this.E = strS02;
            SnsMethodCalculate.markEndTimeMs("updateLimitSeq", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
    }

    @Override // fy3.e
    public void c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("browseFeed", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("browseFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (snsInfo != null) {
            String strS0 = pw3.x0.s0(snsInfo.field_snsId);
            ArrayList arrayList = (ArrayList) l0Var.f155141s;
            if (!arrayList.contains(strS0)) {
                arrayList.add(strS0);
            }
            if (com.tencent.mm.plugin.sns.model.s5.f(snsInfo).NewWithTaListCount > 0) {
                ArrayList arrayList2 = (ArrayList) l0Var.f155142t;
                if (!arrayList2.contains(strS0)) {
                    arrayList2.add(strS0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("browseFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("browseFeed", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        int i16 = this.f234113r;
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return i16;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        Object obj = ((ArrayList) this.f234103e).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        if (qy3.b.f340926a.a() && i16 == 0 && A()) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 7;
        }
        if (z(i16) && A()) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 0;
        }
        Map map = this.f234106h;
        int iIntValue = ((HashMap) map).get(Integer.valueOf(i16)) != null ? ((Integer) ((HashMap) map).get(Integer.valueOf(i16))).intValue() : -1;
        if (iIntValue == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsphotoAdapter", "unknow error " + iIntValue, null);
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 0;
        }
        SnsInfo snsInfo = (SnsInfo) getItem(iIntValue);
        if (snsInfo.isPhoto()) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 0;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 15) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 2;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 21) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 3;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 28 || snsInfo.getTimeLine().ContentObj.f408747e == 50 || snsInfo.getTimeLine().ContentObj.f408747e == 59 || snsInfo.getTimeLine().ContentObj.f408747e == 29 || snsInfo.getTimeLine().ContentObj.f408747e == 37 || snsInfo.getTimeLine().ContentObj.f408747e == 38 || snsInfo.getTimeLine().ContentObj.f408747e == 53 || snsInfo.getTimeLine().ContentObj.f408747e == 34 || snsInfo.getTimeLine().ContentObj.f408747e == 45 || snsInfo.getTimeLine().ContentObj.f408747e == 43 || snsInfo.getTimeLine().ContentObj.f408747e == 36 || snsInfo.getTimeLine().ContentObj.f408747e == 44 || snsInfo.getTimeLine().ContentObj.f408747e == 46 || snsInfo.getTimeLine().ContentObj.f408747e == 51 || snsInfo.getTimeLine().ContentObj.f408747e == 52 || snsInfo.getTimeLine().ContentObj.f408747e == 55 || snsInfo.getTimeLine().ContentObj.f408747e == 56) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 4;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 33) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 5;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 4) {
            if (kotlin.jvm.internal.o.b("wx5aa333606550dfd5", snsInfo.getTimeLine().AppInfo != null ? snsInfo.getTimeLine().AppInfo.f397209d : "")) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                return 6;
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_type_flag, v55.y.RepairerConfig_Mv_CardDownLevel_Int, 0) == 1) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                return 1;
            }
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 1;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 47) {
            if (z04.f.d(this.f234102d, snsInfo.getTimeLine())) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                return 6;
            }
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 1;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 42) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 6;
        }
        if (snsInfo.getTimeLine().ContentObj.f408747e == 39 && ((i17 = snsInfo.getTimeLine().ContentObj.f408760u) == 3 || i17 == 100000000)) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 4;
        }
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Exception {
        View viewP;
        kw kwVar;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        int itemViewType = getItemViewType(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsphotoAdapter", "position " + itemViewType, null);
        if (itemViewType == 7) {
            uu uuVar = this.K;
            uuVar.getClass();
            SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "createViews >> position: " + i16, null);
            Object tag = view != null ? view.getTag() : null;
            Activity activity = uuVar.f160724a;
            if (tag == null || !(view.getTag() instanceof kw)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "createViews >> convert view is null", null);
                viewP = com.tencent.mm.ui.ad.b(activity).inflate(R.layout.cuw, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewP, "inflate(...)");
                kwVar = new kw(viewP);
                viewP.setTag(kwVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "createViews >> convert view is no null", null);
                Object tag2 = view.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
                kwVar = (kw) tag2;
                viewP = view;
            }
            if (uuVar.f160728e.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "starFeed is empty", null);
                View viewA = kwVar.a();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper", "createView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper", "createView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            } else {
                if (kwVar.a().getVisibility() == 8) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "createViews >> parentView is gone to notify view", null);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
                    linearLayoutManager.Q(0);
                    View viewA2 = kwVar.a();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewA2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper", "createView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewA2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewA2, "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper", "createView", "(Landroid/view/View;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    SnsMethodCalculate.markStartTimeMs("getSlotList", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
                    SnsMethodCalculate.markEndTimeMs("getSlotList", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
                    RecyclerView recyclerView = kwVar.f159681b;
                    recyclerView.setLayoutManager(linearLayoutManager);
                    ArrayList arrayList3 = uuVar.f160728e;
                    fy3.y yVar = uuVar.f160727d;
                    yVar.v(arrayList3);
                    SnsMethodCalculate.markStartTimeMs("getSlotList", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
                    SnsMethodCalculate.markEndTimeMs("getSlotList", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
                    recyclerView.setAdapter(yVar);
                    kwVar.a().setOnClickListener(new qu(uuVar));
                }
                SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            }
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 0) {
            viewP = q(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 2) {
            viewP = r(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 3) {
            viewP = m(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 4) {
            viewP = l(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 5) {
            viewP = n(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else if (itemViewType == 6) {
            viewP = o(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        } else {
            viewP = p(i16, view);
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return viewP;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        SnsMethodCalculate.markStartTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        SnsMethodCalculate.markEndTimeMs("getViewTypeCount", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return 8;
    }

    @Override // fy3.e
    public boolean h(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("checkDateTvDisplay", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = true;
        if (!this.I) {
            SnsMethodCalculate.markEndTimeMs("checkDateTvDisplay", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return true;
        }
        if ((i16 != 1 || this.D != j16) && i16 <= 0 && !this.f159930J) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("checkDateTvDisplay", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z16;
    }

    @Override // fy3.e
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("checkToShowStarIcon", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = qy3.b.f340926a.a() && this.f234109n;
        SnsMethodCalculate.markEndTimeMs("checkToShowStarIcon", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z16;
    }

    @Override // fy3.e
    public void k(TextView textView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkYearTvView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        int i18 = i16 / 10000;
        int i19 = i17 / 10000;
        d(textView);
        boolean z16 = this.I;
        Activity activity = this.f234102d;
        if (z16) {
            if (i18 != 0 && i19 != i18) {
                B(textView);
                textView.setText(String.format(activity.getResources().getString(R.string.jh6), Integer.valueOf(i19)));
                textView.setVisibility(0);
                d(textView);
            }
        } else if (i18 == 0) {
            if (ws.f() != i19) {
                B(textView);
                textView.setText(String.format(activity.getResources().getString(R.string.jh6), Integer.valueOf(i19)));
                textView.setVisibility(0);
                d(textView);
            }
        } else if (i19 != i18) {
            B(textView);
            textView.setText(String.format(activity.getResources().getString(R.string.jh6), Integer.valueOf(i19)));
            textView.setVisibility(0);
            d(textView);
        }
        SnsMethodCalculate.markEndTimeMs("checkYearTvView", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        super.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
    }

    @Override // fy3.e
    public SnsInfo t(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        if (this.f234115t != snsInfo.localid) {
            SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return null;
        }
        SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(snsInfo.getLocalid());
        this.f234115t = -1;
        if (snsInfoB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsphotoAdapter", "getLastestSnsInfo failed to sight update snsInfo, fixPos:%d, localId:%s", Integer.valueOf(i16), Integer.valueOf(snsInfo.localid));
            SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsphotoAdapter", "getLastestSnsInfo success to update snsInfo, fixPos:%d, localId:%s", Integer.valueOf(i16), Integer.valueOf(snsInfo.localid));
        ((ArrayList) this.f234103e).set(i16, snsInfoB);
        pm pmVar = this.F;
        pmVar.getClass();
        SnsMethodCalculate.markStartTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        int i17 = 0;
        while (true) {
            if (i17 >= pmVar.f160229d.size()) {
                break;
            }
            SnsInfo snsInfo2 = (SnsInfo) pmVar.f160229d.get(i17);
            if (snsInfo2.localid == snsInfoB.localid && snsInfo2.getCreateTime() == snsInfoB.getCreateTime() && snsInfoB.field_snsId > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelfHelper", "updateItem %d >> ", Integer.valueOf(snsInfoB.localid));
                pmVar.f160229d.set(i17, snsInfoB);
                break;
            }
            i17++;
        }
        SnsMethodCalculate.markEndTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
        SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return snsInfoB;
    }

    @Override // fy3.e
    public int v() {
        SnsMethodCalculate.markStartTimeMs("getPositionTop", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        if (qy3.b.f340926a.a()) {
            SnsMethodCalculate.markEndTimeMs("getPositionTop", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return 1;
        }
        SnsMethodCalculate.markEndTimeMs("getPositionTop", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return 0;
    }

    @Override // fy3.e
    public boolean z(int i16) {
        SnsMethodCalculate.markStartTimeMs("isPositionGoToPhoto", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        boolean z16 = false;
        if (qy3.b.f340926a.a()) {
            if (this.f234109n && i16 == 1) {
                z16 = true;
            }
            SnsMethodCalculate.markEndTimeMs("isPositionGoToPhoto", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            return z16;
        }
        if (this.f234109n && i16 == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isPositionGoToPhoto", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        return z16;
    }
}
