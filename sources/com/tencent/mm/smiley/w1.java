package com.tencent.mm.smiley;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import com.tencent.mm.feature.emoji.api.b7;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes10.dex */
public class w1 extends bv4.w implements com.tencent.mm.pluginsdk.ui.span.p, b7 {

    /* renamed from: e */
    public static w1 f182917e;

    /* renamed from: d */
    public final int f182918d = 300;

    private w1() {
    }

    public static w1 ga() {
        if (f182917e == null) {
            f182917e = new w1();
        }
        return f182917e;
    }

    public void aa(Spannable spannable, int i16, int i17, int i18) {
        if (spannable == null || ((y45.n[]) spannable.getSpans(i16, i17, y45.n.class)).length <= 0) {
            return;
        }
        for (Object obj : (t05.b[]) spannable.getSpans(i16, i17, t05.b.class)) {
            spannable.removeSpan(obj);
        }
        t05.b bVar = new t05.b(i16, i17, i18);
        CharSequence charSequenceSubSequence = spannable.subSequence(i16, i17);
        kotlin.jvm.internal.o.g(charSequenceSubSequence, "<set-?>");
        bVar.f360108b = charSequenceSubSequence;
        spannable.setSpan(bVar, i16, i17, 33);
    }

    public boolean da(CharSequence charSequence) {
        g gVarB = g.b();
        String string = charSequence.toString();
        gVarB.getClass();
        boolean z16 = p0.f182848d;
        k0.f182819a.getClass();
        if (string == null) {
            return false;
        }
        if (string.length() == 0) {
            return false;
        }
        p pVar = m.f182826a;
        int length = string.length();
        r rVar = new r(pVar.f182847e);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        rVar.a(string, 0, length, new o(h0Var));
        z0 z0Var = (z0) h0Var.f292782d;
        return z0Var != null && (z0Var instanceof a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fa(java.lang.CharSequence r6) {
        /*
            r5 = this;
            com.tencent.mm.smiley.s1 r0 = com.tencent.mm.smiley.s1.a()
            java.lang.String r6 = r6.toString()
            r0.getClass()
            java.lang.String r1 = "source"
            kotlin.jvm.internal.o.g(r6, r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.J0(r6)
            r2 = 0
            if (r1 == 0) goto L19
            goto L3e
        L19:
            com.tencent.mm.smiley.l1 r0 = r0.f182903k
            int r1 = r6.length()
            com.tencent.mm.smiley.r r3 = new com.tencent.mm.smiley.r
            com.tencent.mm.smiley.v1 r0 = r0.f182824a
            r3.<init>(r0)
            kotlin.jvm.internal.h0 r0 = new kotlin.jvm.internal.h0
            r0.<init>()
            com.tencent.mm.smiley.k1 r4 = new com.tencent.mm.smiley.k1
            r4.<init>(r0)
            r3.a(r6, r2, r1, r4)
            java.lang.Object r6 = r0.f292782d
            com.tencent.mm.smiley.z0 r6 = (com.tencent.mm.smiley.z0) r6
            boolean r0 = r6 instanceof com.tencent.mm.smiley.g1
            if (r0 == 0) goto L3e
            com.tencent.mm.smiley.g1 r6 = (com.tencent.mm.smiley.g1) r6
            goto L3f
        L3e:
            r6 = 0
        L3f:
            if (r6 == 0) goto L42
            r2 = 1
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.w1.fa(java.lang.CharSequence):boolean");
    }

    public SpannableString ma(Context context, CharSequence charSequence) {
        return sa(charSequence, true);
    }

    public SpannableString sa(CharSequence charSequence, boolean z16) {
        boolean z17;
        if (charSequence == null || x8.K0(charSequence.toString())) {
            return new SpannableString("");
        }
        SpannableString spannableString = charSequence instanceof SpannableString ? (SpannableString) charSequence : new SpannableString(charSequence);
        if (x8.K0(spannableString.toString())) {
            return new SpannableString("");
        }
        g gVarB = g.b();
        int i16 = this.f182918d;
        int length = spannableString.length();
        gVarB.getClass();
        if (spannableString.length() != 0) {
            if (!gVarB.f182773b) {
                int iMax = Math.max(0, 0);
                int length2 = (length < 0 || length > spannableString.length()) ? spannableString.length() : length;
                while (true) {
                    if (iMax >= length2) {
                        z17 = false;
                        break;
                    }
                    int iCodePointAt = Character.codePointAt(spannableString, iMax);
                    if ((iCodePointAt >= 8986 && iCodePointAt <= 11093) || (iCodePointAt >= 126980 && iCodePointAt <= 129784) || iCodePointAt == 65039) {
                        z17 = true;
                        break;
                    }
                    iMax += Character.charCount(iCodePointAt);
                }
                if (z17 && !gVarB.f182773b) {
                    if (!gVarB.f182773b) {
                        synchronized (gVarB) {
                            if (!gVarB.f182773b) {
                                boolean z18 = p0.f182848d;
                                k0.f182819a.j();
                                gVarB.f182773b = true;
                            }
                        }
                    }
                    m2.j("MicroMsg.EmojiHelper", "Found emoji code and try to init emoji resources.", null);
                }
            }
            j jVar = new j(gVarB, new PInt(0), i16, z16, new h(gVarB, spannableString));
            e0 e0Var = d0.f182747a;
            e0Var.getClass();
            new r(e0Var.f182759a).a(spannableString, 0, length, jVar);
        }
        aa(spannableString, 0, spannableString.length(), 1);
        return spannableString;
    }
}
