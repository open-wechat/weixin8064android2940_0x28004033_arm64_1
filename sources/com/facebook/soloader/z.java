package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public final class z implements y {

    /* renamed from: a */
    public final /* synthetic */ boolean f25692a;

    /* renamed from: b */
    public final /* synthetic */ String f25693b;

    /* renamed from: c */
    public final /* synthetic */ String f25694c;

    /* renamed from: d */
    public final /* synthetic */ Runtime f25695d;

    /* renamed from: e */
    public final /* synthetic */ Method f25696e;

    public z(boolean z16, String str, String str2, Runtime runtime, Method method) {
        this.f25692a = z16;
        this.f25693b = str;
        this.f25694c = str2;
        this.f25695d = runtime;
        this.f25696e = method;
    }

    public final String a(String str) throws NoSuchAlgorithmException, IOException {
        try {
            File file = new File(str);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = fileInputStream.read(bArr);
                    if (i16 <= 0) {
                        String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                        return str2;
                    }
                    messageDigest.update(bArr, 0, i16);
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th8) {
                        th6.addSuppressed(th8);
                    }
                    throw th7;
                }
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e16) {
            return e16.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0035, code lost:
    
        if (r10 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0037, code lost:
    
        a(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r9, int r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r8.f25692a
            if (r0 == 0) goto L7a
            r0 = 4
            r10 = r10 & r0
            r1 = 1
            r2 = 0
            if (r10 != r0) goto Lc
            r10 = r1
            goto Ld
        Lc:
            r10 = r2
        Ld:
            if (r10 == 0) goto L12
            java.lang.String r10 = r8.f25693b
            goto L14
        L12:
            java.lang.String r10 = r8.f25694c
        L14:
            r0 = 0
            java.lang.Runtime r3 = r8.f25695d     // Catch: java.lang.Throwable -> L4f java.lang.reflect.InvocationTargetException -> L54 java.lang.IllegalArgumentException -> L56 java.lang.IllegalAccessException -> L58
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L4f java.lang.reflect.InvocationTargetException -> L54 java.lang.IllegalArgumentException -> L56 java.lang.IllegalAccessException -> L58
            java.lang.reflect.Method r4 = r8.f25696e     // Catch: java.lang.Throwable -> L41
            java.lang.Runtime r5 = r8.f25695d     // Catch: java.lang.Throwable -> L41
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L41
            r6[r2] = r9     // Catch: java.lang.Throwable -> L41
            java.lang.Class<com.facebook.soloader.c0> r2 = com.facebook.soloader.c0.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L41
            r6[r1] = r2     // Catch: java.lang.Throwable -> L41
            r1 = 2
            r6[r1] = r10     // Catch: java.lang.Throwable -> L41
            java.lang.Object r10 = r4.invoke(r5, r6)     // Catch: java.lang.Throwable -> L41
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L41
            if (r10 != 0) goto L3b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            if (r10 == 0) goto L84
            r8.a(r9)
            goto L84
        L3b:
            java.lang.UnsatisfiedLinkError r0 = new java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L4d
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L4d
            throw r0     // Catch: java.lang.Throwable -> L4d
        L41:
            r10 = move-exception
            r7 = r0
            r0 = r10
            r10 = r7
        L45:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r0     // Catch: java.lang.reflect.InvocationTargetException -> L47 java.lang.IllegalArgumentException -> L49 java.lang.IllegalAccessException -> L4b java.lang.Throwable -> L73
        L47:
            r0 = move-exception
            goto L5c
        L49:
            r0 = move-exception
            goto L5c
        L4b:
            r0 = move-exception
            goto L5c
        L4d:
            r0 = move-exception
            goto L45
        L4f:
            r10 = move-exception
            r7 = r0
            r0 = r10
            r10 = r7
            goto L74
        L54:
            r10 = move-exception
            goto L59
        L56:
            r10 = move-exception
            goto L59
        L58:
            r10 = move-exception
        L59:
            r7 = r0
            r0 = r10
            r10 = r7
        L5c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = "Error: Cannot load "
            r1.append(r2)     // Catch: java.lang.Throwable -> L73
            r1.append(r9)     // Catch: java.lang.Throwable -> L73
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Throwable -> L73
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L73
            r1.<init>(r10, r0)     // Catch: java.lang.Throwable -> L73
            throw r1     // Catch: java.lang.Throwable -> L73
        L73:
            r0 = move-exception
        L74:
            if (r10 == 0) goto L79
            r8.a(r9)
        L79:
            throw r0
        L7a:
            com.tencent.cso.CsoLoader r10 = com.tencent.cso.CsoLoader.f27464a
            java.lang.String r10 = "path"
            kotlin.jvm.internal.o.g(r9, r10)
            com.tencent.cso.CsoLoader.h(r9)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.z.b(java.lang.String, int):void");
    }
}
