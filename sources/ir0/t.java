package ir0;

import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import js0.b6;
import js0.l6;
import js0.m7;
import ph5.n0;
import xq0.c8;
import zj0.l0;

/* loaded from: classes6.dex */
public final class t extends c2 {

    /* renamed from: d */
    public final i f272150d;

    /* renamed from: e */
    public final j f272151e;

    /* renamed from: f */
    public final ij0.i f272152f;

    /* renamed from: g */
    public final List f272153g;

    /* renamed from: h */
    public u f272154h;

    /* renamed from: i */
    public hi3.q f272155i;

    /* renamed from: m */
    public di5.a f272156m;

    public t(i dataProvider, j jVar) {
        String strG;
        kotlin.jvm.internal.o.g(dataProvider, "dataProvider");
        this.f272150d = dataProvider;
        this.f272151e = jVar;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f272152f = fVar.a();
        this.f272153g = new ArrayList();
        u uVar = null;
        if (jVar != null && (strG = ((c8) jVar).f426271a.f65472v.G()) != null) {
            uVar = new u(strG, null);
        }
        this.f272154h = uVar;
    }

    public final void A(hi3.o oVar, q qVar) {
        u uVar = this.f272154h;
        if (!kotlin.jvm.internal.o.b(oVar.f261957b, uVar != null ? uVar.f272157a : null)) {
            View view = qVar.f272144g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qVar.f272143f.setVisibility(8);
            View view2 = qVar.f272145h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = qVar.f272142e;
            textView.setTextColor(textView.getResources().getColor(R.color.BW_0_Alpha_0_9, null));
            return;
        }
        if (uVar.f272158b != null) {
            View view3 = qVar.f272144g;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ProgressBar progressBar = qVar.f272143f;
            progressBar.setVisibility(0);
            progressBar.setProgress(uVar.f272158b.intValue());
        } else {
            View view4 = qVar.f272144g;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qVar.f272143f.setVisibility(8);
        }
        View view5 = qVar.f272145h;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter", "updateSelectedStateUI", "(Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasTemplateItem;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$Adapter$TemplateViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView2 = qVar.f272142e;
        textView2.setTextColor(textView2.getResources().getColor(R.color.su, null));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f272153g).size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == ((ArrayList) this.f272153g).size() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dk4, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new q(viewInflate);
        }
        if (i16 != 1) {
            throw new IllegalStateException("Unknown view type");
        }
        View viewInflate2 = ad.b(parent.getContext()).inflate(R.layout.dk5, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new p(viewInflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x007f  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(ir0.r r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r10, r0)
            hi3.q r0 = r9.f272155i
            if (r0 != 0) goto La
            return
        La:
            long r4 = r0.f261971a
            boolean r1 = r10 instanceof ir0.q
            if (r1 == 0) goto L43
            java.util.List r0 = r9.f272153g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r11)
            hi3.o r0 = (hi3.o) r0
            r7 = r10
            ir0.q r7 = (ir0.q) r7
            android.widget.TextView r1 = r7.f272142e
            java.lang.String r2 = r0.f261958c
            r1.setText(r2)
            fj0.e r1 = fj0.e.f229621a
            fj0.a r1 = fj0.e.f229622b
            java.lang.String r2 = r0.f261961f
            com.tencent.mm.ui.widget.MMRoundCornerImageView r3 = r7.f272141d
            ij0.i r6 = r9.f272152f
            r1.c(r2, r3, r6)
            android.view.View r10 = r10.itemView
            ir0.s r8 = new ir0.s
            r1 = r8
            r2 = r11
            r3 = r9
            r6 = r0
            r1.<init>(r2, r3, r4, r6)
            r10.setOnClickListener(r8)
            r9.A(r0, r7)
            goto Lb0
        L43:
            ir0.i r10 = r9.f272150d
            r10.getClass()
            vj2.u r11 = vj2.u.f383463a
            int r10 = r10.f272115a
            long r1 = r0.f261971a
            hi3.m r11 = r0.f261973c
            java.lang.String r0 = "followContext"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.Object r0 = vj2.u.f383468f
            monitor-enter(r0)
            vj2.d r3 = new vj2.d     // Catch: java.lang.Throwable -> Lb1
            r3.<init>(r1, r11)     // Catch: java.lang.Throwable -> Lb1
            java.util.Map r11 = vj2.u.f383470h     // Catch: java.lang.Throwable -> Lb1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> Lb1
            java.util.HashMap r11 = (java.util.HashMap) r11     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r10 = r11.get(r10)     // Catch: java.lang.Throwable -> Lb1
            java.util.Map r10 = (java.util.Map) r10     // Catch: java.lang.Throwable -> Lb1
            if (r10 == 0) goto L7f
            java.lang.Object r10 = r10.get(r3)     // Catch: java.lang.Throwable -> Lb1
            vj2.a r10 = (vj2.a) r10     // Catch: java.lang.Throwable -> Lb1
            if (r10 == 0) goto L7f
            vj2.b r10 = r10.f383383b     // Catch: java.lang.Throwable -> Lb1
            if (r10 == 0) goto L7f
            boolean r10 = r10.f383388e     // Catch: java.lang.Throwable -> Lb1
            r11 = 1
            if (r10 != r11) goto L7f
            goto L80
        L7f:
            r11 = 0
        L80:
            monitor-exit(r0)
            java.lang.String r10 = "MicroMsg.TemplateTabPageView"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "loadMoreTemplate: tabId: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ", reachEnd: "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r1)
            java.util.List r10 = r9.f272153g
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            int r10 = r10.size()
            if (r10 <= 0) goto Lb0
            if (r11 != 0) goto Lb0
            di5.a r10 = r9.f272156m
            if (r10 == 0) goto Lb0
            r10.invoke()
        Lb0:
            return
        Lb1:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ir0.t.onBindViewHolder(ir0.r, int):void");
    }

