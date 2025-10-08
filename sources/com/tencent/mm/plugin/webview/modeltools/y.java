package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes6.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static String f173310a;

    /* renamed from: b, reason: collision with root package name */
    public static String f173311b;

    /* renamed from: c, reason: collision with root package name */
    public static com.tencent.mm.protobuf.g f173312c;

    public static void a(String str, String str2) throws UnsupportedEncodingException {
        String strEncode;
        String strEncode2;
        int i16 = (x8.K0(f173310a) || x8.D0(str, f173310a)) ? 0 : 1;
        String strEncode3 = "";
        if (str2 == null) {
            str2 = "";
        }
        try {
            strEncode2 = URLEncoder.encode(str2, rv.f32703b);
            if (str == null) {
                str = "";
            }
            try {
                strEncode = URLEncoder.encode(str, rv.f32703b);
                try {
                    String str3 = f173310a;
                    if (str3 == null) {
                        str3 = "";
                    }
                    strEncode3 = URLEncoder.encode(str3, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    e = e16;
                    m2.n("MicroMsg.SmartPickWordHelper", e, "", new Object[0]);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13742, 2, strEncode2, strEncode3, strEncode, Integer.valueOf(i16), f173311b);
                }
            } catch (UnsupportedEncodingException e17) {
                e = e17;
                strEncode = "";
            }
        } catch (UnsupportedEncodingException e18) {
            e = e18;
            strEncode = "";
            strEncode2 = strEncode;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13742, 2, strEncode2, strEncode3, strEncode, Integer.valueOf(i16), f173311b);
    }
}
