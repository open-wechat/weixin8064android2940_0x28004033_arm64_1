package com.tencent.mm.plugin.webview.core;

import android.content.Context;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class r1 implements so4.a {

    /* renamed from: a */
    public static final p1 f171936a = new p1(null);

    /* renamed from: b */
    public static final oh5.g f171937b = oh5.h.a(o1.f171870d);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        p1 p1Var = f171936a;
        if (!p1Var.a()) {
            return false;
        }
        Iterator itA = strArr != null ? kotlin.jvm.internal.c.a(strArr) : null;
        if (!kotlin.jvm.internal.o.b(itA != null ? (String) ((kotlin.jvm.internal.b) itA).next() : null, "//webview")) {
            return false;
        }
        String lowerCase = ((String) ((kotlin.jvm.internal.b) itA).next()).toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2001485438:
                if (lowerCase.equals("debugmanifest") && strArr.length > 2) {
                    if (kotlin.jvm.internal.o.b(strArr[2], "null")) {
                        s1.a().remove("DebugManifest");
                    } else {
                        s1.a().putString("DebugManifest", strArr[2]);
                    }
                    break;
                }
                break;
            case -1938441725:
                if (lowerCase.equals("opensnapoauth") && strArr.length > 2) {
                    s1.a().putInt("openSnapOauth", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -1825077803:
                if (lowerCase.equals("debugpatch") && strArr.length > 2) {
                    s1.a().putInt("debugPatchEnable", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -1820984396:
                if (lowerCase.equals("debugtoast") && strArr.length > 2) {
                    s1.a().putInt("showDebugToast", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -1379409117:
                if (lowerCase.equals("disablewxjscodecache") && strArr.length > 2) {
                    s1.a().putInt("disablewxjscodecache", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -1354815177:
                if (lowerCase.equals("commit") && strArr.length > 2) {
                    String str2 = strArr[2];
                    if (!kotlin.jvm.internal.o.b(str2, "test")) {
                        if (kotlin.jvm.internal.o.b(str2, "reset")) {
                            s1.a().putBoolean("webview_page_commit_mock", false);
                            if (p1Var.a()) {
                                ah0.v.V(new q1("commit mock reset"));
                                com.tencent.mm.sdk.platformtools.m2.j("WebViewCommand", "commit mock reset", null);
                                break;
                            }
                        }
                    } else {
                        s1.a().putBoolean("webview_page_commit_mock", true);
                        if (p1Var.a()) {
                            ah0.v.V(new q1("commit mock enable"));
                            com.tencent.mm.sdk.platformtools.m2.j("WebViewCommand", "commit mock enable", null);
                            break;
                        }
                    }
                }
                break;
            case -1269849018:
                if (lowerCase.equals("clearwuid")) {
                    m1 m1Var = m1.f171855a;
                    ((r4) ((oh5.n) m1.f171858d).getValue()).R("AdWUID");
                    break;
                }
                break;
            case -1102227849:
                if (lowerCase.equals("debugcookie") && strArr.length > 2) {
                    s1.a().putInt("debugCookie", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -851227842:
                if (lowerCase.equals("debugtransfer") && strArr.length > 2) {
                    s1.a().putInt("debugTransfer", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case -630973766:
                if (lowerCase.equals("opensdkopenfacedetect")) {
                    s1.a().x("OpenSdkOpenFaceDetect", x8.O(strArr[2], 1));
                    s1.a();
                    break;
                }
                break;
            case -318798133:
                if (lowerCase.equals("preauth") && strArr.length > 2) {
                    String str3 = strArr[2];
                    sj1.b0 b0Var = new sj1.b0();
                    b0Var.f356750a = str3;
                    b0Var.f356752c = y61.f.CTRL_INDEX;
                    b0Var.f356759j = 10001;
                    CronetLogic.setUserCertVerify(true);
                    s1.a().putBoolean("webview_use_a8key_lite_header", true);
                    sj1.f0 f0Var = (sj1.f0) rg0.j1.s(sj1.f0.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b0Var);
                    ((rj1.c1) f0Var).h(arrayList);
                    break;
                }
                break;
            case 1541692090:
                if (lowerCase.equals("debugip") && strArr.length > 2) {
                    if (kotlin.jvm.internal.o.b(strArr[2], "null")) {
                        s1.a().remove("DebugLocalIP");
                    } else {
                        s1.a().putString("DebugLocalIP", strArr[2]);
                    }
                    break;
                }
                break;
            case 1836011748:
                if (lowerCase.equals("forcesharecard") && strArr.length > 2) {
                    s1.a().putInt("forcesharecard", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case 2045106293:
                if (lowerCase.equals("prefetchpkg") && strArr.length > 2) {
                    s1.a().putInt("prefetchUsePkg", x8.O(strArr[2], -1));
                    break;
                }
                break;
            case 2111305731:
                if (lowerCase.equals("debugpatchinfo") && strArr.length > 2) {
                    if (kotlin.jvm.internal.o.b(strArr[2], "null")) {
                        s1.a().putString("debugPatchInfo", "");
                    } else {
                        s1.a().putString("debugPatchInfo", strArr[2]);
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
