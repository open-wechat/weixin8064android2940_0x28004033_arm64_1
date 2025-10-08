package vh0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Set;
import ph5.n0;
import wq4.a55;
import wq4.ps;
import wq4.rz3;
import wq4.z45;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f381681a;

    /* renamed from: b, reason: collision with root package name */
    public long f381682b;

    /* renamed from: c, reason: collision with root package name */
    public int f381683c;

    /* renamed from: d, reason: collision with root package name */
    public String f381684d;

    /* renamed from: e, reason: collision with root package name */
    public long f381685e;

    /* renamed from: f, reason: collision with root package name */
    public long f381686f;

    /* renamed from: g, reason: collision with root package name */
    public a f381687g;

    /* renamed from: h, reason: collision with root package name */
    public int f381688h;

    /* renamed from: i, reason: collision with root package name */
    public int f381689i;

    /* renamed from: j, reason: collision with root package name */
    public int f381690j;

    /* renamed from: k, reason: collision with root package name */
    public HashMap f381691k;

    /* renamed from: l, reason: collision with root package name */
    public int f381692l;

    /* renamed from: m, reason: collision with root package name */
    public final long f381693m;

    /* renamed from: n, reason: collision with root package name */
    public int f381694n;

    /* renamed from: o, reason: collision with root package name */
    public rz3 f381695o;

    /* renamed from: p, reason: collision with root package name */
    public String f381696p;

    /* renamed from: q, reason: collision with root package name */
    public long f381697q;

    /* renamed from: r, reason: collision with root package name */
    public long f381698r;

    /* renamed from: s, reason: collision with root package name */
    public final String f381699s;

    public g(String str, long j16, int i16, String str2, long j17, long j18, a aVar, int i17, int i18, int i19, HashMap map, int i26, long j19, int i27, rz3 rz3Var, String str3, long j26, long j27, int i28, kotlin.jvm.internal.i iVar) {
        int i29;
        String nickName;
        String liveName = (i28 & 1) != 0 ? "" : str;
        long j28 = (i28 & 2) != 0 ? -1L : j16;
        int i36 = (i28 & 4) != 0 ? 0 : i16;
        String str4 = (i28 & 8) != 0 ? "" : str2;
        long j29 = (i28 & 16) != 0 ? -1L : j17;
        long j36 = (i28 & 32) == 0 ? j18 : -1L;
        a cdnSwitchMode = (i28 & 64) != 0 ? a.f381641e : aVar;
        int i37 = (i28 & 128) != 0 ? 0 : i17;
        int i38 = (i28 & 256) != 0 ? 0 : i18;
        int i39 = (i28 & 512) != 0 ? -1 : i19;
        HashMap cdnUrlMap = (i28 & 1024) != 0 ? new LinkedHashMap() : map;
        int i46 = i39;
        int i47 = (i28 & 2048) != 0 ? 0 : i26;
        long jCurrentTimeMillis = (i28 & 4096) != 0 ? System.currentTimeMillis() : j19;
        int i48 = (i28 & 8192) != 0 ? 0 : i27;
        rz3 channelParams = (i28 & 16384) != 0 ? new rz3() : rz3Var;
        if ((i28 & 32768) != 0) {
            i29 = i38;
            nickName = "";
        } else {
            i29 = i38;
            nickName = str3;
        }
        long j37 = (i28 & 65536) != 0 ? 0L : j26;
        long j38 = (i28 & 131072) != 0 ? 0L : j27;
        kotlin.jvm.internal.o.g(liveName, "liveName");
        kotlin.jvm.internal.o.g(cdnSwitchMode, "cdnSwitchMode");
        kotlin.jvm.internal.o.g(cdnUrlMap, "cdnUrlMap");
        kotlin.jvm.internal.o.g(channelParams, "channelParams");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f381681a = liveName;
        this.f381682b = j28;
        this.f381683c = i36;
        this.f381684d = str4;
        this.f381685e = j29;
        this.f381686f = j36;
        this.f381687g = cdnSwitchMode;
        this.f381688h = i37;
        this.f381689i = i29;
        this.f381690j = i46;
        this.f381691k = cdnUrlMap;
        this.f381692l = i47;
        this.f381693m = jCurrentTimeMillis;
        this.f381694n = i48;
        this.f381695o = channelParams;
        this.f381696p = nickName;
        this.f381697q = j37;
        this.f381698r = j38;
        this.f381699s = "LiveRoomInfo_" + hashCode();
    }

    public final int a() {
        if (b()) {
            return this.f381690j;
        }
        r rVarG = g(this.f381688h);
        if (rVarG != null) {
            return rVarG.f381743b;
        }
        return 0;
    }

    public final boolean b() {
        Object next;
        int i16 = this.f381690j;
        if (i16 < 0) {
            return false;
        }
        Collection collectionValues = this.f381691k.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((r) next).f381743b == i16) {
                break;
            }
        }
        return ((r) next) != null;
    }

    public final String c(int i16) {
        String str;
        String str2;
        int i17 = this.f381692l;
        String str3 = this.f381699s;
        Object obj = null;
        if (i17 != 1) {
            m2.j(str3, "getCdnBackUrl cdnQualityTag:" + i16 + ", liveInfo:" + this.f381691k.get(Integer.valueOf(i16)) + ", cdnQualitySvrcfg:" + this.f381688h + ",cdnCustomerSwitchCfg:" + this.f381690j, null);
            r rVar = (r) this.f381691k.get(Integer.valueOf(i16));
            if (rVar != null && (str = rVar.f381745d) != null) {
                return str;
            }
            r rVar2 = (r) this.f381691k.get(0);
            if (rVar2 != null) {
                return rVar2.f381745d;
            }
            return null;
        }
        m2.j(str3, "getCdnBackUrl cdnQualityTag:" + i16 + ", liveInfo:" + this.f381691k.get(Integer.valueOf(i16)) + ", cdnQualitySvrcfg:" + this.f381688h + ",cdnCustomerSwitchCfg:" + this.f381690j, null);
        LinkedList cdn_trans_info = this.f381695o.f409431m;
        kotlin.jvm.internal.o.f(cdn_trans_info, "cdn_trans_info");
        Iterator it = cdn_trans_info.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ps) next).f407600o == 1) {
                obj = next;
                break;
            }
        }
        ps psVar = (ps) obj;
        return (psVar == null || (str2 = psVar.f407601p) == null) ? "" : str2;
    }

    public final int d(int i16) {
        r rVar = (r) this.f381691k.get(Integer.valueOf(i16));
        if (rVar == null && (rVar = (r) this.f381691k.get(0)) == null) {
            return 0;
        }
        return rVar.f381743b;
    }

    public final String e(int i16) {
        String str;
        LinkedList linkedList;
        Object next;
        String str2;
        String str3;
        int i17 = this.f381692l;
        String str4 = this.f381699s;
        Object obj = null;
        if (i17 == 1) {
            m2.j(str4, "getCdnUrl cdnQualityTag:" + i16 + ", liveInfo:" + this.f381691k.get(Integer.valueOf(i16)) + ", cdnQualitySvrcfg:" + this.f381688h + ",cdnCustomerSwitchCfg:" + this.f381690j, null);
            LinkedList cdn_trans_info = this.f381695o.f409431m;
            kotlin.jvm.internal.o.f(cdn_trans_info, "cdn_trans_info");
            Iterator it = cdn_trans_info.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (((ps) next2).f407600o == 1) {
                    obj = next2;
                    break;
                }
            }
            ps psVar = (ps) obj;
            return (psVar == null || (str3 = psVar.f407593e) == null) ? "" : str3;
        }
        Set setKeySet = this.f381691k.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        int iZ = n0.Z(setKeySet, Integer.valueOf(i16));
        z45 z45Var = this.f381695o.f409436p1;
        if (z45Var != null && (linkedList = z45Var.f415734d) != null) {
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (((a55) next).f394473d == iZ) {
                    break;
                }
            }
            a55 a55Var = (a55) next;
            if (a55Var != null) {
                m2.j(str4, "getCdnUrl cdnQualityTag:" + i16 + " urlIndex: " + iZ + " blockFlag: " + a55Var.f394474e, null);
                if (a55Var.f394474e == 1) {
                    return c(i16);
                }
                r rVar = (r) this.f381691k.get(Integer.valueOf(i16));
                if (rVar != null && (str2 = rVar.f381742a) != null) {
                    return str2;
                }
                r rVar2 = (r) this.f381691k.get(0);
                if (rVar2 != null) {
                    return rVar2.f381742a;
                }
                return null;
            }
        }
        m2.j(str4, "getCdnUrl cdnQualityTag:" + i16 + ", liveInfo:" + this.f381691k.get(Integer.valueOf(i16)) + ", cdnQualitySvrcfg:" + this.f381688h + ",cdnCustomerSwitchCfg:" + this.f381690j, null);
        r rVar3 = (r) this.f381691k.get(Integer.valueOf(i16));
        if (rVar3 != null && (str = rVar3.f381742a) != null) {
            return str;
        }
        r rVar4 = (r) this.f381691k.get(0);
        if (rVar4 != null) {
            return rVar4.f381742a;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f381681a, gVar.f381681a) && this.f381682b == gVar.f381682b && this.f381683c == gVar.f381683c && kotlin.jvm.internal.o.b(this.f381684d, gVar.f381684d) && this.f381685e == gVar.f381685e && this.f381686f == gVar.f381686f && this.f381687g == gVar.f381687g && this.f381688h == gVar.f381688h && this.f381689i == gVar.f381689i && this.f381690j == gVar.f381690j && kotlin.jvm.internal.o.b(this.f381691k, gVar.f381691k) && this.f381692l == gVar.f381692l && this.f381693m == gVar.f381693m && this.f381694n == gVar.f381694n && kotlin.jvm.internal.o.b(this.f381695o, gVar.f381695o) && kotlin.jvm.internal.o.b(this.f381696p, gVar.f381696p) && this.f381697q == gVar.f381697q && this.f381698r == gVar.f381698r;
    }

    public final ps f(int i16) {
        Object next;
        LinkedList cdn_trans_info = this.f381695o.f409431m;
        kotlin.jvm.internal.o.f(cdn_trans_info, "cdn_trans_info");
        Iterator it = cdn_trans_info.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ps) next).f407594f == i16) {
                break;
            }
        }
        return (ps) next;
    }

    public final r g(int i16) {
        m2.j(this.f381699s, "getLiveVideoInfo cdnQualityTag:" + i16 + ", liveInfo:" + this.f381691k.get(Integer.valueOf(i16)) + ", cdnQualitySvrcfg:" + this.f381688h + ",cdnCustomerSwitchCfg:" + this.f381690j, null);
        return (r) this.f381691k.get(Integer.valueOf(i16));
    }

    public final int h() {
        return this.f381694n;
    }

    public int hashCode() {
        int iHashCode = ((((this.f381681a.hashCode() * 31) + Long.hashCode(this.f381682b)) * 31) + Integer.hashCode(this.f381683c)) * 31;
        String str = this.f381684d;
        return ((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f381685e)) * 31) + Long.hashCode(this.f381686f)) * 31) + this.f381687g.hashCode()) * 31) + Integer.hashCode(this.f381688h)) * 31) + Integer.hashCode(this.f381689i)) * 31) + Integer.hashCode(this.f381690j)) * 31) + this.f381691k.hashCode()) * 31) + Integer.hashCode(this.f381692l)) * 31) + Long.hashCode(this.f381693m)) * 31) + Integer.hashCode(this.f381694n)) * 31) + this.f381695o.hashCode()) * 31) + this.f381696p.hashCode()) * 31) + Long.hashCode(this.f381697q)) * 31) + Long.hashCode(this.f381698r);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(int r7) {
        /*
            r6 = this;
            java.util.HashMap r0 = r6.f381691k
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L13:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r0.next()
            if (r2 < 0) goto L42
            vh0.r r3 = (vh0.r) r3
            int r4 = r3.f381743b
            if (r4 != r7) goto L3b
            java.lang.String r4 = r3.f381744c
            r5 = 1
            if (r4 == 0) goto L33
            int r4 = r4.length()
            if (r4 != 0) goto L31
            goto L33
        L31:
            r4 = r1
            goto L34
        L33:
            r4 = r5
        L34:
            if (r4 != 0) goto L3b
            int r3 = r3.f381743b
            if (r3 == 0) goto L3b
            goto L3c
        L3b:
            r5 = r1
        L3c:
            if (r5 == 0) goto L3f
            goto L48
        L3f:
            int r2 = r2 + 1
            goto L13
        L42:
            ph5.c0.p()
            r7 = 0
            throw r7
        L47:
            r2 = -1
        L48:
            vi0.g0 r7 = vi0.g0.f381988a
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.z.f182616a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vh0.g.i(int):int");
    }

    public String toString() {
        return "LiveRoomInfo(liveName=" + this.f381681a + ", liveId=" + this.f381682b + ", audienceMode=" + this.f381683c + ", anchorUserId=" + this.f381684d + ", appId=" + this.f381685e + ", bizId=" + this.f381686f + ", cdnSwitchMode=" + this.f381687g + ", cdnQualitySvrcfg=" + this.f381688h + ", cdnH265BackCfg=" + this.f381689i + ", cdnCustomerSwitchLevel=" + this.f381690j + ", cdnUrlMap=" + this.f381691k + ", cdnAudioMode=" + this.f381692l + ", startTime=" + this.f381693m + ", seiMode=" + this.f381694n + ", channelParams=" + this.f381695o + ", nickName=" + this.f381696p + ", useTXLivePlayerCustomRender=" + this.f381697q + ", customRenderInfo=" + this.f381698r + ')';
    }
}
