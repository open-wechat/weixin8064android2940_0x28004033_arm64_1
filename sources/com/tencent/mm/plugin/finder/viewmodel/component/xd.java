package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import gf5.vc0;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class xd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ie f128304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f128305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gf5.qz f128306f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f128307g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(ie ieVar, boolean z16, gf5.qz qzVar, String str, gf5.sz szVar) {
        super(0);
        this.f128304d = ieVar;
        this.f128305e = z16;
        this.f128306f = qzVar;
        this.f128307g = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.String] */
    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        c75.s0 s0Var;
        ie ieVar = this.f128304d;
        qp2.f fVar = ieVar.f126660n;
        if (fVar != null) {
            fVar.b();
        }
        if (this.f128305e) {
            gf5.qz qzVar = this.f128306f;
            if (qzVar != null && qzVar.f243826h == 4) {
                String str = this.f128307g;
                WeakReference weakReference = ieVar.f126659m;
                c75.s0 s0Var2 = weakReference != null ? (c75.s0) weakReference.get() : null;
                y42.l0 l0Var = ieVar.f126658i;
                BaseFinderFeed baseFinderFeed = l0Var != null ? l0Var.f429616f : null;
                if (s0Var2 != null && baseFinderFeed != null && l0Var != null) {
                    ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).getClass();
                    y84.a aVar = y84.a.f432916a;
                    if (aVar.a("finder_thumb_up_like_education_has_show", false)) {
                        ieVar.S3(baseFinderFeed, l0Var, str, ieVar.f126657h, ieVar.getContext().getString(R.string.mqx), ieVar.getContext().getString(R.string.mqw), new fe(ieVar, baseFinderFeed));
                    } else {
                        ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).getClass();
                        aVar.g("finder_thumb_up_like_education_has_show", true);
                        vj.h9 h9VarKa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka();
                        AppCompatActivity activity = ieVar.getActivity();
                        oh5.l lVar = new oh5.l("half_screen_title", ieVar.getContext().getString(R.string.mqz));
                        oh5.l lVar2 = new oh5.l("half_screen_desc", ieVar.getContext().getString(R.string.mqy));
                        oh5.l lVar3 = new oh5.l("half_screen_image_light", "assets/weicons/ting_like_edu_thumb_up_light.svg");
                        oh5.l lVar4 = new oh5.l("half_screen_image_dark", "assets/weicons/ting_like_edu_thumb_up_dark.svg");
                        oh5.l lVar5 = new oh5.l("half_screen_image_height", Float.valueOf(288.0f));
                        oh5.l lVar6 = new oh5.l("half_screen_identifier", "thumb_like_education");
                        vc0 vc0Var = vc0.TingScene_UnDefined;
                        ((f74.u7) h9VarKa).E(activity, "common_half_screen_edu", ph5.c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, new oh5.l("half_screen_report_scene", 1620)), new FlutterPageStyle(0, -1, null, false, false, false, null, 0, false, false, false, null, 3581, null));
                    }
                }
            } else {
                WeakReference weakReference2 = ieVar.f126659m;
                c75.s0 s0Var3 = weakReference2 != null ? (c75.s0) weakReference2.get() : null;
                y42.l0 l0Var2 = ieVar.f126658i;
                BaseFinderFeed baseFinderFeed2 = l0Var2 != null ? l0Var2.f429616f : null;
                if (s0Var3 != null && baseFinderFeed2 != null && l0Var2 != null) {
                    ieVar.S3(baseFinderFeed2, l0Var2, qzVar != null ? qzVar.getListenId() : null, ieVar.f126657h, ieVar.getString(R.string.f47828mr0), ieVar.getString(R.string.ms_), new de(ieVar, baseFinderFeed2, this.f128307g));
                }
            }
        }
        WeakReference weakReference3 = ieVar.f126659m;
        if (weakReference3 != null && (s0Var = (c75.s0) weakReference3.get()) != null) {
            ieVar.U3(s0Var);
        }
        return oh5.f0.f319900a;
    }
}
