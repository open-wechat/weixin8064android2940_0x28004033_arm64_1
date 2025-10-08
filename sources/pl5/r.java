package pl5;

import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final Comparator f328582b = new q();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f328583c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final r f328584d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f328585e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f328586f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f328587g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f328588h;

    /* renamed from: i, reason: collision with root package name */
    public static final r f328589i;

    /* renamed from: j, reason: collision with root package name */
    public static final r f328590j;

    /* renamed from: k, reason: collision with root package name */
    public static final r f328591k;

    /* renamed from: l, reason: collision with root package name */
    public static final r f328592l;

    /* renamed from: m, reason: collision with root package name */
    public static final r f328593m;

    /* renamed from: n, reason: collision with root package name */
    public static final r f328594n;

    /* renamed from: o, reason: collision with root package name */
    public static final r f328595o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f328596p;

    /* renamed from: q, reason: collision with root package name */
    public static final r f328597q;

    /* renamed from: r, reason: collision with root package name */
    public static final r f328598r;

    /* renamed from: s, reason: collision with root package name */
    public static final r f328599s;

    /* renamed from: t, reason: collision with root package name */
    public static final r f328600t;

    /* renamed from: u, reason: collision with root package name */
    public static final r f328601u;

    /* renamed from: a, reason: collision with root package name */
    public final String f328602a;

    static {
        b("SSL_RSA_WITH_NULL_MD5", 1);
        b("SSL_RSA_WITH_NULL_SHA", 2);
        b("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        b("SSL_RSA_WITH_RC4_128_MD5", 4);
        b("SSL_RSA_WITH_RC4_128_SHA", 5);
        b("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        b("SSL_RSA_WITH_DES_CBC_SHA", 9);
        f328584d = b("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        b("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        b("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        b("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        b("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        b("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        b("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        b("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        b("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        b("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        b("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        b("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        b("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        b("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        b("TLS_KRB5_WITH_RC4_128_SHA", 32);
        b("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        b("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        b("TLS_KRB5_WITH_RC4_128_MD5", 36);
        b("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        b("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        b("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        b("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        f328585e = b("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        b("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        b("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        b("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        f328586f = b("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        b("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        b("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        b("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        b("TLS_RSA_WITH_NULL_SHA256", 59);
        b("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        b("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        b("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        b("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        b("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        b("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        b("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        b("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        b("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        b("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        b("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        b("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        b("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        b("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        b("TLS_PSK_WITH_RC4_128_SHA", 138);
        b("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        b("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        b("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        b("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        f328587g = b("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        f328588h = b("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        b("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        b("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX);
        b("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        b("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        b("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        b("TLS_DH_anon_WITH_AES_256_GCM_SHA384", TPPixelFormat.TP_PIX_FMT_MEDIACODEC);
        b("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        b("TLS_FALLBACK_SCSV", 22016);
        b("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        b("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        b("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        b("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        b("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        b("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        b("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        b("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        b("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        b("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        b("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        b("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        b("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        b("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        b("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        b("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        b("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        b("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        f328589i = b("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        f328590j = b("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        b("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        b("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        b("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        b("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        b("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        b("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        b("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        b("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        b("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        b("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        b("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        b("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        b("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        f328591k = b("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        f328592l = b("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        b("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        b("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        f328593m = b("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f328594n = b("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        b("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        b("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        b("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        b("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        f328595o = b("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        f328596p = b("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        b("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        b("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        f328597q = b("TLS_AES_128_GCM_SHA256", 4865);
        f328598r = b("TLS_AES_256_GCM_SHA384", 4866);
        f328599s = b("TLS_CHACHA20_POLY1305_SHA256", 4867);
        f328600t = b("TLS_AES_128_CCM_SHA256", 4868);
        f328601u = b("TLS_AES_256_CCM_8_SHA256", 4869);
    }

    public r(String str) {
        str.getClass();
        this.f328602a = str;
    }

    public static synchronized r a(String str) {
        r rVar;
        String str2;
        Map map = f328583c;
        rVar = (r) ((LinkedHashMap) map).get(str);
        if (rVar == null) {
            if (str.startsWith("TLS_")) {
                str2 = "SSL_" + str.substring(4);
            } else if (str.startsWith("SSL_")) {
                str2 = "TLS_" + str.substring(4);
            } else {
                str2 = str;
            }
            rVar = (r) ((LinkedHashMap) map).get(str2);
            if (rVar == null) {
                rVar = new r(str);
            }
            map.put(str, rVar);
        }
        return rVar;
    }

    public static r b(String str, int i16) {
        r rVar = new r(str);
        f328583c.put(str, rVar);
        return rVar;
    }

    public String toString() {
        return this.f328602a;
    }
}
