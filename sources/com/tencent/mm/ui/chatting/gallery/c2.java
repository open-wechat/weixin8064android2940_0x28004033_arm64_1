package com.tencent.mm.ui.chatting.gallery;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class c2 {

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f188832h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f188833a;

    /* renamed from: b, reason: collision with root package name */
    public int f188834b;

    /* renamed from: c, reason: collision with root package name */
    public int f188835c;

    /* renamed from: d, reason: collision with root package name */
    public long f188836d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f188837e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f188838f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f188839g = 0;

    public static void a(String str, int i16, int i17, int i18) {
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && i16 != 0 && i17 != 0) {
                HashMap map = f188832h;
                c2 c2Var = (c2) map.get(str);
                if (c2Var == null) {
                    c2Var = new c2();
                    c2Var.f188836d = System.currentTimeMillis();
                    map.put(str, c2Var);
                }
                c2Var.f188835c = i17;
                c2Var.f188834b = i16;
                c2Var.f188838f += "" + i18 + "|";
                if (i18 > 0) {
                    if (c2Var.f188837e == 0) {
                        c2Var.f188837e = i18;
                    }
                } else if (c2Var.f188837e != 0) {
                    c2Var.f188839g++;
                    c2Var.f188837e = 0;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "dkprog addBit: [%d,%d,%d] succ:%d change:%d str:%s file:%s", Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(c2Var.f188837e), Integer.valueOf(c2Var.f188839g), c2Var.f188838f, str);
            }
        } catch (Throwable th6) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "get useopt  addBit :%s", com.tencent.mm.sdk.platformtools.c4.c(th6));
        }
    }
}
