package e4;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final String f218366d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f218367e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f218368f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f218369g;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f218370a;

    /* renamed from: b, reason: collision with root package name */
    public final int f218371b;

    /* renamed from: c, reason: collision with root package name */
    public final f f218372c;

    static {
        f fVar = k.f218382c;
        f218366d = Character.toString('\u200e');
        f218367e = Character.toString('\u200f');
        f218368f = new b(false, 2, fVar);
        f218369g = new b(true, 2, fVar);
    }

    public b(boolean z16, int i16, f fVar) {
        this.f218370a = z16;
        this.f218371b = i16;
        this.f218372c = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r9 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r0.f218364c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0084, code lost:
    
        if (r9 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (r9 != r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008c, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.CharSequence r9) {
        /*
            e4.a r0 = new e4.a
            r1 = 0
            r0.<init>(r9, r1)
            r0.f218364c = r1
            r9 = r1
            r2 = r9
            r3 = r2
        Lb:
            int r4 = r0.f218364c
            int r5 = r0.f218363b
            r6 = -1
            r7 = 1
            if (r4 >= r5) goto L6e
            if (r9 != 0) goto L6e
            java.lang.CharSequence r5 = r0.f218362a
            char r4 = r5.charAt(r4)
            r0.f218365d = r4
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L37
            int r4 = r0.f218364c
            int r4 = java.lang.Character.codePointAt(r5, r4)
            int r5 = r0.f218364c
            int r8 = java.lang.Character.charCount(r4)
            int r5 = r5 + r8
            r0.f218364c = r5
            byte r4 = java.lang.Character.getDirectionality(r4)
            goto L4b
        L37:
            int r4 = r0.f218364c
            int r4 = r4 + r7
            r0.f218364c = r4
            char r4 = r0.f218365d
            r5 = 1792(0x700, float:2.511E-42)
            if (r4 >= r5) goto L47
            byte[] r5 = e4.a.f218361e
            r4 = r5[r4]
            goto L4b
        L47:
            byte r4 = java.lang.Character.getDirectionality(r4)
        L4b:
            if (r4 == 0) goto L69
            if (r4 == r7) goto L66
            r5 = 2
            if (r4 == r5) goto L66
            r5 = 9
            if (r4 == r5) goto Lb
            switch(r4) {
                case 14: goto L62;
                case 15: goto L62;
                case 16: goto L5e;
                case 17: goto L5e;
                case 18: goto L5a;
                default: goto L59;
            }
        L59:
            goto L6c
        L5a:
            int r3 = r3 + (-1)
            r2 = r1
            goto Lb
        L5e:
            int r3 = r3 + 1
            r2 = r7
            goto Lb
        L62:
            int r3 = r3 + 1
            r2 = r6
            goto Lb
        L66:
            if (r3 != 0) goto L6c
            goto L86
        L69:
            if (r3 != 0) goto L6c
            goto L8a
        L6c:
            r9 = r3
            goto Lb
        L6e:
            if (r9 != 0) goto L71
            goto L8f
        L71:
            if (r2 == 0) goto L75
            r1 = r2
            goto L8f
        L75:
            int r2 = r0.f218364c
            if (r2 <= 0) goto L8f
            byte r2 = r0.a()
            switch(r2) {
                case 14: goto L88;
                case 15: goto L88;
                case 16: goto L84;
                case 17: goto L84;
                case 18: goto L81;
                default: goto L80;
            }
        L80:
            goto L75
        L81:
            int r3 = r3 + 1
            goto L75
        L84:
            if (r9 != r3) goto L8c
        L86:
            r1 = r7
            goto L8f
        L88:
            if (r9 != r3) goto L8c
        L8a:
            r1 = r6
            goto L8f
        L8c:
            int r3 = r3 + (-1)
            goto L75
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.b.a(java.lang.CharSequence):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0042, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(java.lang.CharSequence r7) {
        /*
            e4.a r0 = new e4.a
            r1 = 0
            r0.<init>(r7, r1)
            int r7 = r0.f218363b
            r0.f218364c = r7
            r7 = r1
        Lb:
            r2 = r7
        Lc:
            int r3 = r0.f218364c
            if (r3 <= 0) goto L42
            byte r3 = r0.a()
            r4 = -1
            if (r3 == 0) goto L3a
            r5 = 1
            if (r3 == r5) goto L33
            r6 = 2
            if (r3 == r6) goto L33
            r6 = 9
            if (r3 == r6) goto Lc
            switch(r3) {
                case 14: goto L2d;
                case 15: goto L2d;
                case 16: goto L2a;
                case 17: goto L2a;
                case 18: goto L27;
                default: goto L24;
            }
        L24:
            if (r7 != 0) goto Lc
            goto L40
        L27:
            int r2 = r2 + 1
            goto Lc
        L2a:
            if (r7 != r2) goto L30
            goto L35
        L2d:
            if (r7 != r2) goto L30
            goto L3c
        L30:
            int r2 = r2 + (-1)
            goto Lc
        L33:
            if (r2 != 0) goto L37
        L35:
            r1 = r5
            goto L42
        L37:
            if (r7 != 0) goto Lc
            goto L40
        L3a:
            if (r2 != 0) goto L3e
        L3c:
            r1 = r4
            goto L42
        L3e:
            if (r7 != 0) goto Lc
        L40:
            r7 = r2
            goto Lb
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.b.b(java.lang.CharSequence):int");
    }

    public static b c() {
        Locale locale = Locale.getDefault();
        int i16 = m.f218384a;
        return l.a(locale) == 1 ? f218369g : f218368f;
    }

    public CharSequence d(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((i) this.f218372c).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z16 = (this.f218371b & 2) != 0;
        String str = f218367e;
        String str2 = f218366d;
        boolean z17 = this.f218370a;
        if (z16) {
            boolean zB2 = ((i) (zB ? k.f218381b : k.f218380a)).b(charSequence, 0, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((z17 || !(zB2 || a(charSequence) == 1)) ? (!z17 || (zB2 && a(charSequence) != -1)) ? "" : str : str2));
        }
        if (zB != z17) {
            spannableStringBuilder.append(zB ? '\u202b' : '\u202a');
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append('\u202c');
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = ((i) (zB ? k.f218381b : k.f218380a)).b(charSequence, 0, charSequence.length());
        if (!z17 && (zB3 || b(charSequence) == 1)) {
            str = str2;
        } else if (!z17 || (zB3 && b(charSequence) != -1)) {
            str = "";
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
