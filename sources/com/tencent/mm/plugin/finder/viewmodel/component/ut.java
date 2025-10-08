package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.vc2;
import wq4.wc2;
import wq4.xc2;

/* loaded from: classes2.dex */
public final class ut extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f128041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut(bu buVar, c75.s0 s0Var) {
        super(1);
        this.f128041d = buVar;
        this.f128042e = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        ma5.g gVarJ;
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("showSurveyLayout-1 feedId = ");
        long itemId = it.getItemId();
        bu buVar = this.f128041d;
        sb6.append(buVar.G3(itemId));
        sb6.append(", holder=");
        c75.s0 s0Var = this.f128042e;
        sb6.append(buVar.J3(s0Var));
        sb6.append(", itemView=");
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sb6.append(buVar.K3(itemView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        bu.A.add(Long.valueOf(it.getItemId()));
        xc2 xc2Var = (xc2) bu.C.get(Long.valueOf(it.getItemId()));
        if (xc2Var != null) {
            bu.D.put(Long.valueOf(it.getItemId()), new is(ks.f126921d, 0L, 0, buVar.f125897n, null, null, null, null, null, null, null, null, 4086, null));
            ji2.q.f280231h.a().g(xc2Var.getLong(0));
            vc2 vc2VarK4 = bu.k4(buVar, s0Var, null, 2, null);
            if (vc2VarK4 != null) {
                LinkedList list = vc2VarK4.getList(1);
                kotlin.jvm.internal.o.f(list, "getQuestions(...)");
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (((wc2) next).getLong(0) == vc2VarK4.getLong(2)) {
                        break;
                    }
                }
                wc2 wc2Var = (wc2) next;
                if (wc2Var != null) {
                    if (buVar.U3(s0Var)) {
                        buVar.X3(s0Var, wc2Var, null);
                    } else {
                        if (wc2Var.getInteger(3) != 1) {
                            int integer = wc2Var.getInteger(4);
                            if (integer == 1) {
                                buVar.b4(s0Var, wc2Var, null);
                            } else if (integer == 2) {
                                buVar.a4(s0Var, wc2Var, null);
                            }
                        } else {
                            buVar.Y3(s0Var, wc2Var, null);
                        }
                    }
                    xc2 xc2Var2 = (xc2) bu.C.get(Long.valueOf(((sf2.j5) s0Var.f20435i).getItemId()));
                    if (xc2Var2 != null) {
                        long j16 = xc2Var2.getLong(0);
                        long j17 = vc2VarK4.getLong(0);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "surveyShow taskId=" + j16 + ", surveyId=" + j17, null);
                        if (buVar.getActivity() instanceof MMActivity) {
                            gVarJ = new g32.n2(j16, j17).j();
                            AppCompatActivity activity = buVar.getActivity();
                            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                            gVarJ.m((MMActivity) activity);
                        } else {
                            gVarJ = new g32.n2(j16, j17).j();
                        }
                        gVarJ.s(xt.f128333a);
                    }
                }
            }
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.U7).getValue()).p()).intValue();
            long j18 = iIntValue == 0 ? (long) (xc2Var.getFloat(9) * 1000) : iIntValue * 1000;
            if (j18 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "showSurveyLayout timerHandler.postDelayed " + j18 + " ms", null);
                buVar.f125892f.postDelayed(new tt(buVar, s0Var), j18);
            }
        }
        return oh5.f0.f319900a;
    }
}
