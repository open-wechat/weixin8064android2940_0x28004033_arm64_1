package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifeNewFinderTopicSwitch;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p f96445d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(qy1.d.g().c(new RepairerConfigNewLifeNewFinderTopicSwitch()) == 1);
    }
}
