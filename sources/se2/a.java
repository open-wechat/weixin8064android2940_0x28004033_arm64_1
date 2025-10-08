package se2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import md2.k4;
import qe2.l3;
import wq4.tr1;
import wq4.x24;
import wq4.xr1;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xd2.x f354986d;

    /* renamed from: e */
    public final /* synthetic */ n f354987e;

    /* renamed from: f */
    public final /* synthetic */ boolean f354988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(xd2.x xVar, n nVar, boolean z16) {
        super(0);
        this.f354986d = xVar;
        this.f354987e = nVar;
        this.f354988f = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Integer num;
        String string;
        x24 x24Var;
        FinderLiveLotteryCardGiftWidget finderLiveLotteryCardGiftWidget;
        xd2.x xVar = this.f354986d;
        tr1 tr1Var = xVar.f422778d;
        if (tr1Var != null) {
            int i16 = xVar.f422775a;
            int iJ0 = xVar.f422776b;
            n nVar = this.f354987e;
            m2.j(nVar.B, "anchorOpenCard lotteryInfo:" + ah0.b0.g(tr1Var) + ", status:" + i16 + ",statusChange:" + this.f354988f + ",haveLottering:" + xVar.f422777c + ",,localRemainTime:" + iJ0, null);
            if (i16 == 1) {
                nVar.z1(0);
                int integer = tr1Var.getInteger(1);
                int integer2 = tr1Var.getInteger(2);
                int integer3 = tr1Var.getInteger(3);
                if (iJ0 < 0 || iJ0 >= integer2 - integer) {
                    iJ0 = k4.f304092a.J0(integer, integer2, integer3);
                }
                int i17 = iJ0;
                TextView textView = nVar.H;
                ViewGroup viewGroup = nVar.f3734d;
                if (textView != null) {
                    String string2 = viewGroup.getContext().getResources().getString(R.string.dps);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{xi0.l.a(xi0.m.f423963a, i17, ":", false, false, false, 24, null)}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    textView.setText(str);
                }
                if (tr1Var.getInteger(7) > 0) {
                    TextView textView2 = nVar.I;
                    if (textView2 != null) {
                        String string3 = viewGroup.getContext().getResources().getString(R.string.dop);
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        String str2 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(tr1Var.getInteger(7))}, 1));
                        kotlin.jvm.internal.o.f(str2, "format(...)");
                        textView2.setText(str2);
                    }
                    TextView textView3 = nVar.f355073J;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                } else {
                    TextView textView4 = nVar.I;
                    if (textView4 != null) {
                        textView4.setText(viewGroup.getContext().getResources().getString(R.string.dr1));
                    }
                    TextView textView5 = nVar.f355073J;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                }
                nVar.A1(nVar.G, tr1Var);
                TextView textView6 = nVar.K;
                if (textView6 != null) {
                    l3.f336213a.f(textView6);
                }
                xr1 xr1Var = (xr1) tr1Var.getCustom(14);
                if (xr1Var != null && xr1Var.getInteger(0) == 2) {
                    View view = nVar.W;
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryRunning$updateGiftInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryRunning$updateGiftInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    TextView textView7 = nVar.G;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    xr1 xr1Var2 = (xr1) tr1Var.getCustom(14);
                    if (xr1Var2 == null || (finderLiveLotteryCardGiftWidget = nVar.V) == null) {
                        num = null;
                    } else {
                        int i18 = FinderLiveLotteryCardGiftWidget.f113912i;
                        num = null;
                        finderLiveLotteryCardGiftWidget.b(xr1Var2, null);
                    }
                    TextView textView8 = nVar.X;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                    }
                    xr1 xr1Var3 = (xr1) tr1Var.getCustom(14);
                    Integer numValueOf = (xr1Var3 == null || (x24Var = (x24) xr1Var3.getCustom(2)) == null) ? num : Integer.valueOf(x24Var.getInteger(0));
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        string = a3.f181960a.getString(R.string.lim);
                        kotlin.jvm.internal.o.d(string);
                    } else {
                        string = a3.f181960a.getString(R.string.lin);
                        kotlin.jvm.internal.o.d(string);
                    }
                    TextView textView9 = nVar.X;
                    if (textView9 != null) {
                        textView9.setText(a3.f181960a.getString(R.string.li5, string, Integer.valueOf(tr1Var.getInteger(6))));
                    }
                } else {
                    View view2 = nVar.W;
                    if (view2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryRunning$updateGiftInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryRunning$updateGiftInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    TextView textView10 = nVar.G;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                    }
                }
                nVar.K0(0);
            } else if (i16 == 2) {
                nVar.w1(xVar, tr1Var, i16, nVar.f355074p0);
            } else if (i16 == 3) {
                nVar.w1(xVar, tr1Var, i16, nVar.f355075x0);
            } else if (i16 == 4) {
                m2.j(nVar.B, "anchorLotteryCancelled id:" + tr1Var.getString(0), null);
                nVar.K0(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
