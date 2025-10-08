package com.tencent.mm.plugin.finder.view;

import android.graphics.Color;

/* loaded from: classes3.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final m1 f124601a = new m1();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f124602b = oh5.h.a(g1.f124224d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f124603c;

    static {
        oh5.h.a(j1.f124414d);
        oh5.h.a(h1.f124291d);
        f124603c = oh5.h.a(i1.f124332d);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(android.content.Context r18, android.widget.TextView r19, android.view.ViewGroup r20, wq4.bd0 r21, int r22, vb5.u r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.m1.a(android.content.Context, android.widget.TextView, android.view.ViewGroup, wq4.bd0, int, vb5.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Integer b(String str) {
        try {
            return Integer.valueOf(Color.parseColor(d(str)));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("EcShowBoxUtil", th6, "", new Object[0]);
            return null;
        }
    }

    public final int c() {
        return ((Number) ((oh5.n) f124602b).getValue()).intValue();
    }

    public final String d(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() != 9) {
            return str;
        }
        char cCharAt = str.charAt(0);
        String strSubstring = str.substring(1, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(3, 5);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(5, 7);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(7, 9);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3;
    }

    /* JADX WARN: Path cross not found for [B:21:0x00b2, B:89:0x03c2], limit reached: 114 */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0524 -> B:114:0x052a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0265 -> B:64:0x0271). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0298 -> B:66:0x02ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(android.content.Context r28, java.util.List r29, android.view.ViewGroup r30, int r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.m1.e(android.content.Context, java.util.List, android.view.ViewGroup, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
