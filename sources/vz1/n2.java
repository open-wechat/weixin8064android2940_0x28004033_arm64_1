package vz1;

import com.tencent.mm.repairer.config.fav.RepairerConfigFavXmlNewSerial;

/* loaded from: classes4.dex */
public final class n2 {

    /* renamed from: a, reason: collision with root package name */
    public static final n2 f387400a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f387401b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f387402c = true;

    static {
        n2 n2Var = new n2();
        f387400a = n2Var;
        n2Var.b();
        n2Var.a();
    }

    public final void a() {
        f387402c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_new_tag_open, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSwitchManager", "[pullFavNewTagSwitch] newTagSwitch = " + f387402c, null);
    }

    public final void b() {
        f387401b = qy1.d.g().c(new RepairerConfigFavXmlNewSerial()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSwitchManager", "[pullFavXmlSerialSwitch] xmlSerial = " + f387401b, null);
    }
}
