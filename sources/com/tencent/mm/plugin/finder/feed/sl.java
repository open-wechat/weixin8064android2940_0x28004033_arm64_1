package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.fx4;
import wq4.hx4;
import wq4.kx4;
import wq4.yw4;
import wq4.zw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class sl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ vl f103163d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f103164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl(vl vlVar, MMActivity mMActivity) {
        super(1);
        this.f103163d = vlVar;
        this.f103164e = mMActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View viewP;
        com.tencent.mm.plugin.finder.feed.model.p5 p5Var;
        zw5 zw5Var;
        fx4 fx4Var;
        String str;
        String str2;
        String str3;
        hx4 hx4Var;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        vl vlVar = this.f103163d;
        j1 j1Var = vlVar.f103192f;
        cm cmVar = j1Var instanceof cm ? (cm) j1Var : null;
        if (cmVar != null && (it instanceof com.tencent.mm.plugin.finder.feed.model.p5) && (zw5Var = (p5Var = (com.tencent.mm.plugin.finder.feed.model.p5) it).f102392a) != null && (fx4Var = zw5Var.f416444d) != null) {
            StringBuilder sb6 = new StringBuilder();
            zw5 zw5Var2 = p5Var.f102392a;
            if (zw5Var2 != null) {
                int i16 = zw5Var2.f416445e;
                cmVar.f100630w = i16;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiFeedUIContract.PoiFeedViewCallback", "refreshHeader poiSourceFlag:" + i16, null);
            }
            yw4 yw4Var = fx4Var.f399475d;
            if (yw4Var != null && (hx4Var = yw4Var.f415577f) != null) {
                cmVar.f100631x = hx4Var.f401130e;
                cmVar.f100632y = hx4Var.f401129d;
            }
            cm.R(cmVar, null, yw4Var != null ? yw4Var.f415576e : null, null, null, 12, null);
            sb6.append("Name=");
            yw4 yw4Var2 = fx4Var.f399475d;
            String str4 = yw4Var2 != null ? yw4Var2.f415576e : null;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            yw4 yw4Var3 = fx4Var.f399475d;
            String str5 = yw4Var3 != null ? yw4Var3.f415576e : null;
            if (str5 == null) {
                str5 = "";
            }
            cmVar.f100633z = str5;
            if (p5Var.f102393b) {
                str = "toString(...)";
            } else {
                str = "toString(...)";
                cm.R(cmVar, null, yw4Var3 != null ? yw4Var3.f415580i : null, null, null, 12, null);
                StringBuilder sb7 = new StringBuilder();
                if (cmVar.f100630w != 4) {
                    yw4 yw4Var4 = fx4Var.f399475d;
                    String str6 = yw4Var4 != null ? yw4Var4.f415583o : null;
                    if (str6 == null) {
                        str6 = "";
                    }
                    sb7.append(str6);
                    yw4 yw4Var5 = fx4Var.f399475d;
                    String str7 = yw4Var5 != null ? yw4Var5.f415584p : null;
                    if (str7 == null) {
                        str7 = "";
                    }
                    sb7.append(str7);
                    yw4 yw4Var6 = fx4Var.f399475d;
                    String str8 = yw4Var6 != null ? yw4Var6.f415585q : null;
                    if (str8 == null) {
                        str8 = "";
                    }
                    sb7.append(str8);
                }
                yw4 yw4Var7 = fx4Var.f399475d;
                String str9 = yw4Var7 != null ? yw4Var7.f415586r : null;
                if (str9 == null) {
                    str9 = "";
                }
                sb7.append(str9);
                String string = sb7.toString();
                kotlin.jvm.internal.o.f(string, str);
                zl zlVar = new zl(cmVar, it);
                if (!p5Var.f102394c) {
                    cmVar.Q(null, string, Integer.valueOf(R.string.eu_), zlVar);
                }
                sb6.append("|Nation=");
                yw4 yw4Var8 = fx4Var.f399475d;
                String str10 = yw4Var8 != null ? yw4Var8.f415588t : null;
                if (str10 == null) {
                    str10 = "";
                }
                sb6.append(str10);
                sb6.append("|Province=");
                yw4 yw4Var9 = fx4Var.f399475d;
                String str11 = yw4Var9 != null ? yw4Var9.f415583o : null;
                if (str11 == null) {
                    str11 = "";
                }
                sb6.append(str11);
                zw4 zw4Var = fx4Var.f399482n;
                cm.R(cmVar, null, (zw4Var == null || (str3 = zw4Var.f416440d) == null) ? null : wk5.i0.r(str3, "\n", " ", false), Integer.valueOf(R.string.eub), null, 8, null);
                kx4 kx4Var = fx4Var.f399476e;
                List<String> listA0 = (kx4Var == null || (str2 = kx4Var.f403547m) == null) ? null : wk5.n0.a0(str2, new char[]{';'}, false, 0, 6, null);
                am amVar = new am(cmVar);
                if ((listA0 != null ? listA0.size() : 0) <= 1) {
                    kx4 kx4Var2 = fx4Var.f399476e;
                    cmVar.Q(null, kx4Var2 != null ? kx4Var2.f403547m : null, Integer.valueOf(R.string.eud), new yl(amVar, fx4Var));
                } else if (listA0 != null) {
                    for (String str12 : listA0) {
                        TextView textView = new TextView(cmVar.f101159d);
                        textView.setText(str12);
                        cmVar.S(textView, str12, str12, new xl(amVar, str12));
                    }
                }
                kx4 kx4Var3 = fx4Var.f399476e;
                cm.R(cmVar, null, (kx4Var3 != null ? kx4Var3.f403542e : 0.0f) > 0.0f ? kx4Var3 != null ? kx4Var3.f403555u : null : "", Integer.valueOf(R.string.euc), null, 8, null);
            }
            kotlin.jvm.internal.o.f(sb6.toString(), str);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        }
        if (vlVar.f103191e.getSize() == 0) {
            j1 j1Var2 = vlVar.f103192f;
            if (j1Var2 != null && (viewP = j1Var2.p()) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setBackground(this.f103164e.getDrawable(R.color.a9e));
                TextView textView2 = (TextView) viewP.findViewById(R.id.dft);
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                View viewFindViewById = viewP.findViewById(R.id.lbi);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = viewP.findViewById(R.id.m2g);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            j1 j1Var3 = vlVar.f103192f;
            RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var3 != null ? j1Var3.f101166n : null;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableLoadMore(false);
            }
        } else {
            j1 j1Var4 = vlVar.f103192f;
            View viewP2 = j1Var4 != null ? j1Var4.p() : null;
            if (viewP2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                View view = viewP2;
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
