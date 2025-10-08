package bk5;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import qi5.r;

/* loaded from: classes14.dex */
public enum e {
    BOOLEAN(r.f337506i, DownloadSetting.TYPE_BOOLEAN, "Z", "java.lang.Boolean"),
    CHAR(r.f337507m, "char", "C", "java.lang.Character"),
    BYTE(r.f337508n, "byte", "B", "java.lang.Byte"),
    SHORT(r.f337509o, "short", ExifInterface.LATITUDE_SOUTH, "java.lang.Short"),
    INT(r.f337510p, "int", "I", "java.lang.Integer"),
    FLOAT(r.f337511q, "float", "F", "java.lang.Float"),
    LONG(r.f337512r, "long", "J", "java.lang.Long"),
    DOUBLE(r.f337513s, "double", "D", "java.lang.Double");


    /* renamed from: s */
    public static final Set f16877s = new HashSet();

    /* renamed from: t */
    public static final Map f16878t = new HashMap();

    /* renamed from: u */
    public static final Map f16879u = new EnumMap(r.class);

    /* renamed from: v */
    public static final Map f16880v = new HashMap();

    /* renamed from: d */
    public final r f16882d;

    /* renamed from: e */
    public final String f16883e;

    /* renamed from: f */
    public final String f16884f;

    /* renamed from: g */
    public final sj5.c f16885g;

    static {
        for (e eVar : values()) {
            ((HashSet) f16877s).add(eVar.j());
            Map map = f16878t;
            String str = eVar.f16883e;
            if (str == null) {
                a(11);
                throw null;
            }
            ((HashMap) map).put(str, eVar);
            ((EnumMap) f16879u).put((EnumMap) eVar.i(), (r) eVar);
            ((HashMap) f16880v).put(eVar.h(), eVar);
        }
    }

    e(r rVar, String str, String str2, String str3) {
        if (rVar == null) {
            a(6);
            throw null;
        }
        if (str == null) {
            a(7);
            throw null;
        }
        if (str2 == null) {
            a(8);
            throw null;
        }
        if (str3 == null) {
            a(9);
            throw null;
        }
        this.f16882d = rVar;
        this.f16883e = str;
        this.f16884f = str2;
        this.f16885g = new sj5.c(str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r7) {
        /*
            r0 = 4
            r1 = 2
            if (r7 == r1) goto Lc
            if (r7 == r0) goto Lc
            switch(r7) {
                case 10: goto Lc;
                case 11: goto Lc;
                case 12: goto Lc;
                case 13: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Le:
            if (r7 == r1) goto L17
            if (r7 == r0) goto L17
            switch(r7) {
                case 10: goto L17;
                case 11: goto L17;
                case 12: goto L17;
                case 13: goto L17;
                default: goto L15;
            }
        L15:
            r3 = 3
            goto L18
        L17:
            r3 = r1
        L18:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType"
            r5 = 0
            switch(r7) {
                case 1: goto L3c;
                case 2: goto L39;
                case 3: goto L34;
                case 4: goto L39;
                case 5: goto L2f;
                case 6: goto L2a;
                case 7: goto L3c;
                case 8: goto L2f;
                case 9: goto L25;
                case 10: goto L39;
                case 11: goto L39;
                case 12: goto L39;
                case 13: goto L39;
                default: goto L20;
            }
        L20:
            java.lang.String r6 = "className"
            r3[r5] = r6
            goto L40
        L25:
            java.lang.String r6 = "wrapperClassName"
            r3[r5] = r6
            goto L40
        L2a:
            java.lang.String r6 = "primitiveType"
            r3[r5] = r6
            goto L40
        L2f:
            java.lang.String r6 = "desc"
            r3[r5] = r6
            goto L40
        L34:
            java.lang.String r6 = "type"
            r3[r5] = r6
            goto L40
        L39:
            r3[r5] = r4
            goto L40
        L3c:
            java.lang.String r6 = "name"
            r3[r5] = r6
        L40:
            java.lang.String r5 = "get"
            r6 = 1
            if (r7 == r1) goto L61
            if (r7 == r0) goto L61
            switch(r7) {
                case 10: goto L5c;
                case 11: goto L57;
                case 12: goto L52;
                case 13: goto L4d;
                default: goto L4a;
            }
        L4a:
            r3[r6] = r4
            goto L63
        L4d:
            java.lang.String r4 = "getWrapperFqName"
            r3[r6] = r4
            goto L63
        L52:
            java.lang.String r4 = "getDesc"
            r3[r6] = r4
            goto L63
        L57:
            java.lang.String r4 = "getJavaKeywordName"
            r3[r6] = r4
            goto L63
        L5c:
            java.lang.String r4 = "getPrimitiveType"
            r3[r6] = r4
            goto L63
        L61:
            r3[r6] = r5
        L63:
            switch(r7) {
                case 1: goto L75;
                case 2: goto L77;
                case 3: goto L75;
                case 4: goto L77;
                case 5: goto L70;
                case 6: goto L6b;
                case 7: goto L6b;
                case 8: goto L6b;
                case 9: goto L6b;
                case 10: goto L77;
                case 11: goto L77;
                case 12: goto L77;
                case 13: goto L77;
                default: goto L66;
            }
        L66:
            java.lang.String r4 = "isWrapperClassName"
            r3[r1] = r4
            goto L77
        L6b:
            java.lang.String r4 = "<init>"
            r3[r1] = r4
            goto L77
        L70:
            java.lang.String r4 = "getByDesc"
            r3[r1] = r4
            goto L77
        L75:
            r3[r1] = r5
        L77:
            java.lang.String r2 = java.lang.String.format(r2, r3)
            if (r7 == r1) goto L88
            if (r7 == r0) goto L88
            switch(r7) {
                case 10: goto L88;
                case 11: goto L88;
                case 12: goto L88;
                case 13: goto L88;
                default: goto L82;
            }
        L82:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r2)
            goto L8d
        L88:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r2)
        L8d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: bk5.e.a(int):void");
    }

    public static e b(String str) {
        if (str == null) {
            a(1);
            throw null;
        }
        e eVar = (e) ((HashMap) f16878t).get(str);
        if (eVar != null) {
            return eVar;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    public String h() {
        String str = this.f16884f;
        if (str != null) {
            return str;
        }
        a(12);
        throw null;
    }

    public r i() {
        r rVar = this.f16882d;
        if (rVar != null) {
            return rVar;
        }
        a(10);
        throw null;
    }

    public sj5.c j() {
        sj5.c cVar = this.f16885g;
        if (cVar != null) {
            return cVar;
        }
        a(13);
        throw null;
    }
}
