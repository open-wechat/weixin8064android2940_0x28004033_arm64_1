package com.tencent.mapsdk.core.utils.cache;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.jy;
import com.tencent.mapsdk.internal.jz;
import com.tencent.mapsdk.internal.ka;
import com.tencent.mapsdk.internal.ke;
import com.tencent.mapsdk.internal.ks;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mapsdk.internal.lb;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class DiskCache<D extends jz> extends ke<D> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f30151a = "DiskCache";

    /* renamed from: b, reason: collision with root package name */
    private static final String f30152b = ".disk_idx";

    /* renamed from: c, reason: collision with root package name */
    private static final String f30153c = ".disk_idx_root";

    /* renamed from: k, reason: collision with root package name */
    private static final a f30154k = new a() { // from class: com.tencent.mapsdk.core.utils.cache.DiskCache.1
        @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
        public final File a(String str, String str2, byte[] bArr) throws Throwable {
            File file = new File(str2, str);
            ks.a(file, bArr);
            return file;
        }

        @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
        public final byte[] a(String str, File file) {
            return ks.c(file);
        }

        @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
        public final boolean a(File file) {
            return ks.b(file);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private ka.a<b> f30155d;

    /* renamed from: e, reason: collision with root package name */
    private c f30156e;

    /* renamed from: f, reason: collision with root package name */
    private File f30157f;

    /* renamed from: g, reason: collision with root package name */
    private File f30158g;

    /* renamed from: h, reason: collision with root package name */
    private Map<String, String> f30159h;

    /* renamed from: i, reason: collision with root package name */
    private List<String> f30160i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f30161j;

    public interface a {
        File a(String str, String str2, byte[] bArr);

        boolean a(File file);

        byte[] a(String str, File file);
    }

    public static final class b extends jz {

        /* renamed from: a, reason: collision with root package name */
        File f30162a;

        /* renamed from: b, reason: collision with root package name */
        private int f30163b;

        public b(File file, int i16) {
            this.f30162a = file;
            this.f30163b = i16;
        }

        @Override // com.tencent.mapsdk.internal.jz
        public final void a(byte[] bArr) {
        }

        @Override // com.tencent.mapsdk.internal.jz
        public final byte[] b() {
            return new byte[this.f30163b];
        }

        public final String toString() {
            return this.f30162a.getName() + "," + this.f30163b;
        }

        @Override // com.tencent.mapsdk.internal.jz
        public final int a() {
            return this.f30163b;
        }
    }

    public static class c extends ke.c {

        /* renamed from: b, reason: collision with root package name */
        static final long f30164b = -1;

        /* renamed from: c, reason: collision with root package name */
        public File f30165c;

        /* renamed from: d, reason: collision with root package name */
        public String f30166d;

        /* renamed from: e, reason: collision with root package name */
        public a f30167e;

        /* renamed from: f, reason: collision with root package name */
        long f30168f;

        /* renamed from: g, reason: collision with root package name */
        int f30169g;

        /* renamed from: h, reason: collision with root package name */
        final jy.b<b> f30170h;

        /* renamed from: i, reason: collision with root package name */
        jy.b<File> f30171i;

        public c() {
            super(ke.a.DISK);
            this.f30165c = ks.f31624d;
            this.f30166d = "tmp";
            this.f30167e = DiskCache.f30154k;
            this.f30168f = -1L;
            this.f30170h = new jy.b<b>() { // from class: com.tencent.mapsdk.core.utils.cache.DiskCache.c.1
                @Override // com.tencent.mapsdk.internal.jy.b
                public final /* synthetic */ boolean a(b bVar) {
                    b bVar2 = bVar;
                    if (bVar2 == null) {
                        return false;
                    }
                    jy.b<File> bVar3 = c.this.f30171i;
                    boolean zA = bVar3 != null ? bVar3.a(bVar2.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar2.f30162a);
                    return true;
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                private boolean a2(b bVar) {
                    if (bVar == null) {
                        return false;
                    }
                    jy.b<File> bVar2 = c.this.f30171i;
                    boolean zA = bVar2 != null ? bVar2.a(bVar.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar.f30162a);
                    return true;
                }
            };
        }

        @Override // com.tencent.mapsdk.internal.ke.c
        public final String toString() {
            return "Options{mCacheDirectory=" + this.f30165c + ", mCacheName='" + this.f30166d + "', fileAccessStrategy=" + this.f30167e + "} " + super.toString();
        }

        private c a(jy.b<File> bVar) {
            this.f30171i = bVar;
            return this;
        }

        private File d() {
            return new File(this.f30165c, this.f30166d);
        }

        public final c c() {
            this.f30168f = 1024L;
            return this;
        }

        private c a(a aVar) {
            this.f30167e = aVar;
            return this;
        }

        private c a(File file) {
            this.f30165c = file;
            return this;
        }

        private c a(String str) {
            this.f30166d = str;
            return this;
        }

        private c(String str) {
            super(ke.a.DISK);
            this.f30165c = ks.f31624d;
            this.f30166d = "tmp";
            this.f30167e = DiskCache.f30154k;
            this.f30168f = -1L;
            this.f30170h = new jy.b<b>() { // from class: com.tencent.mapsdk.core.utils.cache.DiskCache.c.1
                @Override // com.tencent.mapsdk.internal.jy.b
                public final /* synthetic */ boolean a(b bVar) {
                    b bVar2 = bVar;
                    if (bVar2 == null) {
                        return false;
                    }
                    jy.b<File> bVar3 = c.this.f30171i;
                    boolean zA = bVar3 != null ? bVar3.a(bVar2.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar2.f30162a);
                    return true;
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                private boolean a2(b bVar) {
                    if (bVar == null) {
                        return false;
                    }
                    jy.b<File> bVar2 = c.this.f30171i;
                    boolean zA = bVar2 != null ? bVar2.a(bVar.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar.f30162a);
                    return true;
                }
            };
            this.f30166d = str;
        }

        public c(int i16) {
            super(ke.a.DISK);
            this.f30165c = ks.f31624d;
            this.f30166d = "tmp";
            this.f30167e = DiskCache.f30154k;
            this.f30168f = -1L;
            this.f30170h = new jy.b<b>() { // from class: com.tencent.mapsdk.core.utils.cache.DiskCache.c.1
                @Override // com.tencent.mapsdk.internal.jy.b
                public final /* synthetic */ boolean a(b bVar) {
                    b bVar2 = bVar;
                    if (bVar2 == null) {
                        return false;
                    }
                    jy.b<File> bVar3 = c.this.f30171i;
                    boolean zA = bVar3 != null ? bVar3.a(bVar2.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar2.f30162a);
                    return true;
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                private boolean a2(b bVar) {
                    if (bVar == null) {
                        return false;
                    }
                    jy.b<File> bVar2 = c.this.f30171i;
                    boolean zA = bVar2 != null ? bVar2.a(bVar.f30162a) : false;
                    if (zA) {
                        return zA;
                    }
                    ks.b(bVar.f30162a);
                    return true;
                }
            };
            this.f30169g = i16;
        }
    }

    public DiskCache(c cVar) throws Throwable {
        super(cVar);
        this.f30156e = cVar;
        if (cVar != null) {
            this.f30157f = ks.a(cVar.f30165c, cVar.f30166d);
            c cVar2 = this.f30156e;
            int i16 = cVar2.f31512k;
            boolean z16 = i16 == -1;
            this.f30161j = z16;
            if (!z16) {
                this.f30155d = new ka.a<>(i16, cVar2.f30170h);
            }
            this.f30158g = ks.b(this.f30157f, f30153c);
            this.f30160i = new ArrayList();
            this.f30159h = new HashMap();
            List<String> listD = ks.d(this.f30158g);
            if (listD != null) {
                for (String str : listD) {
                    if (str.length() > 0) {
                        String[] strArrSplit = str.split("#");
                        if (strArrSplit.length > 1) {
                            for (String str2 : strArrSplit[1].split(",")) {
                                this.f30159h.put(str2, strArrSplit[0]);
                            }
                        }
                    }
                }
            }
            lb.a("loadRootIndex count:" + this.f30159h.size(), "disk_cache_dir:" + this.f30157f);
        }
    }

    private c n() {
        return this.f30156e;
    }

    private void o() throws Throwable {
        this.f30158g = ks.b(this.f30157f, f30153c);
        this.f30160i = new ArrayList();
        this.f30159h = new HashMap();
        List<String> listD = ks.d(this.f30158g);
        if (listD != null) {
            for (String str : listD) {
                if (str.length() > 0) {
                    String[] strArrSplit = str.split("#");
                    if (strArrSplit.length > 1) {
                        for (String str2 : strArrSplit[1].split(",")) {
                            this.f30159h.put(str2, strArrSplit[0]);
                        }
                    }
                }
            }
        }
        lb.a("loadRootIndex count:" + this.f30159h.size(), "disk_cache_dir:" + this.f30157f);
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void a(String str, D d16) throws Throwable {
        if (TextUtils.isEmpty(str) || d16 == null) {
            return;
        }
        lb.b(kx.f31654q, str, this.f30156e.f30169g);
        String strA = this.f30156e.f31513l.a(str);
        byte[] bArrB = d16.b();
        if (bArrB != null) {
            File fileA = this.f30156e.f30167e.a(strA, this.f30157f.getAbsolutePath(), bArrB);
            if (!this.f30161j || this.f30156e.f30168f != -1) {
                b bVar = new b(fileA, bArrB.length);
                if (!this.f30161j) {
                    this.f30155d.a((ka.a<b>) strA, (String) bVar);
                }
                File file = bVar.f30162a;
                if (file != null) {
                    File parentFile = file.getParentFile();
                    File fileB = ks.b(parentFile, f30152b);
                    String str2 = strA + "#" + bVar.toString();
                    if (ks.d(fileB, str2) == -1) {
                        lb.a(f30151a).a("index writeLine data:".concat(String.valueOf(str2)));
                        ks.c(fileB, str2);
                    }
                    int iD = ks.d(this.f30158g, parentFile.getAbsolutePath());
                    if (iD != -1) {
                        String strConcat = ",".concat(String.valueOf(strA));
                        String strA2 = ks.a(this.f30158g, iD);
                        if (strA2 != null && !strA2.contains(strA)) {
                            lb.a(f30151a).a("root writeAppend data:".concat(String.valueOf(strConcat)));
                            ks.a(this.f30158g, iD, ",".concat(String.valueOf(strA)));
                        }
                    } else {
                        String str3 = parentFile.getAbsolutePath() + "#" + strA;
                        lb.a(f30151a).a("root writeLine data:".concat(String.valueOf(str3)));
                        ks.c(this.f30158g, str3);
                    }
                    this.f30159h.put(strA, parentFile.getAbsolutePath());
                }
            }
        }
        lb.a(kx.f31654q, str, (Object) "put data length", bArrB == null ? 0 : bArrB.length);
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void b() {
        File file = this.f30157f;
        if (file != null) {
            if (this.f30161j) {
                this.f30156e.f30167e.a(file);
            } else {
                this.f30155d.a();
                this.f30156e.f30167e.a(this.f30157f);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long c() {
        int size;
        if (this.f30161j) {
            c cVar = this.f30156e;
            if (cVar == null || cVar.f30168f == -1) {
                return -1L;
            }
            size = this.f30159h.size();
        } else {
            size = this.f30155d.d().size();
        }
        return size;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long d() {
        if (this.f30161j) {
            return -1L;
        }
        return this.f30155d.b();
    }

    @Override // com.tencent.mapsdk.internal.jy, com.tencent.mapsdk.internal.kf
    public final long e() {
        if (this.f30161j) {
            return -1L;
        }
        return this.f30155d.c();
    }

    public final void f() throws SecurityException {
        c cVar = this.f30156e;
        if (cVar == null || cVar.f30168f == -1 || this.f30159h.size() <= this.f30156e.f30168f) {
            return;
        }
        lb.a("cached tile count:" + this.f30159h.size());
        this.f30159h.size();
        b();
    }

    @Override // com.tencent.mapsdk.internal.ke
    public final /* bridge */ /* synthetic */ ke.c g() {
        return this.f30156e;
    }

    private void d(String str) throws Throwable {
        String strA;
        String str2 = this.f30159h.get(str);
        if (str2 != null) {
            lb.a(f30151a).a("key\uff1a".concat(String.valueOf(str)), "dir : ".concat(str2));
            File file = new File(new File(str2), f30152b);
            int iD = ks.d(file, str);
            if (iD != -1) {
                ks.b(file, iD);
            }
            int iD2 = ks.d(this.f30158g, str2);
            if (iD2 == -1 || (strA = ks.a(this.f30158g, iD2)) == null || !strA.contains(str)) {
                return;
            }
            ks.b(this.f30158g, iD2, strA.replaceAll(str + ",", ""));
        }
    }

    private void c(String str) throws Throwable {
        String str2 = this.f30159h.get(str);
        if (str2 == null || this.f30160i.contains(str2)) {
            return;
        }
        lb.a(f30151a).a("key\uff1a".concat(String.valueOf(str)), "dir : ".concat(str2));
        List<String> listD = ks.d(ks.b(new File(str2), f30152b));
        if (listD == null || listD.isEmpty()) {
            return;
        }
        lb.a(f30151a).a(listD.toArray());
        if (this.f30155d != null) {
            Iterator<String> it = listD.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split("#");
                String[] strArrSplit2 = strArrSplit[1].split(",");
                String str3 = strArrSplit[0];
                String str4 = strArrSplit2[0];
                this.f30155d.a((ka.a<b>) str3, (String) new b(new File(str2, str4), Integer.parseInt(strArrSplit2[1])));
            }
        }
        if (listD.size() > 0) {
            this.f30160i.add(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    @Override // com.tencent.mapsdk.internal.jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final D a(java.lang.String r10, java.lang.Class<D> r11) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = " must have a empty construct. #"
            java.lang.String r1 = "The "
            com.tencent.mapsdk.core.utils.cache.DiskCache$c r2 = r9.f30156e
            com.tencent.mapsdk.internal.ke$b r2 = r2.f31513l
            java.lang.String r2 = r2.a(r10)
            boolean r3 = r9.f30161j
            r4 = 0
            if (r3 == 0) goto L1b
            com.tencent.mapsdk.core.utils.cache.DiskCache$c r3 = r9.f30156e
            long r5 = r3.f30168f
            r7 = -1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L2f
        L1b:
            r9.c(r2)
            boolean r3 = r9.f30161j
            if (r3 != 0) goto L2f
            com.tencent.mapsdk.internal.ka$a<com.tencent.mapsdk.core.utils.cache.DiskCache$b> r3 = r9.f30155d
            java.lang.Object r3 = r3.b(r2)
            com.tencent.mapsdk.core.utils.cache.DiskCache$b r3 = (com.tencent.mapsdk.core.utils.cache.DiskCache.b) r3
            if (r3 == 0) goto L2f
            java.io.File r3 = r3.f30162a
            goto L30
        L2f:
            r3 = r4
        L30:
            com.tencent.mapsdk.core.utils.cache.DiskCache$c r5 = r9.f30156e
            com.tencent.mapsdk.core.utils.cache.DiskCache$a r5 = r5.f30167e
            byte[] r2 = r5.a(r2, r3)
            if (r2 == 0) goto L87
            java.lang.Object r3 = r11.newInstance()     // Catch: java.lang.InstantiationException -> L45 java.lang.IllegalAccessException -> L66
            r4 = r3
            com.tencent.mapsdk.internal.jz r4 = (com.tencent.mapsdk.internal.jz) r4     // Catch: java.lang.InstantiationException -> L45 java.lang.IllegalAccessException -> L66
            r4.a(r2)     // Catch: java.lang.InstantiationException -> L45 java.lang.IllegalAccessException -> L66
            goto L87
        L45:
            r10 = move-exception
            java.lang.Error r2 = new java.lang.Error
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            java.lang.String r11 = r11.getSimpleName()
            r3.append(r11)
            r3.append(r0)
            java.lang.String r11 = r10.getMessage()
            r3.append(r11)
            java.lang.String r11 = r3.toString()
            r2.<init>(r11, r10)
            throw r2
        L66:
            r10 = move-exception
            java.lang.Error r2 = new java.lang.Error
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            java.lang.String r11 = r11.getSimpleName()
            r3.append(r11)
            r3.append(r0)
            java.lang.String r11 = r10.getMessage()
            r3.append(r11)
            java.lang.String r11 = r3.toString()
            r2.<init>(r11, r10)
            throw r2
        L87:
            if (r2 != 0) goto L8b
            r11 = 0
            goto L8c
        L8b:
            int r11 = r2.length
        L8c:
            java.lang.String r0 = "DC"
            java.lang.String r1 = "get data length"
            com.tencent.mapsdk.internal.lb.a(r0, r10, r1, r11)
            com.tencent.mapsdk.core.utils.cache.DiskCache$c r11 = r9.f30156e
            int r11 = r11.f30169g
            com.tencent.mapsdk.internal.lb.f(r0, r10, r11)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.core.utils.cache.DiskCache.a(java.lang.String, java.lang.Class):com.tencent.mapsdk.internal.jz");
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final boolean a(String str) throws Throwable {
        String str2;
        String strA;
        String strA2 = this.f30156e.f31513l.a(str);
        if (!this.f30161j || this.f30156e.f30168f != -1) {
            c(strA2);
            if (!this.f30161j) {
                b bVarB = this.f30155d.b((ka.a<b>) strA2);
                file = bVarB != null ? bVarB.f30162a : null;
                if (file != null && file.exists()) {
                    this.f30155d.c(strA2);
                }
            }
            if (file != null && file.exists() && (str2 = this.f30159h.get(strA2)) != null) {
                lb.a(f30151a).a("key\uff1a".concat(String.valueOf(strA2)), "dir : ".concat(str2));
                File file = new File(new File(str2), f30152b);
                int iD = ks.d(file, strA2);
                if (iD != -1) {
                    ks.b(file, iD);
                }
                int iD2 = ks.d(this.f30158g, str2);
                if (iD2 != -1 && (strA = ks.a(this.f30158g, iD2)) != null && strA.contains(strA2)) {
                    ks.b(this.f30158g, iD2, strA.replaceAll(strA2 + ",", ""));
                }
            }
        }
        return this.f30156e.f30167e.a(file);
    }

    private void a(String str, b bVar) throws Throwable {
        File file = bVar.f30162a;
        if (file == null) {
            return;
        }
        File parentFile = file.getParentFile();
        File fileB = ks.b(parentFile, f30152b);
        String str2 = str + "#" + bVar.toString();
        if (ks.d(fileB, str2) == -1) {
            lb.a(f30151a).a("index writeLine data:".concat(String.valueOf(str2)));
            ks.c(fileB, str2);
        }
        int iD = ks.d(this.f30158g, parentFile.getAbsolutePath());
        if (iD != -1) {
            String strConcat = ",".concat(String.valueOf(str));
            String strA = ks.a(this.f30158g, iD);
            if (strA != null && !strA.contains(str)) {
                lb.a(f30151a).a("root writeAppend data:".concat(String.valueOf(strConcat)));
                ks.a(this.f30158g, iD, ",".concat(String.valueOf(str)));
            }
        } else {
            String str3 = parentFile.getAbsolutePath() + "#" + str;
            lb.a(f30151a).a("root writeLine data:".concat(String.valueOf(str3)));
            ks.c(this.f30158g, str3);
        }
        this.f30159h.put(str, parentFile.getAbsolutePath());
    }
}
