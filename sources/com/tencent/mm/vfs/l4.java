package com.tencent.mm.vfs;

import java.util.Map;

/* loaded from: classes10.dex */
public final class l4 implements v5 {

    /* renamed from: a */
    public static final l4 f199752a = new l4();

    @Override // com.tencent.mm.vfs.v5
    public void a(String id6, FileSystem fs5, int i16, Map p16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(fs5, "fs");
        kotlin.jvm.internal.o.g(p16, "p");
        if (ph5.v.g(f7.f199626a, id6, 0, 0, 6, null) < 0) {
            return;
        }
        Object obj = p16.get("totalSize");
        Long l16 = obj instanceof Long ? (Long) obj : null;
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        Object obj2 = p16.get("fileCount");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (jLongValue <= 65536 || iIntValue <= 0) {
            return;
        }
        String strConcat = "@TencentRemain-".concat(id6);
        String strConcat2 = "@TencentRemain-".concat(id6);
        Object obj3 = p16.get("dirCount");
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Object obj4 = p16.get("maxDepth");
        Integer num3 = obj4 instanceof Integer ? (Integer) obj4 : null;
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        Object obj5 = p16.get("maxFileSize");
        Long l17 = obj5 instanceof Long ? (Long) obj5 : null;
        long jLongValue2 = l17 != null ? l17.longValue() : 0L;
        Object obj6 = p16.get("averageAge");
        Long l18 = obj6 instanceof Long ? (Long) obj6 : null;
        c1.g(strConcat, new a1(strConcat2, 0, 0, id6, jLongValue, iIntValue, iIntValue2, iIntValue3, jLongValue2, l18 != null ? l18.longValue() : 0L, 0L, 0L));
    }
}
