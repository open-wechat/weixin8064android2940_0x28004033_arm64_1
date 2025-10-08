package com.facebook.soloader;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class e extends d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f25648c = Collections.synchronizedSet(new HashSet());

    /* renamed from: a, reason: collision with root package name */
    public final String f25649a;

    /* renamed from: b, reason: collision with root package name */
    public final File f25650b;

    public e(Context context) throws NoSuchMethodException, SecurityException {
        String str;
        String strA = a0.a();
        if (strA != null) {
            String[] strArrSplit = strA.split(":");
            int length = strArrSplit.length;
            for (int i16 = 0; i16 < length; i16++) {
                str = strArrSplit[i16];
                if (str.contains(".apk!/")) {
                    break;
                }
            }
            str = null;
        } else {
            str = null;
        }
        this.f25649a = str;
        this.f25650b = new File(context.getApplicationInfo().sourceDir);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r5 = new com.facebook.soloader.i(r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (com.facebook.soloader.c0.f25633a == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        com.facebook.soloader.a.a("SoLoader.getElfDependencies[", r13, "]");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        r6 = com.facebook.soloader.w.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r7 = r6.length;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r8 >= r7) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        r9 = r6[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r0.contains(r9) != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r9.startsWith("/") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        com.facebook.soloader.c0.f(r9, null, null, r14 | 1, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        r14 = com.facebook.soloader.c0.f25633a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        r13 = move-exception;
     */
    @Override // com.facebook.soloader.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(java.lang.String r13, int r14, android.os.StrictMode.ThreadPolicy r15) throws java.lang.Throwable {
        /*
            r12 = this;
            com.facebook.soloader.y r0 = com.facebook.soloader.c0.f25634b
            if (r0 == 0) goto Lbf
            java.util.Set r0 = com.facebook.soloader.e.f25648c
            boolean r1 = r0.contains(r13)
            r2 = 0
            if (r1 == 0) goto Lbe
            java.lang.String r1 = r12.f25649a
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L17
            goto Lbe
        L17:
            java.lang.String r3 = "/"
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile
            java.io.File r5 = r12.f25650b
            r4.<init>(r5)
            java.util.Enumeration r5 = r4.entries()     // Catch: java.lang.Throwable -> Lb2
        L24:
            boolean r6 = r5.hasMoreElements()     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto L8f
            java.lang.Object r6 = r5.nextElement()     // Catch: java.lang.Throwable -> Lb2
            java.util.zip.ZipEntry r6 = (java.util.zip.ZipEntry) r6     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto L24
            java.lang.String r7 = r6.getName()     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r8.<init>()     // Catch: java.lang.Throwable -> Lb2
            r8.append(r3)     // Catch: java.lang.Throwable -> Lb2
            r8.append(r13)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lb2
            boolean r7 = r7.endsWith(r8)     // Catch: java.lang.Throwable -> Lb2
            if (r7 == 0) goto L24
            com.facebook.soloader.i r5 = new com.facebook.soloader.i     // Catch: java.lang.Throwable -> Lb2
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> Lb2
            boolean r6 = com.facebook.soloader.c0.f25633a     // Catch: java.lang.Throwable -> L83
            if (r6 == 0) goto L5b
            java.lang.String r6 = "SoLoader.getElfDependencies["
            java.lang.String r7 = "]"
            com.facebook.soloader.a.a(r6, r13, r7)     // Catch: java.lang.Throwable -> L83
        L5b:
            java.lang.String[] r6 = com.facebook.soloader.w.a(r5)     // Catch: java.lang.Throwable -> L7f
            int r7 = r6.length     // Catch: java.lang.Throwable -> L83
            r8 = r2
        L61:
            if (r8 >= r7) goto L7b
            r9 = r6[r8]     // Catch: java.lang.Throwable -> L83
            boolean r10 = r0.contains(r9)     // Catch: java.lang.Throwable -> L83
            if (r10 != 0) goto L78
            boolean r10 = r9.startsWith(r3)     // Catch: java.lang.Throwable -> L83
            if (r10 == 0) goto L72
            goto L78
        L72:
            r10 = r14 | 1
            r11 = 0
            com.facebook.soloader.c0.f(r9, r11, r11, r10, r15)     // Catch: java.lang.Throwable -> L83
        L78:
            int r8 = r8 + 1
            goto L61
        L7b:
            r5.close()     // Catch: java.lang.Throwable -> Lb2
            goto L8f
        L7f:
            r13 = move-exception
            boolean r14 = com.facebook.soloader.c0.f25633a     // Catch: java.lang.Throwable -> L83
            throw r13     // Catch: java.lang.Throwable -> L83
        L83:
            r13 = move-exception
            throw r13     // Catch: java.lang.Throwable -> L85
        L85:
            r14 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L8a
            goto L8e
        L8a:
            r15 = move-exception
            r13.addSuppressed(r15)     // Catch: java.lang.Throwable -> Lb2
        L8e:
            throw r14     // Catch: java.lang.Throwable -> Lb2
        L8f:
            r4.close()
            r14 = r14 | 4
            com.facebook.soloader.y r15 = com.facebook.soloader.c0.f25634b     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r0.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r0.append(r1)     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            java.lang.String r1 = java.io.File.separator     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r0.append(r1)     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r0.append(r13)     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            java.lang.String r13 = r0.toString()     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            com.facebook.soloader.z r15 = (com.facebook.soloader.z) r15     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r15.b(r13, r14)     // Catch: java.lang.UnsatisfiedLinkError -> Lb1
            r13 = 1
            return r13
        Lb1:
            return r2
        Lb2:
            r13 = move-exception
            throw r13     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r14 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> Lb9
            goto Lbd
        Lb9:
            r15 = move-exception
            r13.addSuppressed(r15)
        Lbd:
            throw r14
        Lbe:
            return r2
        Lbf:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "SoLoader.init() not yet called"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.e.a(java.lang.String, int, android.os.StrictMode$ThreadPolicy):int");
    }

    @Override // com.facebook.soloader.d0
    public void b(int i16) throws IOException {
        int iIndexOf;
        int i17;
        String str = this.f25649a;
        String strSubstring = (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(33)) < 0 || (i17 = iIndexOf + 2) >= str.length()) ? null : str.substring(i17);
        if (strSubstring == null) {
            return;
        }
        ZipFile zipFile = new ZipFile(this.f25650b);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement != null && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so") && zipEntryNextElement.getMethod() == 0) {
                    f25648c.add(zipEntryNextElement.getName().substring(strSubstring.length() + 1));
                }
            }
            zipFile.close();
        } finally {
        }
    }

    @Override // com.facebook.soloader.d0
    public String toString() {
        return e.class.getName() + "[root = " + this.f25649a + ']';
    }
}
