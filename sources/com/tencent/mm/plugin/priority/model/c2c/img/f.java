package com.tencent.mm.plugin.priority.model.c2c.img;

import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class f extends cf3.c {
    public f(h hVar) {
        super(hVar);
        m2.j("MicroMsg.Priority.C2CMsgImgUsageStorage", "Create ImgUsageStorage", null);
    }

    @Override // cf3.c
    public String d() {
        return "C2CMsgImgUsage";
    }

    @Override // cf3.c
    public long e() {
        return 1L;
    }

    @Override // cf3.c
    public long f() {
        return 17L;
    }
}
