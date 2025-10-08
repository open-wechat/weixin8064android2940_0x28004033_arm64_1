package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class w5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w5 f100188d = new w5();

    public w5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Collections.synchronizedList(new LinkedList());
    }
}
