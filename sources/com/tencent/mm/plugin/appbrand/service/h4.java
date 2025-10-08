package com.tencent.mm.plugin.appbrand.service;

import android.content.Context;
import android.os.Parcelable;
import android.util.Pair;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import java.util.List;

/* loaded from: classes8.dex */
public interface h4 extends bv4.m {
    com.tencent.mm.plugin.appbrand.jsapi.j0 Ab(int i16);

    Pair Bh(int i16);

    void I8();

    List J9();

    void M6(Context context, String str, String str2, String str3, boolean z16, String str4);

    Pair Qc(Context context, WXLaunchWxaRedirectingPage.Req req, String str, String str2, String str3);

    String Ua(String str, int i16, int i17, int i18);

    String Y1(String str);

    void b7(String str, Parcelable parcelable);

    List ib();

    void ng(r5 r5Var);

    void p7(r5 r5Var);

    String p8();

    void s7();

    void w9(List list);

    void ze(r5 r5Var);
}
