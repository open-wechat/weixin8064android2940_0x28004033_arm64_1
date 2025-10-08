package com.tencent.mm.plugin.finder.live.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d30 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f111529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f111530e;

    public d30(v30 v30Var, ViewGroup viewGroup) {
        this.f111529d = v30Var;
        this.f111530e = viewGroup;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        y62.ju juVar;
        androidx.lifecycle.j0 j0Var;
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorLikeWidget$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        ViewGroup viewGroup = this.f111530e;
        v30 v30Var = this.f111529d;
        if (actionMasked == 0) {
            v30Var.f113382x.setVisibility(4);
            com.tencent.mm.sdk.platformtools.x3.l(v30Var.f113373J);
            viewGroup.animate().setDuration(100L).scaleX(1.5f).scaleY(1.5f).start();
            v30Var.t1(false);
            v30Var.u1(true);
            v30Var.f113380v.setAlpha(0.3f);
            v30Var.f113384z.setAlpha(0.0f);
        } else if (actionMasked == 1 || actionMasked == 3) {
            viewGroup.postDelayed(new c30(v30Var, viewGroup), 100L);
            com.tencent.mm.sdk.platformtools.x3.i(v30Var.f113373J, 200L);
            com.tencent.mm.sdk.platformtools.m2.j(v30Var.f113376r, "[ken_stopPostLike]", null);
            ld2.u.n(v30Var, null, kotlinx.coroutines.z0.UNDISPATCHED, new r30(v30Var, null), 1, null);
            v30Var.f113380v.setAlpha(1.0f);
            ah0.v.V(new f30(v30Var, v30Var.F));
            com.tencent.mm.plugin.finder.live.plugin.i iVar = v30Var.f113375q;
            if (((zd2.v0) iVar.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) iVar.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.a();
                uVar.c(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
            }
            if (((Boolean) ((q32.a) ((oh5.n) x52.nl.O5).getValue()).p()).booleanValue() && (juVar = (y62.ju) v30Var.T0(y62.ju.class)) != null && (j0Var = juVar.f431042q) != null) {
                j0Var.postValue(Boolean.valueOf(!juVar.f431043r));
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorLikeWidget$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
