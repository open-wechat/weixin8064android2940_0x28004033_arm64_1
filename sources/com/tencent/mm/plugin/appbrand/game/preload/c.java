package com.tencent.mm.plugin.appbrand.game.preload;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f73760a;

    static {
        IPCString iPCString;
        String str;
        if (x8.K0(e.f73761a)) {
            try {
                iPCString = (IPCString) l.b(z9.f182649a, IPCVoid.f64407d, d.class);
            } catch (Exception e16) {
                m2.e("MicroMsg.WAGameLoadingImgPathRetriever", "retrieve ipc ex = %s", e16);
                iPCString = null;
            }
            if (iPCString == null) {
                String strD = vj0.b.D();
                if (!strD.endsWith("/")) {
                    strD = strD.concat("/");
                }
                str = strD + "appbrand/loadingurl";
            } else {
                str = iPCString.f64406d;
                e.f73761a = str;
            }
        } else {
            str = e.f73761a;
        }
        f73760a = str;
    }
}
