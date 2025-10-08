package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f120422d = new t0();

    public t0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder("clicfg_ultron_finder_search_only_contact_android: ");
        a20 a20Var = a20.f118939a;
        sb6.append(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ultron_finder_search_only_contact_android, 1) == 1);
        sb6.append("\nclicfg_ultron_finder_show_reddot_number_attab_android:");
        sb6.append(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ultron_finder_show_reddot_number_attab_android, 1) == 1);
        sb6.append("\nclicfg_ultron_record_video_max_duration_android:");
        sb6.append(a20Var.g1().f66757h);
        sb6.append("\nclicfg_ultron_record_video_min_duration_android:");
        sb6.append(a20Var.g1().f66758i);
        sb6.append("\nclicfg_ultron_album_video_max_duration_android:");
        sb6.append(a20Var.f1().f66757h);
        sb6.append("\nclicfg_ultron_album_video_min_duration_android:");
        sb6.append(a20Var.f1().f66758i);
        sb6.append("\nclicfg_ultron_album_video_max_select_duration_android:");
        sb6.append(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ultron_album_video_max_select_duration_android, 300));
        String string = sb6.toString();
        ((Number) a20Var.o().p()).intValue();
        ((Number) ((o32.g) ((oh5.n) a20.f119269w0).getValue()).p()).intValue();
        a20Var.u();
        a20Var.D0();
        a20Var.A0();
        a20Var.C0();
        a20Var.G0();
        a20Var.F0();
        a20Var.B0();
        a20Var.E0();
        com.tencent.mm.sdk.platformtools.b0.e(string);
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, string, 1).show();
        return oh5.f0.f319900a;
    }
}
