package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class f8 {

    /* renamed from: a */
    public static final f8 f99726a = new f8();

    public final boolean a(String source, String path) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        try {
            return b(source, path);
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManagerPathChecker", oa.b.SOURCE + source + ' ' + path + "  " + e16.getMessage(), null);
            return true;
        } catch (nt0.c e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManagerPathChecker", oa.b.SOURCE + source + ' ' + path + ' ' + e17.getMessage(), null);
            return true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f8.b(java.lang.String, java.lang.String):boolean");
    }
}
