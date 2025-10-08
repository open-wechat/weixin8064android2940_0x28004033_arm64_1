package mp;

import com.tencent.mm.smiley.a1;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class d implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f306093a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f306094b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f306095c;

    public d(e eVar, CharSequence charSequence, LinkedList linkedList) {
        this.f306093a = eVar;
        this.f306094b = charSequence;
        this.f306095c = linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // com.tencent.mm.smiley.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.mm.smiley.z0 r9, int r10, int r11) {
        /*
            r8 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r9, r0)
            boolean r0 = r9 instanceof mp.a
            r1 = 0
            if (r0 == 0) goto L7c
            mp.a r9 = (mp.a) r9
            mv0.f r0 = r9.f306089b
            java.lang.String r2 = r0.f307222e
            java.lang.String r3 = "lang"
            kotlin.jvm.internal.o.f(r2, r3)
            mp.e r3 = r8.f306093a
            r3.getClass()
            java.lang.String r4 = "en"
            java.lang.String r5 = "it"
            java.lang.String r6 = "id"
            java.lang.String r7 = "vi"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}
            java.util.Set r4 = ph5.z.y0(r4)
            boolean r2 = r4.contains(r2)
            if (r2 == 0) goto L70
            r3.getClass()
            java.lang.CharSequence r2 = r8.f306094b
            if (r2 == 0) goto L6d
            int r3 = r2.length()
            if (r11 >= r3) goto L54
            char r3 = r2.charAt(r11)
            boolean r3 = java.lang.Character.isUpperCase(r3)
            if (r3 != 0) goto L52
            char r3 = r2.charAt(r11)
            boolean r3 = java.lang.Character.isLowerCase(r3)
            if (r3 == 0) goto L54
        L52:
            r2 = r1
            goto L6e
        L54:
            if (r10 <= 0) goto L6d
            int r3 = r10 + (-1)
            char r4 = r2.charAt(r3)
            boolean r4 = java.lang.Character.isUpperCase(r4)
            if (r4 != 0) goto L52
            char r2 = r2.charAt(r3)
            boolean r2 = java.lang.Character.isLowerCase(r2)
            if (r2 == 0) goto L6d
            goto L52
        L6d:
            r2 = 1
        L6e:
            if (r2 == 0) goto L7c
        L70:
            mp.c r2 = new mp.c
            mv0.e r9 = r9.f306088a
            r2.<init>(r9, r0, r10, r11)
            java.util.LinkedList r9 = r8.f306095c
            r9.add(r2)
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mp.d.a(com.tencent.mm.smiley.z0, int, int):boolean");
    }
}
