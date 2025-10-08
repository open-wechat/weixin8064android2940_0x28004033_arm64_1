package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifeNewFinderTopicSwitch;

/* loaded from: classes2.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f96411d = new j1();

    public j1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(qy1.d.g().c(new RepairerConfigNewLifeNewFinderTopicSwitch()) == 1);
    }
}
