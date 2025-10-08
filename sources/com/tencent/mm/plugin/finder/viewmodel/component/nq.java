package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ip1;
import wq4.j75;
import wq4.kw0;
import wq4.wj2;
import wq4.y11;

/* loaded from: classes6.dex */
public final class nq extends UIComponent implements af4.p {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f127211d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f127212e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f127213f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f127214g;

    /* renamed from: h, reason: collision with root package name */
    public y11 f127215h;

    /* renamed from: i, reason: collision with root package name */
    public wq4.j7 f127216i;

    /* renamed from: m, reason: collision with root package name */
    public int f127217m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127214g = new ArrayList();
        this.f127215h = new y11();
    }

    public static final void B3(nq nqVar, String str) {
        nqVar.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("allow_mix_content_mode", false);
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
        oq4.l.j(nqVar.getContext(), "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public static final void C3(nq nqVar, long j16, View view, TextView textView, cq cqVar) {
        BigDecimal bigDecimal;
        String string;
        nqVar.getClass();
        if (j16 <= 0) {
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$FinderLiveIncomePageItemData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$FinderLiveIncomePageItemData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$FinderLiveIncomePageItemData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "showPendingBalance", "(JLandroid/view/View;Landroid/widget/TextView;Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$FinderLiveIncomePageItemData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        md2.j4 j4Var = md2.j4.f304079a;
        String strT = ah0.v.t(j16);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        try {
            if (com.tencent.mm.sdk.platformtools.x8.F(strT, 0.0d) == 0.0d) {
                string = "0";
            } else {
                int length = strT.length() - 1;
                int i16 = 0;
                boolean z16 = false;
                while (i16 <= length) {
                    boolean z17 = kotlin.jvm.internal.o.i(strT.charAt(!z16 ? i16 : length), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z17) {
                        i16++;
                    } else {
                        z16 = true;
                    }
                }
                string = strT.subSequence(i16, length + 1).toString();
            }
            BigDecimal bigDecimal2 = new BigDecimal(string);
            int i17 = 2;
            int i18 = 0;
            boolean z18 = false;
            while (i18 <= i17) {
                boolean z19 = kotlin.jvm.internal.o.i("100".charAt(!z18 ? i18 : i17), 32) <= 0;
                if (z18) {
                    if (!z19) {
                        break;
                    } else {
                        i17--;
                    }
                } else if (z19) {
                    i18++;
                } else {
                    z18 = true;
                }
            }
            bigDecimal = bigDecimal2.divide(new BigDecimal("100".subSequence(i18, i17 + 1).toString()), 2, roundingMode);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderUtil2", e16, "", new Object[0]);
            bigDecimal = new BigDecimal(0);
        }
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{bigDecimal != null ? Double.valueOf(bigDecimal.doubleValue()) : null}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        if (textView != null) {
            textView.setText(view.getContext().getResources().getString(R.string.e3y, str));
        }
        if (view != null) {
            view.setOnClickListener(new mq(nqVar, cqVar));
        }
    }

    public final void D3() {
        int i16;
        Resources resources;
        int i17;
        x52.nl nlVar = x52.nl.f420402a;
        View viewFindViewById = findViewById(R.id.f39801vo);
        if (viewFindViewById == null) {
            return;
        }
        WeImageView weImageView = (WeImageView) findViewById(R.id.f39800vn);
        TextView textView = (TextView) findViewById(R.id.f39802vp);
        WeImageView weImageView2 = (WeImageView) findViewById(R.id.f39799vm);
        View viewFindViewById2 = findViewById(R.id.f39798vl);
        wq4.j7 j7Var = this.f127216i;
        if (j7Var != null) {
            FinderJumpInfo finderJumpInfo = j7Var != null ? (FinderJumpInfo) j7Var.getCustom(2) : null;
            if (finderJumpInfo != null) {
                String jump_id = finderJumpInfo.getJump_id();
                if (!(jump_id == null || jump_id.length() == 0)) {
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_ID_STRING_SYNC;
                    String strV = r2VarD.v(y2Var, "");
                    com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_FETCH_TIME_INT_SYNC;
                    int iR = r2VarD2.r(y2Var2, 0);
                    com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_CLICK_BOOLEAN_SYNC;
                    boolean zO = r2VarD3.o(y2Var3, false);
                    int iE = nt0.kc.e();
                    if (!kotlin.jvm.internal.o.b(strV, finderJumpInfo.getJump_id())) {
                        i16 = 0;
                        com.tencent.mm.storage.r2 r2VarD4 = rg0.j1.u().d();
                        String jump_id2 = finderJumpInfo.getJump_id();
                        if (jump_id2 == null) {
                            jump_id2 = "";
                        }
                        r2VarD4.x(y2Var, jump_id2);
                        rg0.j1.u().d().x(y2Var2, Integer.valueOf(iE));
                        rg0.j1.u().d().x(y2Var3, Boolean.FALSE);
                    } else {
                        if (zO) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "has clicked lastId:" + strV, null);
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return;
                        }
                        if (iR > 0 && iE - iR > j7Var.getInteger(1)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "out of active_time, lastId:" + strV + ", current:" + iE + ", lastFetchTime:" + iR + ", " + j7Var.getInteger(1), null);
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return;
                        }
                        i16 = 0;
                    }
                    if (j7Var.getInteger(5) == 2) {
                        if (weImageView != null) {
                            weImageView.s(R.raw.icons_outlined_error, R.color.f35373ac);
                        }
                        if (com.tencent.mm.ui.oj.C()) {
                            resources = getContext().getResources();
                            i17 = R.drawable.cnv;
                        } else {
                            resources = getContext().getResources();
                            i17 = R.drawable.cnu;
                        }
                        viewFindViewById.setBackground(resources.getDrawable(i17));
                        if (textView != null) {
                            textView.setTextColor(getContext().getResources().getColor(R.color.FG_1));
                        }
                        if (weImageView2 != null) {
                            weImageView2.s(R.raw.icons_outlined_arrow, R.color.FG_1);
                        }
                    } else {
                        if (weImageView != null) {
                            weImageView.s(R.raw.live_announce_icon, R.color.f35393an);
                        }
                        viewFindViewById.setBackground(getContext().getResources().getDrawable(R.drawable.ajt));
                        if (textView != null) {
                            textView.setTextColor(getContext().getResources().getColor(R.color.f35393an));
                        }
                        if (weImageView2 != null) {
                            weImageView2.s(R.raw.icons_outlined_arrow, R.color.f35393an);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList3);
                    FinderJumpInfo finderJumpInfo2 = finderJumpInfo;
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(i16)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (textView != null) {
                        String string = j7Var.getString(i16);
                        textView.setText(string != null ? string : "");
                    }
                    boolean z16 = j7Var.getBoolean(3);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(new jq(finderJumpInfo2, viewFindViewById, z16, this));
                    }
                    if (z16) {
                        if (weImageView != null) {
                            weImageView.setVisibility(i16);
                        }
                        if (weImageView2 == null) {
                            return;
                        }
                        weImageView2.setVisibility(i16);
                        return;
                    }
                    if (j7Var.getInteger(5) == 2) {
                        if (weImageView != null) {
                            weImageView.setVisibility(i16);
                        }
                        if (weImageView2 == null) {
                            return;
                        }
                        weImageView2.setVisibility(8);
                        return;
                    }
                    if (weImageView != null) {
                        weImageView.setVisibility(8);
                    }
                    if (weImageView2 != null) {
                        weImageView2.setVisibility(8);
                    }
                    if (textView == null) {
                        return;
                    }
                    textView.setGravity(17);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "jumpInfo or id is empty", null);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC", "refreshAnnouncement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void E3(y11 y11Var) {
        int i16;
        j75 j75Var;
        this.f127215h = y11Var;
        LinkedList list = y11Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getItems(...)");
        ArrayList<ip1> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((ip1) next).getInteger(0) == 4 ? 1 : 0) != 0) {
                arrayList.add(next);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "refreshData size:" + arrayList.size(), null);
        ArrayList arrayList2 = this.f127214g;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (ip1 ip1Var : arrayList) {
            kotlin.jvm.internal.o.d(ip1Var);
            cq cqVar = new cq(ip1Var);
            kw0 kw0Var = (kw0) cqVar.f126009d.getCustom(9);
            if (kw0Var != null) {
                cqVar.f126010e = Long.valueOf(kw0Var.getLong(i16));
                wj2 wj2Var = (wj2) kw0Var.getCustom(5);
                if (wj2Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "has_realname_auth:" + wj2Var.getBoolean(5) + " appid:" + wj2Var.getString(i16) + ", category_id:" + wj2Var.getList(1), null);
                    j75Var = new j75();
                    j75Var.f402153d = wj2Var.getString(i16);
                    j75Var.f402154e = wj2Var.getList(1);
                    j75Var.f402155f = wj2Var.getInteger(2);
                    j75Var.f402156g = wj2Var.getString(3);
                    j75Var.f402157h = wj2Var.getString(4);
                    j75Var.f402158i = wj2Var.getBoolean(5) ? 2 : 1;
                } else {
                    j75Var = null;
                }
                cqVar.f126012g = j75Var;
                cqVar.f126011f = null;
                cqVar.f126013h = kw0Var.getString(1);
                cqVar.f126014i = Long.valueOf(kw0Var.getLong(2));
                cqVar.f126015m = (FinderJumpInfo) kw0Var.getCustom(3);
                cqVar.f126016n = kw0Var.getInteger(4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "encashScene:" + cqVar.f126016n + ", encashInterceptJumpInfo, " + cqVar.a(), null);
            }
            arrayList3.add(cqVar);
            i16 = 0;
        }
        arrayList2.addAll(arrayList3);
    }

    public final void F3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", "refreshEncashInfo", null);
        g32.s0 s0Var = new g32.s0(np2.c.e(getContext()));
        qp2.j.r(s0Var, getContext(), null, 0L, 6, null);
        s0Var.j().K(new lq(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.asy;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.nq.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        F3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127214g = new ArrayList();
        this.f127215h = new y11();
    }
}
