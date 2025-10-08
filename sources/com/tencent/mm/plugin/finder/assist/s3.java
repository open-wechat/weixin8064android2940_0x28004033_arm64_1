package com.tencent.mm.plugin.finder.assist;

import wq4.pb5;

/* loaded from: classes.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s3 f97059d = new s3();

    public s3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pb5 pb5Var = (pb5) obj;
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.o.d(pb5Var);
        sb6.append("related_event_type:" + pb5Var.getInteger(0) + ", related_event_id:" + pb5Var.getString(1));
        sb6.append(',');
        return sb6.toString();
    }
}
