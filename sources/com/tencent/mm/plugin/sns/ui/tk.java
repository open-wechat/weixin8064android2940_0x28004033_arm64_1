package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gf5.uc0;

/* loaded from: classes9.dex */
public final class tk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final tk f160654d = new tk();

    public tk() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper$playWithTing$1");
        uc0 it = (uc0) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper$playWithTing$1");
        kotlin.jvm.internal.o.g(it, "it");
        uc0 uc0Var = new uc0();
        uc0Var.parseFrom(it.getData());
        uc0Var.c(1118);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper$playWithTing$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper$playWithTing$1");
        return uc0Var;
    }
}
