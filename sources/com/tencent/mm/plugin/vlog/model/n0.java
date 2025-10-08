package com.tencent.mm.plugin.vlog.model;

import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class n0 extends p0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String path, long j16, long j17, m0 m0Var, int i16, kotlin.jvm.internal.i iVar) {
        super(x0.f165710e, a0.f165471d, e1.f165516d, j16, j17, 0L, path, null, null, v2helper.EMethodEhanceHeadsetEC, null);
        m0 animType = (i16 & 8) != 0 ? m0.f165600d : m0Var;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(animType, "animType");
    }
}
