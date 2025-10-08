package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import wq4.m06;
import wq4.yx3;

/* loaded from: classes3.dex */
public final class b9 {

    /* renamed from: a, reason: collision with root package name */
    public static final b9 f96559a = new b9();

    /* renamed from: b, reason: collision with root package name */
    public static final a9 f96560b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f96561c;

    static {
        HashMap map = new HashMap();
        w8 w8Var = y8.f97209a;
        String str = y8.f97217i.f97187b;
        x8 x8Var = y8.f97214f;
        map.put(str, x8Var.f97187b);
        map.put(y8.f97219k.f97187b, x8Var.f97187b);
        String str2 = y8.f97220l.f97187b;
        x8 x8Var2 = y8.f97218j;
        map.put(str2, x8Var2.f97187b);
        map.put(y8.f97222n.f97187b, y8.f97213e.f97187b);
        map.put(y8.f97221m.f97187b, x8Var2.f97187b);
        f96560b = new a9(map);
        f96561c = 21173;
    }

    public final void a(m06 curTagData, ArrayList dataList, boolean z16) {
        m06 m06Var;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(curTagData, "curTagData");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        String str = (String) f96560b.f96523a.get(curTagData.getString(1));
        if (str != null) {
            d9 d9Var = d9.f96622a;
            int size = dataList.size();
            m06 m06Var2 = null;
            int i16 = 0;
            for (Object obj : dataList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                m06 m06Var3 = (m06) obj;
                if (i16 < size && kotlin.jvm.internal.o.b(m06Var3.getString(1), str)) {
                    m06Var2 = m06Var3;
                }
                i16 = i17;
            }
            if (m06Var2 != null) {
                long j16 = curTagData.getLong(2) - m06Var2.getLong(2);
                String string = curTagData.getString(1);
                if (kotlin.jvm.internal.o.b(string, y8.f97217i.f97187b) ? true : kotlin.jvm.internal.o.b(string, y8.f97219k.f97187b)) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.idkeyStat(1552L, 1L, j16, false);
                    g0Var.idkeyStat(1552L, 5L, 1L, false);
                    if (kotlin.jvm.internal.o.b(curTagData.getString(1), y8.f97219k.f97187b) && (byteString = curTagData.getByteString(4)) != null) {
                        yx3 yx3Var = new yx3();
                        try {
                            yx3Var.parseFrom(byteString.g());
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                            yx3Var = null;
                        }
                        if (yx3Var != null) {
                            int integer = yx3Var.getInteger(1);
                            if (integer == -200030) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 52L);
                            } else if (integer == -200001) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 51L);
                            } else if (integer != -100038) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 54L);
                            } else {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 50L);
                            }
                        }
                    }
                    d9 d9Var2 = d9.f96622a;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "reportJoinLive " + j16, null);
                } else if (kotlin.jvm.internal.o.b(string, y8.f97220l.f97187b)) {
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var2.idkeyStat(1552L, 2L, j16, false);
                    g0Var2.idkeyStat(1552L, 6L, 1L, false);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "reportCdnConnect " + j16, null);
                } else if (kotlin.jvm.internal.o.b(string, y8.f97221m.f97187b)) {
                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var3.idkeyStat(1552L, 3L, j16, false);
                    g0Var3.idkeyStat(1552L, 7L, 1L, false);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "reportTrtcConnect " + j16, null);
                } else if (kotlin.jvm.internal.o.b(string, y8.f97222n.f97187b)) {
                    String string2 = curTagData.getString(0);
                    if (string2 != null) {
                        long j17 = curTagData.getLong(2);
                        int i18 = (int) j16;
                        boolean zF = d9Var.f(string2);
                        ConcurrentHashMap concurrentHashMap = d9.f96626e;
                        if (zF) {
                            k9 k9Var = (k9) concurrentHashMap.get(string2);
                            if (k9Var != null) {
                                k9Var.f96847b = (int) (j17 - k9Var.f96846a);
                                k9Var.f96848c = i18;
                            }
                        } else {
                            concurrentHashMap.put(string2, new k9(0L, 0, i18));
                        }
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1552L, 8L, j16, false);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "reportBeginPlay " + j16, null);
                }
            }
        }
        if (!z16 || (m06Var = (m06) ph5.n0.X(dataList)) == null) {
            return;
        }
        long j18 = curTagData.getLong(2) - m06Var.getLong(2);
        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var4.idkeyStat(1552L, 0L, j18, false);
        g0Var4.idkeyStat(1552L, 4L, 1L, false);
        d9 d9Var3 = d9.f96622a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "reportTotal " + j18, null);
    }
}
