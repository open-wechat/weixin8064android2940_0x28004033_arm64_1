package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class c0 implements com.tencent.mm.ipcinvoker.r {
    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.OpenBusinessViewUtil", "insert or update cache ret:%b", Boolean.valueOf(((IPCBoolean) obj).f64400d));
    }
}
