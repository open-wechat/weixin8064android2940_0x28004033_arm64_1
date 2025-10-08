package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes2.dex */
public final class c8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116656d;

    public c8(lb lbVar) {
        this.f116656d = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lb lbVar = this.f116656d;
        String stringExtra = lbVar.getIntent().getStringExtra("key_extra_info");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        FrameLayout frameLayout = lbVar.W3().E;
        oh5.l[] lVarArr = new oh5.l[10];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(lbVar.getActivity());
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        jz jzVarF2 = fzVar.f(lbVar.getActivity());
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(lbVar.getActivity());
        oh5.l lVar = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        int i16 = 2;
        lVarArr[2] = lVar;
        jm2.d0 d0Var = jm2.d0.f281076e;
        lVarArr[3] = new oh5.l("follow_button_type", Integer.valueOf(jm2.d0.c(d0Var, lbVar.getUsername(), true, false, 4, null) ? 0 : d0Var.d(lbVar.getUsername()) ? 2 : 1));
        jz jzVarF4 = fzVar.f(lbVar.getActivity());
        lVarArr[4] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        lVarArr[5] = new oh5.l("finder_username", lbVar.getUsername());
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[6] = new oh5.l("profile_state_type", Integer.valueOf(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf() ? 1 : 2));
        lVarArr[7] = new oh5.l("profile_screen_type", Integer.valueOf(lbVar.getFragmentMode() ? 2 : 1));
        lVarArr[8] = new oh5.l("extrainfo", stringExtra);
        AppCompatActivity activity = lbVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity.getIntent().getIntExtra("key_click_avatar_type", 0) == 1 || activity.getIntent().getIntExtra("key_enter_profile_type", 0) == 11) {
            i16 = 1;
        } else if (!activity.getIntent().getBooleanExtra("key_is_from_slide", false)) {
            i16 = 3;
        }
        lVarArr[9] = new oh5.l("enter_profile_method", Integer.valueOf(i16));
        Map mapJ = ph5.c1.j(lVarArr);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(frameLayout, "finder_profile_follow");
        aVar.Xd(frameLayout, mapJ);
        aVar.ae(frameLayout, 40, 24617);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(lbVar.W3().E, 40, 1, false);
    }
}
