package hi4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c implements gi4.h {

    /* renamed from: a */
    public final String f261985a;

    /* renamed from: b */
    public final String f261986b;

    /* renamed from: c */
    public final String f261987c;

    /* renamed from: d */
    public final long f261988d;

    /* renamed from: e */
    public final d f261989e;

    /* renamed from: f */
    public final String f261990f;

    /* renamed from: g */
    public final String f261991g;

    /* renamed from: h */
    public final int f261992h;

    /* renamed from: i */
    public final int f261993i;

    /* renamed from: j */
    public final String f261994j;

    /* renamed from: k */
    public final int f261995k;

    /* renamed from: l */
    public final int f261996l;

    /* renamed from: m */
    public final int f261997m;

    /* renamed from: n */
    public final int f261998n;

    /* renamed from: o */
    public final String f261999o;

    public c(String sessionId, String searchId, String requestId, long j16, d actionId, String itemInfo, String docInfo, int i16, int i17, String reason, int i18, int i19, int i26, int i27, String extInfo) {
        o.g(sessionId, "sessionId");
        o.g(searchId, "searchId");
        o.g(requestId, "requestId");
        o.g(actionId, "actionId");
        o.g(itemInfo, "itemInfo");
        o.g(docInfo, "docInfo");
        o.g(reason, "reason");
        o.g(extInfo, "extInfo");
        this.f261985a = sessionId;
        this.f261986b = searchId;
        this.f261987c = requestId;
        this.f261988d = j16;
        this.f261989e = actionId;
        this.f261990f = itemInfo;
        this.f261991g = docInfo;
        this.f261992h = i16;
        this.f261993i = i17;
        this.f261994j = reason;
        this.f261995k = i18;
        this.f261996l = i19;
        this.f261997m = i26;
        this.f261998n = i27;
        this.f261999o = extInfo;
    }

    @Override // gi4.h
    public void a() {
        String str = this.f261986b;
        boolean z16 = str.length() == 0;
        String str2 = this.f261987c;
        if (z16) {
            str = str2;
        }
        ql3.f.INSTANCE.kvStat(25118, this.f261985a + ',' + str + ',' + str2 + ',' + this.f261988d + ',' + this.f261989e.f262010d + ',' + this.f261990f + ',' + this.f261991g + ',' + this.f261992h + ',' + this.f261993i + ',' + this.f261994j + ',' + this.f261995k + ',' + this.f261996l + ',' + this.f261997m + ',' + this.f261998n + ',' + r0.b(this.f261999o, ProtocolPackage.ServerEncoding));
    }

    @Override // gi4.h
    public gi4.h b(gi4.h item) {
        o.g(item, "item");
        c cVar = item instanceof c ? (c) item : null;
        if (cVar == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("25118 merge ");
        String str = this.f261991g;
        sb6.append(str);
        sb6.append(" with ");
        String str2 = cVar.f261991g;
        sb6.append(str2);
        m2.j("FTSReportItem25118", sb6.toString(), null);
        String docInfo = str + '#' + str2;
        long j16 = this.f261988d;
        int i16 = this.f261992h;
        int i17 = this.f261993i;
        int i18 = this.f261995k;
        int i19 = this.f261996l;
        int i26 = this.f261997m;
        int i27 = this.f261998n;
        String sessionId = this.f261985a;
        o.g(sessionId, "sessionId");
        String searchId = this.f261986b;
        o.g(searchId, "searchId");
        String requestId = this.f261987c;
        o.g(requestId, "requestId");
        d actionId = this.f261989e;
        o.g(actionId, "actionId");
        String itemInfo = this.f261990f;
        o.g(itemInfo, "itemInfo");
        o.g(docInfo, "docInfo");
        String reason = this.f261994j;
        o.g(reason, "reason");
        String extInfo = this.f261999o;
        o.g(extInfo, "extInfo");
        return new c(sessionId, searchId, requestId, j16, actionId, itemInfo, docInfo, i16, i17, reason, i18, i19, i26, i27, extInfo);
    }

    @Override // gi4.h
    public String c() {
        return "25118-" + this.f261985a + ',' + this.f261986b + ',' + this.f261987c + ',' + this.f261989e.f262010d + ',' + this.f261990f + ',' + this.f261992h + ',' + this.f261993i + ',' + this.f261994j + ',' + this.f261995k + ',' + this.f261996l + ',' + this.f261997m + ',' + this.f261998n + ',' + this.f261999o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f261985a, cVar.f261985a) && o.b(this.f261986b, cVar.f261986b) && o.b(this.f261987c, cVar.f261987c) && this.f261988d == cVar.f261988d && this.f261989e == cVar.f261989e && o.b(this.f261990f, cVar.f261990f) && o.b(this.f261991g, cVar.f261991g) && this.f261992h == cVar.f261992h && this.f261993i == cVar.f261993i && o.b(this.f261994j, cVar.f261994j) && this.f261995k == cVar.f261995k && this.f261996l == cVar.f261996l && this.f261997m == cVar.f261997m && this.f261998n == cVar.f261998n && o.b(this.f261999o, cVar.f261999o);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.f261985a.hashCode() * 31) + this.f261986b.hashCode()) * 31) + this.f261987c.hashCode()) * 31) + Long.hashCode(this.f261988d)) * 31) + this.f261989e.hashCode()) * 31) + this.f261990f.hashCode()) * 31) + this.f261991g.hashCode()) * 31) + Integer.hashCode(this.f261992h)) * 31) + Integer.hashCode(this.f261993i)) * 31) + this.f261994j.hashCode()) * 31) + Integer.hashCode(this.f261995k)) * 31) + Integer.hashCode(this.f261996l)) * 31) + Integer.hashCode(this.f261997m)) * 31) + Integer.hashCode(this.f261998n)) * 31) + this.f261999o.hashCode();
    }

    public String toString() {
        return "FTSReportItem25118(sessionId=" + this.f261985a + ", searchId=" + this.f261986b + ", requestId=" + this.f261987c + ", timestampMs=" + this.f261988d + ", actionId=" + this.f261989e + ", itemInfo=" + this.f261990f + ", docInfo=" + this.f261991g + ", isDisplay=" + this.f261992h + ", isWebViewRealShow=" + this.f261993i + ", reason=" + this.f261994j + ", h5Version=" + this.f261995k + ", scene=" + this.f261996l + ", actionType=" + this.f261997m + ", businessType=" + this.f261998n + ", extInfo=" + this.f261999o + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2, String str3, long j16, d dVar, String str4, String str5, int i16, int i17, String str6, int i18, int i19, int i26, int i27, String str7, int i28, i iVar) {
        long jCurrentTimeMillis;
        String str8 = (i28 & 2) != 0 ? "" : str2;
        if ((i28 & 8) != 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = j16;
        }
        this(str, str8, str3, jCurrentTimeMillis, dVar, str4, str5, (i28 & 128) != 0 ? 1 : i16, (i28 & 256) != 0 ? 1 : i17, (i28 & 512) != 0 ? "" : str6, (i28 & 1024) != 0 ? 2 : i18, i19, (i28 & 4096) != 0 ? 0 : i26, i27, (i28 & 16384) != 0 ? "" : str7);
    }
}
