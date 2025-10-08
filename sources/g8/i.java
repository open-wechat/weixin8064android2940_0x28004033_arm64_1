package g8;

import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f236658c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f236659a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f236660b = -1;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.google.android.exoplayer2.metadata.Metadata r8) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            r0 = 0
            r1 = r0
        L2:
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = r8.f25733d
            int r3 = r2.length
            if (r1 >= r3) goto L4c
            r2 = r2[r1]
            boolean r3 = r2 instanceof com.google.android.exoplayer2.metadata.id3.CommentFrame
            if (r3 == 0) goto L49
            com.google.android.exoplayer2.metadata.id3.CommentFrame r2 = (com.google.android.exoplayer2.metadata.id3.CommentFrame) r2
            java.lang.String r3 = r2.f25757f
            java.lang.String r4 = "iTunSMPB"
            boolean r3 = r4.equals(r3)
            r4 = 1
            if (r3 != 0) goto L1c
        L1a:
            r2 = r0
            goto L46
        L1c:
            java.util.regex.Pattern r3 = g8.i.f236658c
            java.lang.String r2 = r2.f25758g
            java.util.regex.Matcher r2 = r3.matcher(r2)
            boolean r3 = r2.find()
            if (r3 == 0) goto L1a
            java.lang.String r3 = r2.group(r4)     // Catch: java.lang.NumberFormatException -> L1a
            r5 = 16
            int r3 = java.lang.Integer.parseInt(r3, r5)     // Catch: java.lang.NumberFormatException -> L1a
            r6 = 2
            java.lang.String r2 = r2.group(r6)     // Catch: java.lang.NumberFormatException -> L1a
            int r2 = java.lang.Integer.parseInt(r2, r5)     // Catch: java.lang.NumberFormatException -> L1a
            if (r3 > 0) goto L41
            if (r2 <= 0) goto L1a
        L41:
            r7.f236659a = r3     // Catch: java.lang.NumberFormatException -> L1a
            r7.f236660b = r2     // Catch: java.lang.NumberFormatException -> L1a
            r2 = r4
        L46:
            if (r2 == 0) goto L49
            return r4
        L49:
            int r1 = r1 + 1
            goto L2
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.i.a(com.google.android.exoplayer2.metadata.Metadata):boolean");
    }
}
