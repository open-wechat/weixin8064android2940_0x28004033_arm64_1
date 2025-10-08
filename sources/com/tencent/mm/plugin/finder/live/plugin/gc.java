package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.b15;
import wq4.f14;

/* loaded from: classes3.dex */
public final class gc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b15 f106730d;

    /* renamed from: e */
    public final /* synthetic */ jc f106731e;

    /* renamed from: f */
    public final /* synthetic */ qd2.i0 f106732f;

    /* renamed from: g */
    public final /* synthetic */ TextView f106733g;

    public gc(b15 b15Var, jc jcVar, qd2.i0 i0Var, TextView textView) {
        this.f106730d = b15Var;
        this.f106731e = jcVar;
        this.f106732f = i0Var;
        this.f106733g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        wq4.la0 la0Var;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveBulkBuyBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = false;
        b15 b15Var = this.f106730d;
        if (b15Var != null && (string = b15Var.getString(7)) != null) {
            if (string.length() > 0) {
                z16 = true;
            }
        }
        FinderJumpInfo finderJumpInfo = null;
        jc jcVar = this.f106731e;
        if (z16) {
            ld2.u.n(jcVar.f107069e, null, null, new fc(jcVar, b15Var, null), 3, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBulkBuyBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (b15Var != null && (la0Var = (wq4.la0) b15Var.getCustom(2)) != null) {
            finderJumpInfo = (FinderJumpInfo) la0Var.getCustom(8);
        }
        if (finderJumpInfo != null) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = jcVar.f107068d;
            f14 f14Var = new f14();
            f14Var.set(1, finderJumpInfo);
            dz0.pa.Mf((dz0.pa) mVarC, context, f14Var, null, null, 8, null);
        }
        jc.a(jcVar, this.f106732f.f335592v, this.f106733g.getText().toString());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBulkBuyBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
