package em5;

import java.io.IOException;
import java.io.InputStream;
import java.security.AccessController;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.SortedMap;
import pm5.e;

/* loaded from: classes11.dex */
public class c implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final c f222167b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final String f222168c = d("Google Brotli Dec", "https://github.com/google/brotli/");

    /* renamed from: d, reason: collision with root package name */
    public static final String f222169d = d("XZ for Java", "https://tukaani.org/xz/java.html");

    /* renamed from: e, reason: collision with root package name */
    public static final String f222170e = d("Zstd JNI", "https://github.com/luben/zstd-jni");

    /* renamed from: a, reason: collision with root package name */
    public SortedMap f222171a;

    public static String d(String str, String str2) {
        return " In addition to Apache Commons Compress you need the " + str + " library - see " + str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0143 A[EDGE_INSN: B:123:0x0143->B:124:0x0144 BREAK  A[LOOP:4: B:118:0x0134->B:122:0x0141]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public em5.b a(java.io.InputStream r11) throws em5.a, java.io.IOException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em5.c.a(java.io.InputStream):em5.b");
    }

    public b b(String str, InputStream inputStream, boolean z16) throws a, ClassNotFoundException {
        if (str == null || inputStream == null) {
            throw new IllegalArgumentException("Compressor name and stream must not be null.");
        }
        try {
            if ("gz".equalsIgnoreCase(str)) {
                return new jm5.a(inputStream, z16);
            }
            if ("bzip2".equalsIgnoreCase(str)) {
                return new gm5.b(inputStream, z16);
            }
            boolean z17 = false;
            if ("br".equalsIgnoreCase(str)) {
                fm5.b bVar = fm5.c.f231899a;
                if (bVar == fm5.b.DONT_CACHE) {
                    try {
                        Class.forName("org.brotli.dec.BrotliInputStream");
                        z17 = true;
                    } catch (Exception | NoClassDefFoundError unused) {
                    }
                } else if (bVar == fm5.b.CACHED_AVAILABLE) {
                    z17 = true;
                }
                if (z17) {
                    return new fm5.a(inputStream);
                }
                throw new a("Brotli compression is not available." + f222168c);
            }
            if ("xz".equalsIgnoreCase(str)) {
                qm5.b bVar2 = qm5.c.f338150b;
                if (bVar2 == qm5.b.DONT_CACHE) {
                    try {
                        qm5.a.b(null, 0);
                        z17 = true;
                    } catch (NoClassDefFoundError unused2) {
                    }
                } else if (bVar2 == qm5.b.CACHED_AVAILABLE) {
                    z17 = true;
                }
                if (z17) {
                    return new qm5.a(inputStream, z16, -1);
                }
                throw new a("XZ compression is not available." + f222169d);
            }
            if ("zstd".equalsIgnoreCase(str)) {
                sm5.b bVar3 = sm5.c.f357558c;
                if (bVar3 == sm5.b.DONT_CACHE) {
                    try {
                        Class.forName("com.github.luben.zstd.ZstdInputStream");
                        z17 = true;
                    } catch (Exception | NoClassDefFoundError unused3) {
                    }
                } else if (bVar3 == sm5.b.CACHED_AVAILABLE) {
                    z17 = true;
                }
                if (z17) {
                    return new sm5.a(inputStream);
                }
                throw new a("Zstandard compression is not available." + f222170e);
            }
            if ("lzma".equalsIgnoreCase(str)) {
                mm5.b bVar4 = mm5.c.f305920b;
                if (bVar4 == mm5.b.DONT_CACHE) {
                    try {
                        int i16 = mm5.a.f305913f;
                        z17 = true;
                    } catch (NoClassDefFoundError unused4) {
                    }
                } else if (bVar4 == mm5.b.CACHED_AVAILABLE) {
                    z17 = true;
                }
                if (z17) {
                    return new mm5.a(inputStream, -1);
                }
                throw new a("LZMA compression is not available" + f222169d);
            }
            if ("pack200".equalsIgnoreCase(str)) {
                new om5.b(inputStream);
                throw null;
            }
            if ("snappy-raw".equalsIgnoreCase(str)) {
                return new e(inputStream, 32768);
            }
            if ("snappy-framed".equalsIgnoreCase(str)) {
                return new pm5.a(inputStream);
            }
            if ("z".equalsIgnoreCase(str)) {
                return new rm5.a(inputStream, -1);
            }
            if ("deflate".equalsIgnoreCase(str)) {
                return new hm5.a(inputStream);
            }
            if ("deflate64".equalsIgnoreCase(str)) {
                return new im5.a(inputStream);
            }
            if ("lz4-block".equalsIgnoreCase(str)) {
                return new km5.b(inputStream);
            }
            if ("lz4-framed".equalsIgnoreCase(str)) {
                return new km5.c(inputStream, z16);
            }
            if (this.f222171a == null) {
                this.f222171a = Collections.unmodifiableSortedMap((SortedMap) AccessController.doPrivileged(new c$$a()));
            }
            d dVar = (d) this.f222171a.get(str.toUpperCase(Locale.ROOT));
            if (dVar != null) {
                return ((c) dVar).b(str, inputStream, z16);
            }
            throw new a("Compressor: " + str + " not found.");
        } catch (IOException e16) {
            throw new a("Could not create CompressorInputStream.", e16);
        }
    }

    public Set c() {
        HashSet hashSet = new HashSet(14);
        Collections.addAll(hashSet, "gz", "br", "bzip2", "xz", "lzma", "pack200", "deflate", "snappy-raw", "snappy-framed", "z", "lz4-block", "lz4-framed", "zstd", "deflate64");
        return hashSet;
    }
}
