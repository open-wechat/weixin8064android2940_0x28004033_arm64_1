package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ha0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f106855d;

    public ha0(za0 za0Var) {
        this.f106855d = za0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ul2.t tVar;
        ul2.u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$forceUpdateExpandToBizMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        za0 za0Var = this.f106855d;
        za0.s1(za0Var);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).sb(za0Var.C1());
        if (((zd2.v0) za0Var.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) za0Var.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(TXLiveConstants.PLAY_EVT_GET_MESSAGE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$forceUpdateExpandToBizMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
