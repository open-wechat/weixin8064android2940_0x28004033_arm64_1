package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class vc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f188244d;

    /* renamed from: e */
    public final /* synthetic */ int f188245e;

    /* renamed from: f */
    public final /* synthetic */ cd f188246f;

    public vc(cd cdVar, int i16, int i17) {
        this.f188246f = cdVar;
        this.f188244d = i16;
        this.f188245e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cd cdVar = this.f188246f;
        cdVar.f187177h = 2;
        com.tencent.mm.booter.f3 f3Var = com.tencent.mm.booter.g3.f60464q.f60469e;
        if (f3Var != null) {
            f3Var.f60457i = 2;
        }
        hx4.l0 l0Var = (hx4.l0) cdVar.f186947d.f315255c.a(hx4.l0.class);
        cdVar.f186947d.v();
        l0Var.getClass();
        cd.i0(cdVar, this.f188244d);
        if (com.tencent.mm.storage.d3.A3(cdVar.f186947d.v())) {
            i2 i2Var = (i2) ((hx4.o) cdVar.f186947d.f315255c.a(hx4.o.class));
            if (i2Var.j0()) {
                i2Var.i0(10, 0L, 0, null, 0, 0, 0L, 0, null, null, null);
            }
        }
        try {
            if (((j0) ((hx4.h) cdVar.f186947d.f315255c.a(hx4.h.class))).j0()) {
                com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                com.tencent.wechat.mm.brand_service.v vVar = new com.tencent.wechat.mm.brand_service.v();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                vVar.f204036f = System.currentTimeMillis();
                vVar.f204037g = com.tencent.wechat.mm.brand_service.u.Click;
                vVar.f204034d = aVar.b();
                vVar.f204038h = "102_1";
                vVar.f204039i = "elevator";
                lf0.g gVar = new lf0.g();
                gVar.o("new_noti_count", this.f188245e);
                vVar.f204044q = gVar.toString();
                wVar.f204076d = vVar;
                aVar.e(wVar);
            }
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HistoryMsgTongueComponent", "json error: %s", e16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
