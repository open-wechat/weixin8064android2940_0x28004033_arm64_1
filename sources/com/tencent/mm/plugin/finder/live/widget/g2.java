package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.jp1;
import wq4.mx3;
import wq4.or0;
import wq4.zg0;

/* loaded from: classes3.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderObject f111852d;

    /* renamed from: e */
    public final /* synthetic */ z2 f111853e;

    public g2(FinderObject finderObject, z2 z2Var) {
        this.f111852d = finderObject;
        this.f111853e = z2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        or0 or0Var;
        or0 or0Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$bindNewLiveV1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderObject finderObject = this.f111852d;
        jp1 liveInfo = finderObject.getLiveInfo();
        if (ah0.v.y(liveInfo != null ? liveInfo.getInteger(37) : 0, 64)) {
            jp1 liveInfo2 = finderObject.getLiveInfo();
            if (liveInfo2 == null || (or0Var2 = (or0) liveInfo2.getCustom(40)) == null || (string = or0Var2.getString(1)) == null) {
                string = "";
            }
            jp1 liveInfo3 = finderObject.getLiveInfo();
            if (liveInfo3 == null || (or0Var = (or0) liveInfo3.getCustom(40)) == null || (string2 = or0Var.getString(0)) == null) {
                string2 = "";
            }
            intent.putExtra("key_enter_live_param_bind_type", 4);
            intent.putExtra("key_enter_live_param_by_biz_username", string);
            intent.putExtra("key_enter_live_param_by_biz_nickname", string2);
        }
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        ((mz.m) rVar).da(fx1.b.c());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(finderObject);
        zg0 zg0Var = new zg0();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        zg0Var.set(0, fx1.b.c());
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, 0);
        mx3Var.set(5, finderObject);
        zg0Var.set(6, mx3Var);
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        Context context = this.f111853e.f113749a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((v52.f1) e0Var).ma(context, intent, arrayList2, 0, zg0Var, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$bindNewLiveV1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
