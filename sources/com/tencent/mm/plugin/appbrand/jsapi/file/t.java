package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f76343a;

    static {
        HashMap map = new HashMap();
        f76343a = map;
        map.put("ascii", new m());
        map.put("base64", new n());
        map.put("hex", new o());
        p pVar = new p(Charset.forName("ISO-10646-UCS-2"));
        map.put("ucs2", pVar);
        map.put("ucs-2", pVar);
        q qVar = new q(Charset.forName("UTF-16LE"));
        map.put("utf16le", qVar);
        map.put("utf-16le", qVar);
        r rVar = new r();
        map.put("utf8", rVar);
        map.put(ProtocolPackage.ServerEncoding, rVar);
        s sVar = new s();
        map.put("latin1", sVar);
        map.put("binary", sVar);
    }
}