    public final void w(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        u uVar = this.f272154h;
        if (kotlin.jvm.internal.o.b(uVar != null ? uVar.f272157a : null, templateId)) {
            this.f272154h = new u(templateId, null);
            Iterator it = ((ArrayList) this.f272153g).iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, templateId)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0) {
                notifyItemChanged(i16, 0);
            }
        }
    }

    public final void x(int i16) {
        hi3.q qVar = this.f272155i;
        long j16 = qVar != null ? qVar.f261971a : 0L;
        hi3.o oVar = (hi3.o) n0.Y(this.f272153g, i16);
        if (oVar == null) {
            m2.e("MicroMsg.TemplateTabPageView", "onTemplateInvisible: template is invalid at: " + i16, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onTemplateInvisibleAt: ");
        sb6.append(i16);
        sb6.append(", tabID: ");
        sb6.append(j16);
        sb6.append(", templateID: ");
        String templateID = oVar.f261957b;
        sb6.append(templateID);
        m2.j("MicroMsg.TemplateTabPageView", sb6.toString(), null);
        m7 m7Var = (m7) ((l0) bv4.n0.c(l0.class));
        m7Var.getClass();
        kotlin.jvm.internal.o.g(templateID, "templateID");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new b6(m7Var, templateID, null), 3, null);
    }

    public final void y(int i16) {
        hi3.q qVar = this.f272155i;
        long j16 = qVar != null ? qVar.f261971a : 0L;
        hi3.o oVar = (hi3.o) n0.Y(this.f272153g, i16);
        if (oVar == null) {
            m2.e("MicroMsg.TemplateTabPageView", "onTemplateVisible: template is invalid at: " + i16, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onTemplateVisibleAt: ");
        sb6.append(i16);
        sb6.append(", tabID: ");
        sb6.append(j16);
        sb6.append(", templateID: ");
        String templateID = oVar.f261957b;
        sb6.append(templateID);
        m2.j("MicroMsg.TemplateTabPageView", sb6.toString(), null);
        m7 m7Var = (m7) ((l0) bv4.n0.c(l0.class));
        m7Var.getClass();
        kotlin.jvm.internal.o.g(templateID, "templateID");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new l6(m7Var, templateID, null), 3, null);
        Map mapDa = m7Var.da();
        mapDa.put("template_id", templateID);
        mapDa.put("template_tab_id", Long.valueOf(j16));
        mapDa.put("template_position", Integer.valueOf(i16 + 1));
        try {
            com.tencent.mm.protobuf.g gVar = oVar.f261963h;
            if (gVar != null) {
                String strEncodeToString = Base64.encodeToString(gVar.f181696a, 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                mapDa.put("template_session_buffer", strEncodeToString);
            } else {
                mapDa.put("template_session_buffer", "");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TemplateTabPageView", "encodeToString templateSessionBuffer exception: " + e16, null);
            mapDa.put("template_session_buffer", "");
        }
        if (kotlin.jvm.internal.o.b(templateID, "kEmptyTemplateId")) {
            mapDa.put("template_type", 4);
        } else {
            mapDa.put("template_type", 3);
        }
        mapDa.put("template_is_favorite", Boolean.valueOf(oVar.f261964i));
        mapDa.put("template_is_aigc", Boolean.valueOf(oVar.f261968m));
        mapDa.put("view_id", "sc_template_expose");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("sc_template_expose", null, mapDa, 6, false);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        r holder = (r) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (!(holder instanceof q)) {
            onBindViewHolder(holder, i16);
        } else if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
        } else {
            A((hi3.o) ((ArrayList) this.f272153g).get(i16), (q) holder);
        }
    }
}
