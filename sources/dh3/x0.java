package dh3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.n65;

/* loaded from: classes13.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211589d;

    public x0(RadarViewController radarViewController) {
        this.f211589d = radarViewController;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/radar/ui/RadarViewController$mOnQuitActionButtonListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RadarViewController radarViewController = this.f211589d;
        if (radarViewController.getRadarStatus() == ch3.r.f23866d || radarViewController.getRadarStatus() == ch3.r.f23867e) {
            Context context = radarViewController.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        } else {
            p0 p0Var = radarViewController.f145829q;
            if (p0Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            LinkedList linkedList = new LinkedList();
            for (n65 n65Var : p0Var.f211558e) {
                if (n65Var != null) {
                    linkedList.add(n65Var);
                }
            }
            if (radarViewController.f(linkedList)) {
                radarViewController.getWaveView().a();
                radarViewController.getWaveView().setVisibility(0);
                ch3.w wVar = radarViewController.f145827o;
                if (wVar == null) {
                    kotlin.jvm.internal.o.o("radarManager");
                    throw null;
                }
                wVar.f();
                radarViewController.s(ch3.r.f23867e);
            } else {
                radarViewController.s(ch3.r.f23866d);
            }
            p0 p0Var2 = radarViewController.f145829q;
            if (p0Var2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            p0Var2.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/radar/ui/RadarViewController$mOnQuitActionButtonListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
