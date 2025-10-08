package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.xa;
import java.util.Arrays;
import java.util.List;
import tq4.lf;

/* loaded from: classes3.dex */
public abstract class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Boolean f149414a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f149415b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f149416c;

    static {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_img_translate_threshold_for_test, 10);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_img_translate_threshold_use_config, 0);
        if (iSa2 == 1) {
            f149415b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_img_translate_threshold_for_config, 10);
        } else {
            f149415b = iSa;
        }
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_image_word_detect_pending_detect_enable, 0) == 1);
        f149414a = boolValueOf;
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_img_translate_entry_always_show_disable, 0);
        if (iSa3 == 1) {
            f149416c = false;
        }
        m2.j("MicroMsg.ScannerHelper", "alvinluo initScannerHelper testTranslateConfig: %s, useConfig: %s, translateConfigRatio %d, pendingWordDetect: %b, disableAlwaysShowTranslateMenu: %s, alwaysShowTranlsateMenu: %s", Integer.valueOf(iSa), Integer.valueOf(iSa2), Integer.valueOf(f149415b), boolValueOf, Integer.valueOf(iSa3), Boolean.valueOf(f149416c));
    }

    public static String a(int i16) {
        switch (i16) {
            case 1:
                return "en";
            case 2:
                return "zh_CN";
            case 3:
                return "ja";
            case 4:
                return "ko";
            case 5:
                return "ru";
            case 6:
                return "th";
            case 7:
                return "vi";
            default:
                return "bg";
        }
    }

    public static int b(List list) {
        if (list == null || list.size() <= 1) {
            return 0;
        }
        int iFloatValue = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (!a(i16).equalsIgnoreCase("bg") && !a(i16).equalsIgnoreCase(k2.d())) {
                iFloatValue += (int) (((Float) list.get(i16)).floatValue() * 100.0f);
            }
        }
        return iFloatValue;
    }

    public static boolean c() {
        String[] strArrSplit;
        if (!f()) {
            m2.j("MicroMsg.ScannerHelper", "Word Detect Closed", null);
            return false;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableFavPicTranslation", 0);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("PicTranslationSupportUserLanguage");
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(iB == 1);
        objArr[1] = strD;
        objArr[2] = k2.d();
        m2.j("MicroMsg.ScannerHelper", "enable %s, support lang %s, current lang %s", objArr);
        return (iB == 1 && !x8.K0(strD) && (strArrSplit = strD.split(";")) != null && Arrays.asList(strArrSplit).contains(k2.d())) || lf.f366631l;
    }

    public static boolean d() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ke3.d dVar = (ke3.d) rg0.j1.s(ke3.d.class);
        if (!f149414a.booleanValue() || dVar == null || !((xa) dVar).a()) {
            return false;
        }
        m2.j("MicroMsg.ScannerHelper", "isPendingWordDetect disabled by memory degrade.", null);
        return true;
    }

    public static boolean e() {
        String[] strArrSplit;
        if (!rg0.j1.a()) {
            return false;
        }
        if (!f()) {
            m2.j("MicroMsg.ScannerHelper", "Word Detect Closed", null);
            return false;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableWebviewPicTranslation", 0);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("PicTranslationSupportUserLanguage");
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(iB == 1);
        objArr[1] = strD;
        objArr[2] = k2.d();
        m2.j("MicroMsg.ScannerHelper", "enable %s, support lang %s, current lang %s", objArr);
        return (iB == 1 && !x8.K0(strD) && (strArrSplit = strD.split(";")) != null && Arrays.asList(strArrSplit).contains(k2.d())) || lf.f366631l;
    }

    public static boolean f() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_lib_word_detect_open, 1) == 1;
    }

    public static boolean g(List list) {
        boolean z16 = false;
        if (list != null && list.size() > 0 && ((Float) list.get(0)).floatValue() > 0.0f) {
            z16 = true;
        }
        m2.j("MicroMsg.ScannerHelper", "needShowOCRMenu hasText: " + z16, null);
        return z16;
    }

    public static boolean h(int i16) {
        return i16 >= f149415b;
    }
}
