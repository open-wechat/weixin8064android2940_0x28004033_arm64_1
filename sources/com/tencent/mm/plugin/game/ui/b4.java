package com.tencent.mm.plugin.game.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b4 implements AdapterView.OnItemClickListener, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public int f132611d = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Context r11, com.tencent.mm.plugin.game.model.b r12) {
        /*
            r10 = this;
            int r0 = r12.f131772a2
            r1 = 1
            r2 = 0
            if (r0 != r1) goto Lf
            java.lang.String r0 = r12.f131775d2
            int r0 = aw2.f.v(r11, r0, r2, r2)
        Lc:
            r5 = r0
            goto L8b
        Lf:
            r1 = 0
            if (r0 != 0) goto L8a
            boolean r0 = r12.P0()
            if (r0 == 0) goto L3e
            vv2.e3 r0 = r12.f131793v2
            java.lang.String r0 = r0.f386368i
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L3e
            java.lang.Class<ds.i0> r0 = ds.i0.class
            bv4.m r0 = bv4.n0.c(r0)
            ds.i0 r0 = (ds.i0) r0
            cs.c r0 = (cs.c) r0
            r0.getClass()
            boolean r0 = com.tencent.mm.pluginsdk.model.app.w.p(r11, r12)
            if (r0 != 0) goto L3e
            vv2.e3 r0 = r12.f131793v2
            java.lang.String r0 = r0.f386368i
            int r0 = aw2.f.v(r11, r0, r2, r2)
            goto Lc
        L3e:
            java.lang.String r0 = r12.Q
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L64
            int r0 = r12.T
            r3 = 4
            if (r0 != r3) goto L64
            java.lang.String r0 = "MicroMsg.GameItemClickListener"
            java.lang.String r1 = "Download via Google Play"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.Class<n70.y> r0 = n70.y.class
            bv4.m r0 = bv4.n0.c(r0)
            n70.y r0 = (n70.y) r0
            java.lang.String r1 = r12.Q
            m70.c r0 = (m70.c) r0
            r0.aa(r11, r1)
            r0 = 25
            goto Lc
        L64:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r2 = "game_app_id"
            java.lang.String r3 = r12.field_appId
            r0.putCharSequence(r2, r3)
            int r2 = r12.f131780i2
            r3 = 1601(0x641, float:2.243E-42)
            java.lang.String r4 = "game_report_from_scene"
            if (r2 != r3) goto L7e
            int r2 = r10.f132611d
            r0.putInt(r4, r2)
            goto L81
        L7e:
            r0.putInt(r4, r2)
        L81:
            java.lang.String r2 = r12.field_appId
            java.lang.String r3 = r12.f131775d2
            int r0 = aw2.f.o(r11, r2, r3, r0, r1)
            goto Lc
        L8a:
            r5 = r1
        L8b:
            int r7 = r10.f132611d
            int r2 = r12.f131779h2
            int r3 = r12.f131780i2
            int r4 = r12.f131781j2
            java.lang.String r6 = r12.field_appId
            java.lang.String r8 = r12.f131777f2
            java.lang.String r9 = r12.f131788q2
            r1 = r11
            com.tencent.mm.game.report.l.g(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.b4.a(android.content.Context, com.tencent.mm.plugin.game.model.b):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        a(view.getContext(), (com.tencent.mm.plugin.game.model.b) view.getTag());
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Object item = adapterView.getAdapter().getItem(i16);
        if (item == null || !(item instanceof com.tencent.mm.plugin.game.model.b)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) item;
        if (x8.K0(bVar.field_appId)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            a(view.getContext(), bVar);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
