package com.tencent.mm.plugin.fts;

import com.tencent.mm.repairer.config.fts.RepairerConfigFTSUseThreadPool;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s f129549d = new s();

    public s() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(qy1.d.g().c(new RepairerConfigFTSUseThreadPool()) == 1);
    }
}
