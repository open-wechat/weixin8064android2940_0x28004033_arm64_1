package com.tencent.mm.plugin.multitask;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class s0 {

    /* renamed from: a */
    public static final s0 f141690a = new s0();

    public static final String b(String str, int i16) {
        String str2 = String.format(Locale.US, "%s#%d", Arrays.copyOf(new Object[]{str, Integer.valueOf(i16)}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }

    public static final String c(String str) {
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        char[] cArr = z2.f182641a;
        String strB = z2.b(str2.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        return strB;
    }

    public static final String d(String str) {
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        char[] cArr = z2.f182641a;
        String strB = z2.b(str2.getBytes());
        kotlin.jvm.internal.o.f(strB, "getMD5String(...)");
        return strB;
    }

    public final String a(String path, wu0.g imageLoaderOptions) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(imageLoaderOptions, "imageLoaderOptions");
        if (imageLoaderOptions.f417327v) {
            path = path + "round" + imageLoaderOptions.f417328w;
        }
        String str = imageLoaderOptions.f417325t;
        if (!x8.K0(str)) {
            path = path + str;
        }
        return path + "size" + imageLoaderOptions.f417314i + imageLoaderOptions.f417315j;
    }

    public final int e(MultiTaskInfo multiTaskInfo) {
        return g(multiTaskInfo) ? R.raw.icons_multi_task_star_line_filled : R.raw.star_heavy;
    }

    public final String f(Context context, MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        if (h()) {
            String strC = g(multiTaskInfo) ? u3.j.c(context, R.string.o0y) : u3.j.c(context, R.string.c0x);
            kotlin.jvm.internal.o.d(strC);
            return strC;
        }
        String strC2 = u3.j.c(context, R.string.h0u);
        kotlin.jvm.internal.o.d(strC2);
        return strC2;
    }

    public final boolean g(MultiTaskInfo multiTaskInfo) {
        if (!h() || multiTaskInfo == null) {
            return false;
        }
        return ((p1) ((l0) bv4.n0.c(l0.class))).sa(multiTaskInfo);
    }

    public final boolean h() {
        return ((p1) ((l0) bv4.n0.c(l0.class))).da();
    }
}
