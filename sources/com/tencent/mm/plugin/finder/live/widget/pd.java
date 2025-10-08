package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.f14;

/* loaded from: classes3.dex */
public final class pd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vd f112819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f112820e;

    public pd(vd vdVar, FinderJumpInfo finderJumpInfo) {
        this.f112819d = vdVar;
        this.f112820e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f112819d.f113412a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        f14Var.set(1, this.f112820e);
        f14Var.set(4, 1);
        dz0.pa.Mf((dz0.pa) mVarC, context, f14Var, null, null, 8, null);
        vd.f(2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
