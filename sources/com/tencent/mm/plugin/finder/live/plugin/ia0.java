package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ia0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f106983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f106984e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106985f;

    public ia0(za0 za0Var, FinderJumpInfo finderJumpInfo, kotlin.jvm.internal.h0 h0Var) {
        this.f106983d = za0Var;
        this.f106984e = finderJumpInfo;
        this.f106985f = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$forceUpdateExpandToEligibilityMode$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = this.f106983d.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((dz0.d2) paVar).Nc(context, this.f106984e, new com.tencent.mm.plugin.lite.s());
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qd(2, (String) this.f106985f.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$forceUpdateExpandToEligibilityMode$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
