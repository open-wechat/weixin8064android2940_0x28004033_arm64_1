package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;
import java.util.Arrays;
import wq4.lm0;
import wq4.tl0;

@cv4.b
/* loaded from: classes6.dex */
public final class z9 extends bv4.w implements vz1.b4 {
    public int aa(String sourceId) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        vz1.d2 d2VarW6 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().w6(sourceId);
        if (d2VarW6 != null) {
            return d2VarW6.field_id;
        }
        return -1;
    }

    public lm0 da(String sourceId) {
        tl0 tl0Var;
        lm0 lm0Var;
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        vz1.d2 d2VarW6 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().w6(sourceId);
        if (d2VarW6 == null || (tl0Var = d2VarW6.field_favProto) == null || (lm0Var = tl0Var.f410842m) == null) {
            return null;
        }
        return lm0Var;
    }

    public String fa(int i16) {
        if (i16 <= 1) {
            return "";
        }
        String strR = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.cdw);
        kotlin.jvm.internal.o.d(strR);
        String str = String.format(strR, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str.concat(" ");
    }
}
