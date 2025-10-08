package com.tencent.mm.plugin.finder.live.plugin;

import wq4.vo1;

/* loaded from: classes3.dex */
public final class el extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final el f106538d = new el();

    public el() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vo1 it = (vo1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = it.getString(0);
        if (string == null) {
            string = "";
        }
        return string.concat(",");
    }
}
