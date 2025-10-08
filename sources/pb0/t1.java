package pb0;

@cv4.b
/* loaded from: classes.dex */
public final class t1 extends bv4.w implements qb0.z {
    public void aa(String bizType, String bizId, String errorCode, String errorMsg) {
        kotlin.jvm.internal.o.g(bizType, "bizType");
        kotlin.jvm.internal.o.g(bizId, "bizId");
        kotlin.jvm.internal.o.g(errorCode, "errorCode");
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24610, bizType, bizId, errorCode, errorMsg);
    }
}
