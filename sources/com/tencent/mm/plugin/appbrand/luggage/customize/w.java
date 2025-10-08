package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.content.Context;
import android.text.SpannableString;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.c7;
import com.tencent.mm.feature.emoji.api.d6;
import com.tencent.mm.feature.emoji.b1;
import com.tencent.mm.feature.emoji.ua;
import com.tencent.mm.smiley.a2;
import com.tencent.mm.smiley.p0;
import com.tencent.mm.smiley.w1;

@cv4.b
/* loaded from: classes10.dex */
public final class w extends bv4.w implements be1.h {
    @Override // be1.h
    public SpannableString Q8(Context context, CharSequence charSequence, float f16) {
        ((ua) ((c7) n0.c(c7.class))).getClass();
        return w1.ga().sa(charSequence, true);
    }

    @Override // be1.h
    public be1.g f2(int i16) {
        ((b1) ((d6) n0.c(d6.class))).getClass();
        kotlin.jvm.internal.o.f(com.tencent.mm.smiley.g.b(), "getInstance(...)");
        boolean z16 = p0.f182848d;
        a2 a2VarE = com.tencent.mm.smiley.k0.f182819a.e(i16);
        if (a2VarE == null) {
            return null;
        }
        be1.g gVar = new be1.g();
        int[] iArr = a2VarE.f182732c;
        if (iArr.length > 0) {
            gVar.f14698a = iArr[0];
        }
        if (iArr.length > 1) {
            gVar.f14699b = iArr[1];
        }
        ((b1) ((d6) n0.c(d6.class))).getClass();
        kotlin.jvm.internal.o.f(com.tencent.mm.smiley.g.b(), "getInstance(...)");
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    @Override // be1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.text.Spannable lg(android.content.Context r18, android.text.Spannable r19, int r20, com.tencent.mm.pointers.PInt r21, android.text.Spannable.Factory r22) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.luggage.customize.w.lg(android.content.Context, android.text.Spannable, int, com.tencent.mm.pointers.PInt, android.text.Spannable$Factory):android.text.Spannable");
    }
}
