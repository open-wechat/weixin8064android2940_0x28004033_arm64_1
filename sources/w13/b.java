package w13;

import android.animation.ValueAnimator;
import android.util.Pair;
import android.view.View;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.b2;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f388342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f388343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f388344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f388345g;

    public b(j jVar, String str, String str2, String str3) {
        this.f388345g = jVar;
        this.f388342d = str;
        this.f388343e = str2;
        this.f388344f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f388345g;
        ArrayList arrayList = (ArrayList) jVar.f388366d.f136419u;
        String str = this.f388342d;
        if (arrayList.contains(str)) {
            return;
        }
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = jVar.f388366d;
        ((ArrayList) luckyMoneyF2FQRCodeUI.f136419u).add(0, str);
        String str2 = this.f388343e;
        if (!b2.H(str2)) {
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66410a = str2;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            b1.ma().x0(q0Var);
        }
        ((HashMap) luckyMoneyF2FQRCodeUI.f136421v).put(str, str2);
        ShuffleView shuffleView = luckyMoneyF2FQRCodeUI.A;
        ArrayList arrayList2 = (ArrayList) shuffleView.f136449d;
        if (arrayList2.size() > 0) {
            if (shuffleView.f136454i.isStarted()) {
                shuffleView.f136454i.end();
            }
            if (shuffleView.f136453h.isStarted()) {
                shuffleView.f136453h.end();
            }
            View view = shuffleView.f136460r;
            if (view != null) {
                shuffleView.f136458p = view;
                arrayList2.remove(view);
                ValueAnimator valueAnimator = shuffleView.f136451f;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                shuffleView.i(shuffleView.f136461s);
                if (shuffleView.f136464v > 0) {
                    int iRandom = (int) (Math.random() * shuffleView.f136464v);
                    shuffleView.f136461s = iRandom;
                    shuffleView.f136460r = (View) arrayList2.get(iRandom);
                } else {
                    shuffleView.f136460r = null;
                    shuffleView.f136461s = 0;
                }
            } else {
                shuffleView.j((int) (Math.random() * shuffleView.f136464v));
                shuffleView.f136458p = shuffleView.f136460r;
                shuffleView.f136454i.addListener(new h0(shuffleView));
            }
        }
        ((ArrayList) luckyMoneyF2FQRCodeUI.B).remove(luckyMoneyF2FQRCodeUI.A.getExitView());
        luckyMoneyF2FQRCodeUI.H.c(0L, 60000L);
        ((LinkedList) luckyMoneyF2FQRCodeUI.f136423w).add(new Pair(str2, Integer.valueOf(x8.O(this.f388344f, 0))));
    }
}
