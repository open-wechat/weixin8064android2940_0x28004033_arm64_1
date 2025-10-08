package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class h8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116859d;

    public h8(lb lbVar) {
        this.f116859d = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lb lbVar = this.f116859d;
        String stringExtra = lbVar.getIntent().getStringExtra("key_extra_info");
        if (stringExtra == null) {
            stringExtra = "";
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.xd(lbVar.W3().M0, 40, 1, false);
        kq1.a aVar2 = (kq1.a) aVar.ae(lbVar.W3().M0, 40, 24617);
        aVar2.pe(lbVar.W3().M0, "finder_profile_letter");
        FrameLayout frameLayout = lbVar.W3().M0;
        oh5.l[] lVarArr = new oh5.l[10];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(lbVar.getActivity());
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVarF != null ? jzVarF.f126836q : null);
        jz jzVarF2 = fzVar.f(lbVar.getActivity());
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(lbVar.getActivity());
        lVarArr[2] = new oh5.l("behaviour_session_id", jzVarF3 != null ? jzVarF3.f126833p : null);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(lbVar.getContextObj().getInteger(7)));
        lVarArr[4] = new oh5.l("author_finder_username", lbVar.getUsername());
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[5] = new oh5.l("profile_state_type", Integer.valueOf(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf() ? 1 : 2));
        lVarArr[6] = new oh5.l("profile_screen_type", Integer.valueOf(lbVar.getFragmentMode() ? 2 : 1));
        lVarArr[7] = new oh5.l("extrainfo", stringExtra);
        lVarArr[8] = new oh5.l("feed_id", ah0.v.t(lbVar.G1));
        lVarArr[9] = new oh5.l("session_buffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(lbVar.G1, lbVar.getContextObj().getInteger(7)));
        aVar2.Xd(frameLayout, ph5.c1.j(lVarArr));
    }
}
