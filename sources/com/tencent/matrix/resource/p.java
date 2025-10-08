package com.tencent.matrix.resource;

/* loaded from: classes11.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.m implements di5.r {
    public p(MemoryUtil memoryUtil) {
        super(4, memoryUtil, MemoryUtil.class, "forkAnalyze", "forkAnalyze(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)I", 0);
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String p16 = (String) obj;
        String p26 = (String) obj2;
        String p36 = (String) obj3;
        long jLongValue = ((Number) obj4).longValue();
        kotlin.jvm.internal.o.g(p16, "p1");
        kotlin.jvm.internal.o.g(p26, "p2");
        kotlin.jvm.internal.o.g(p36, "p3");
        return Integer.valueOf(((MemoryUtil) this.receiver).forkAnalyze(p16, p26, p36, jLongValue));
    }
}
