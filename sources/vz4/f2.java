package vz4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.chatting.q5;
import com.tencent.mm.ui.chatting.viewitems.ao;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.report.KV17560Reporter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class f2 extends q5 {

    /* renamed from: g */
    public final com.tencent.mm.ui.chatting.viewitems.a0 f387654g;

    /* renamed from: h */
    public int f387655h;

    /* renamed from: i */
    public final boolean f387656i;

    /* renamed from: m */
    public final boolean f387657m;

    /* renamed from: n */
    public final boolean f387658n;

    public f2(nx4.c cVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, boolean z16) {
        super(cVar);
        this.f387655h = 0;
        this.f387656i = false;
        this.f387658n = false;
        this.f387654g = a0Var;
        this.f387657m = z16;
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(cVar.g(), gtVar.f180291a.G, null)) {
            return;
        }
        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).aa(gtVar.f180291a);
        b(gtVar, view);
        rn0.q qVarV = rn0.q.v(2, i8Var.j());
        if (qVarV != null && !x8.K0(qVarV.f347415d) && this.f387654g != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str = qVarV.f347415d;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
            if (mVarI != null) {
                l5.d(cVar, qVarV, com.tencent.mm.ui.chatting.viewitems.a0.p(cVar, i8Var), mVarI, i8Var.P0(), cVar.v());
            }
        }
        com.tencent.mm.ui.chatting.viewitems.a0.O(cVar, i8Var, 0);
        if (com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            return;
        }
        boolean z16 = this.f387657m;
        long jP0 = i8Var.P0();
        String strV0 = i8Var.V0();
        nf0.a aVar = nf0.i.f310826f;
        if (aVar != null) {
            fg0.h hVar = (fg0.h) aVar;
            ((rd5.t0) rd5.t0.f344539d).q(new fg0.g(hVar, jP0, z16, strV0), "KaraEvent");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.ui.chatting.viewitems.gt r36, android.view.View r37) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.f2.b(com.tencent.mm.ui.chatting.viewitems.gt, android.view.View):void");
    }

    public final void c(long j16, long j17, String str, int i16, String str2, int[] iArr, int i17, int i18, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "[ImageGalleryUI] doGetMsgImg", null);
        nx4.c cVar = this.f190062d;
        Intent intent = new Intent(cVar.g(), (Class<?>) ImageGalleryUI.class);
        intent.putExtra("img_gallery_msg_id", j16);
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        intent.putExtra("show_search_chat_content_result", ((tg) ((hx4.l1) iVar.a(hx4.l1.class))).f188143f);
        intent.putExtra("img_gallery_msg_svr_id", j17);
        intent.putExtra("key_is_biz_chat", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).f187075r);
        intent.putExtra("key_biz_chat_id", ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar.a(hx4.g.class))).o0());
        intent.putExtra("img_gallery_talker", str);
        intent.putExtra("img_gallery_chatroom_name", str2);
        intent.putExtra("img_gallery_left", iArr[0]);
        intent.putExtra("img_gallery_top", iArr[1]);
        intent.putExtra("img_gallery_width", i17);
        intent.putExtra("img_gallery_height", i18);
        intent.putExtra("img_gallery_enter_from_chatting_ui", true);
        intent.putExtra("msg_type", this.f387655h);
        if (this.f387655h == 1) {
            intent.putExtra("show_enter_grid", false);
        }
        if (z16) {
            intent.putExtra("img_preview_only", true);
        }
        intent.putExtra("img_gallery_enter_from_appbrand_service_chatting_ui", com.tencent.mm.storage.d3.z3(str));
        String strV = cVar.v();
        Bundle bundle = new Bundle();
        if (cVar.B()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(j17));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", str);
        intent.putExtra("_stat_obj", bundle);
        intent.putExtra("img_gallery_session_id", l5.h(j17, str, strV));
        ao.a(intent, cVar.g());
        KV17560Reporter kV17560ReporterC = KV17560Reporter.c(cVar.g());
        kV17560ReporterC.f196445h = x8.q0(j17);
        kV17560ReporterC.f196446i = com.tencent.mm.ui.report.b0.Image;
        int i19 = bundle.getInt("stat_scene", 0);
        if (i19 == 1) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.SingleChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterSingleChat);
        } else if (i19 == 2) {
            kV17560ReporterC.f196442e = com.tencent.mm.ui.report.d0.GroupChat;
            kV17560ReporterC.b(com.tencent.mm.ui.report.c0.EnterGroupChat);
        }
        kV17560ReporterC.a(intent);
        nx4.c cVar2 = this.f190062d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemImgMvvm$ImageClickListener", "doGetMsgImg", "(JJLjava/lang/String;ILjava/lang/String;[IIIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar2.W((Intent) arrayList.get(0));
        ie0.a.f(cVar2, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemImgMvvm$ImageClickListener", "doGetMsgImg", "(JJLjava/lang/String;ILjava/lang/String;[IIIZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.f315264l.overridePendingTransition(0, 0);
    }

    public f2(nx4.c cVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, int i16, i8 i8Var, View view, boolean z16, boolean z17) {
        super(cVar);
        this.f387656i = false;
        this.f387658n = false;
        this.f387654g = a0Var;
        this.f387655h = i16;
        this.f387656i = z16;
        this.f387658n = z17;
        if (i16 == 1) {
            if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(view.getContext(), i8Var.G, null)) {
                return;
            }
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).aa(i8Var);
            boolean zB = cVar.B();
            int i17 = com.tencent.mm.ui.chatting.adapter.q.f186802a;
            b(new gt(i8Var, zB, com.tencent.mm.ui.chatting.adapter.p.f186801a, i8Var.V0(), false), view);
        }
    }
}
