package com.tencent.mm.modelbase;

import com.tencent.mm.repairer.config.msgsync.RepairerConfigNewInitNetSceneOpt;

/* loaded from: classes3.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m2 f66601d = new m2();

    public m2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = qy1.d.g().c(new RepairerConfigNewInitNetSceneOpt()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewInitThread", "isNetSceneOptOpen init:%s", Boolean.valueOf(z16));
        return Boolean.valueOf(z16);
    }
}
