package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.PssInfo;
import java.util.Map;

/* loaded from: classes11.dex */
public final class p0 extends l0 {

    /* renamed from: c, reason: collision with root package name */
    public static final p0 f144305c = new p0();

    @Override // com.tencent.mm.plugin.performance.watchdogs.o0
    public String c() {
        return "pss";
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.o0
    public int d() {
        return 301;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public boolean i(s3 info) {
        String str;
        kotlin.jvm.internal.o.g(info, "info");
        Map map = info.f19882c;
        return ((map == null || (str = (String) map.get("summary.total-pss")) == null) ? 0L : Long.parseLong(str)) > 2147483648L;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public boolean j(MemInfo memInfo) {
        PssInfo pssInfo;
        return ((memInfo == null || (pssInfo = memInfo.f34516n) == null) ? 0L : (long) pssInfo.f34527d) > 2147483648L;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public void k(s3 info) {
        String str;
        kotlin.jvm.internal.o.g(info, "info");
        Map map = info.f19882c;
        g((map == null || (str = (String) map.get("summary.total-pss")) == null) ? 0L : Long.parseLong(str));
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public void l(MemInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        g(info.f34516n != null ? r3.f34527d : 0L);
    }
}
