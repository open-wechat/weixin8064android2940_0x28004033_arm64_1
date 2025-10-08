package com.tencent.mm.sdk.platformtools;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public abstract class ba {
    public static String a(String str) {
        if (!x8.K0(str)) {
            try {
                return URLEncoder.encode(str, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException e16) {
                m2.e("MicroMsg.WebViewUtilities", "URLEncode fail, throw : %s", e16.getMessage());
            }
        }
        return str;
    }
}
