package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes4.dex */
public abstract class v0 {
    public static void a(u0 u0Var) throws UnsupportedEncodingException {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(u0Var.f51193a);
        sb6.append(',');
        String str = u0Var.f51194b;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(',');
        String str2 = u0Var.f51195c;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(',');
        sb6.append(u0Var.f51196d);
        sb6.append(',');
        sb6.append(u0Var.f51197e);
        sb6.append(',');
        String strEncode = u0Var.f51198f;
        if (strEncode != null && !strEncode.isEmpty()) {
            try {
                strEncode = URLEncoder.encode(strEncode, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        if (strEncode == null) {
            strEncode = "";
        }
        sb6.append(strEncode);
        sb6.append(',');
        sb6.append(u0Var.f51199g);
        sb6.append(',');
        sb6.append(u0Var.f51200h);
        sb6.append(',');
        String strEncode2 = u0Var.f51201i;
        if (strEncode2 != null && !strEncode2.isEmpty()) {
            try {
                strEncode2 = URLEncoder.encode(strEncode2, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException unused2) {
            }
        }
        if (strEncode2 == null) {
            strEncode2 = "";
        }
        sb6.append(strEncode2);
        sb6.append(',');
        sb6.append(u0Var.f51202j);
        sb6.append(',');
        String str3 = u0Var.f51203k;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(',');
        String str4 = u0Var.f51204l;
        if (str4 == null) {
            str4 = "";
        }
        sb6.append(str4);
        sb6.append(',');
        String str5 = u0Var.f51205m;
        if (str5 == null) {
            str5 = "";
        }
        sb6.append(str5);
        sb6.append(',');
        String strEncode3 = u0Var.f51206n;
        if (strEncode3 != null && !strEncode3.isEmpty()) {
            try {
                strEncode3 = URLEncoder.encode(strEncode3, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException unused3) {
            }
        }
        sb6.append(strEncode3 != null ? strEncode3 : "");
        sb6.append(',');
        sb6.append(u0Var.f51207o);
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExportMediaReporter", "[+] Report content: %s", string);
        ql3.f.INSTANCE.e(20966, string, true, true);
    }
}
