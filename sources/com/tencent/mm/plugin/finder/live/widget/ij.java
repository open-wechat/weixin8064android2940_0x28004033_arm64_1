package com.tencent.mm.plugin.finder.live.widget;

import wq4.sl6;

/* loaded from: classes2.dex */
public final class ij extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ij f112094d = new ij();

    public ij() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sl6 sl6Var = (sl6) obj;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(sl6Var.getLong(0));
        sb6.append('-');
        sb6.append(sl6Var.getLong(1));
        sb6.append(',');
        return sb6.toString();
    }
}
