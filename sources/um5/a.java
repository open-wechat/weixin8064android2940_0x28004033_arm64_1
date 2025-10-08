package um5;

import java.security.PrivilegedAction;

/* loaded from: classes11.dex */
public final class a implements PrivilegedAction {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    @Override // java.security.PrivilegedAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object run() {
        /*
            r12 = this;
            java.lang.String r0 = "java.util.jar.Pack200.Unpacker"
            java.lang.String r1 = "org.apache.commons.compress.harmony.unpack200.Pack200UnpackerAdapter"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.ClassLoader r1 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Exception -> L15
            java.lang.Class r1 = r1.loadClass(r0)     // Catch: java.lang.Exception -> L15
            java.lang.Object r0 = r1.newInstance()     // Catch: java.lang.Exception -> L15
            return r0
        L15:
            r1 = move-exception
            java.lang.Error r2 = new java.lang.Error
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.util.ResourceBundle r3 = tm5.a.f365924a
            java.lang.String r4 = "archive.3E"
            if (r3 == 0) goto L26
            java.lang.String r4 = r3.getString(r4)     // Catch: java.util.MissingResourceException -> L26
        L26:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r5 = r4.length()
            int r5 = r5 + 20
            r3.<init>(r5)
            r5 = 1
            java.lang.String[] r6 = new java.lang.String[r5]
            r7 = 0
            r0 = r0[r7]
            if (r0 != 0) goto L3e
            java.lang.String r0 = "<null>"
            r6[r7] = r0
            goto L44
        L3e:
            java.lang.String r0 = r0.toString()
            r6[r7] = r0
        L44:
            r0 = 123(0x7b, float:1.72E-43)
            int r8 = r4.indexOf(r0, r7)
            if (r8 < 0) goto Lb6
            if (r8 == 0) goto L68
            int r9 = r8 + (-1)
            char r10 = r4.charAt(r9)
            r11 = 92
            if (r10 != r11) goto L68
            if (r8 == r5) goto L61
            java.lang.String r7 = r4.substring(r7, r9)
            r3.append(r7)
        L61:
            r3.append(r0)
            int r8 = r8 + 1
        L66:
            r7 = r8
            goto L44
        L68:
            int r0 = r4.length()
            int r0 = r0 + (-3)
            if (r8 <= r0) goto L7c
            java.lang.String r0 = r4.substring(r7)
            r3.append(r0)
            int r7 = r4.length()
            goto L44
        L7c:
            int r0 = r8 + 1
            char r9 = r4.charAt(r0)
            r10 = 10
            int r9 = java.lang.Character.digit(r9, r10)
            byte r9 = (byte) r9
            if (r9 < 0) goto Lad
            int r10 = r8 + 2
            char r10 = r4.charAt(r10)
            r11 = 125(0x7d, float:1.75E-43)
            if (r10 == r11) goto L96
            goto Lad
        L96:
            java.lang.String r0 = r4.substring(r7, r8)
            r3.append(r0)
            if (r9 < r5) goto La5
            java.lang.String r0 = "<missing argument>"
            r3.append(r0)
            goto Laa
        La5:
            r0 = r6[r9]
            r3.append(r0)
        Laa:
            int r8 = r8 + 3
            goto L66
        Lad:
            java.lang.String r7 = r4.substring(r7, r0)
            r3.append(r7)
            r7 = r0
            goto L44
        Lb6:
            int r0 = r4.length()
            if (r7 >= r0) goto Lc3
            java.lang.String r0 = r4.substring(r7)
            r3.append(r0)
        Lc3:
            java.lang.String r0 = r3.toString()
            r2.<init>(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: um5.a.run():java.lang.Object");
    }
}
