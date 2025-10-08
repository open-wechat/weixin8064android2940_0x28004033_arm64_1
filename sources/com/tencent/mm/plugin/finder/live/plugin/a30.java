package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a30 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d30 f105917d;

    /* renamed from: e */
    public final /* synthetic */ qd2.d0 f105918e;

    public a30(d30 d30Var, qd2.d0 d0Var) {
        this.f105917d = d30Var;
        this.f105918e = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v40 v40Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d30 d30Var = this.f105917d;
        int i16 = d30Var.f106314d.getResources().getConfiguration().orientation;
        qd2.d0 d0Var = this.f105918e;
        if (i16 == 2) {
            aj0.c cVar = d30Var.f106316f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if (k0Var != null && (v40Var = (v40) k0Var.getPlugin(v40.class)) != null) {
                String str = d30Var.f106328u;
                Bundle bundle = new Bundle();
                String str2 = d30Var.f106329v;
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) d0Var.f335573v.getCustom(5);
                bundle.putByteArray(str2, finderJumpInfo != null ? finderJumpInfo.toByteArray() : null);
                v40Var.n1(str, bundle);
            }
        } else {
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) d0Var.f335573v.getCustom(5);
            if (finderJumpInfo2 != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                Context context = d30Var.f106314d;
                kotlin.jvm.internal.o.g(context, "context");
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfo2);
                l0Var.f429624n = 0;
                y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
