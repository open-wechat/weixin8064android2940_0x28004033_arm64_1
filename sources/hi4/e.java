package hi4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e implements gi4.h {

    /* renamed from: a */
    public final String f262011a;

    /* renamed from: b */
    public final String f262012b;

    /* renamed from: c */
    public final String f262013c;

    /* renamed from: d */
    public final int f262014d;

    /* renamed from: e */
    public final int f262015e;

    /* renamed from: f */
    public final f f262016f;

    /* renamed from: g */
    public final long f262017g;

    /* renamed from: h */
    public final String f262018h;

    /* renamed from: i */
    public final String f262019i;

    /* renamed from: j */
    public final String f262020j;

    /* renamed from: k */
    public final int f262021k;

    /* renamed from: l */
    public final String f262022l;

    /* renamed from: m */
    public final int f262023m;

    public e(String sessionId, String searchId, String requestId, int i16, int i17, f actionId, long j16, String featureInfo, String itemInfo, String docInfo, int i18, String parentSearchID, int i19) {
        o.g(sessionId, "sessionId");
        o.g(searchId, "searchId");
        o.g(requestId, "requestId");
        o.g(actionId, "actionId");
        o.g(featureInfo, "featureInfo");
        o.g(itemInfo, "itemInfo");
        o.g(docInfo, "docInfo");
        o.g(parentSearchID, "parentSearchID");
        this.f262011a = sessionId;
        this.f262012b = searchId;
        this.f262013c = requestId;
        this.f262014d = i16;
        this.f262015e = i17;
        this.f262016f = actionId;
        this.f262017g = j16;
        this.f262018h = featureInfo;
        this.f262019i = itemInfo;
        this.f262020j = docInfo;
        this.f262021k = i18;
        this.f262022l = parentSearchID;
        this.f262023m = i19;
    }

    @Override // gi4.h
    public void a() {
        String str = this.f262012b;
        boolean z16 = str.length() == 0;
        String str2 = this.f262013c;
        if (z16) {
            str = str2;
        }
        ql3.f.INSTANCE.kvStat(25147, this.f262011a + ',' + str + ',' + str2 + ',' + this.f262014d + ',' + this.f262015e + ',' + this.f262016f.f262028d + ',' + this.f262017g + ',' + this.f262018h + ',' + this.f262019i + ',' + this.f262020j + ',' + this.f262021k + ',' + this.f262022l + ',' + this.f262023m);
    }

    @Override // gi4.h
    public gi4.h b(gi4.h item) {
        o.g(item, "item");
        e eVar = item instanceof e ? (e) item : null;
        if (eVar == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("25147 merge ");
        String str = this.f262020j;
        sb6.append(str);
        sb6.append(" with ");
        String str2 = eVar.f262020j;
        sb6.append(str2);
        m2.j("FTSReportItem25147", sb6.toString(), null);
        String docInfo = str + '#' + str2;
        int i16 = this.f262014d;
        int i17 = this.f262015e;
        long j16 = this.f262017g;
        int i18 = this.f262021k;
        int i19 = this.f262023m;
        String sessionId = this.f262011a;
        o.g(sessionId, "sessionId");
        String searchId = this.f262012b;
        o.g(searchId, "searchId");
        String requestId = this.f262013c;
        o.g(requestId, "requestId");
        f actionId = this.f262016f;
        o.g(actionId, "actionId");
        String featureInfo = this.f262018h;
        o.g(featureInfo, "featureInfo");
        String itemInfo = this.f262019i;
        o.g(itemInfo, "itemInfo");
        o.g(docInfo, "docInfo");
        String parentSearchID = this.f262022l;
        o.g(parentSearchID, "parentSearchID");
        return new e(sessionId, searchId, requestId, i16, i17, actionId, j16, featureInfo, itemInfo, docInfo, i18, parentSearchID, i19);
    }

    @Override // gi4.h
    public String c() {
        return "25147-" + this.f262011a + ',' + this.f262012b + ',' + this.f262013c + ',' + this.f262014d + ',' + this.f262015e + ',' + this.f262016f.f262028d + ',' + this.f262018h + ',' + this.f262019i + ',' + this.f262021k + ',' + this.f262022l + ',' + this.f262023m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f262011a, eVar.f262011a) && o.b(this.f262012b, eVar.f262012b) && o.b(this.f262013c, eVar.f262013c) && this.f262014d == eVar.f262014d && this.f262015e == eVar.f262015e && this.f262016f == eVar.f262016f && this.f262017g == eVar.f262017g && o.b(this.f262018h, eVar.f262018h) && o.b(this.f262019i, eVar.f262019i) && o.b(this.f262020j, eVar.f262020j) && this.f262021k == eVar.f262021k && o.b(this.f262022l, eVar.f262022l) && this.f262023m == eVar.f262023m;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.f262011a.hashCode() * 31) + this.f262012b.hashCode()) * 31) + this.f262013c.hashCode()) * 31) + Integer.hashCode(this.f262014d)) * 31) + Integer.hashCode(this.f262015e)) * 31) + this.f262016f.hashCode()) * 31) + Long.hashCode(this.f262017g)) * 31) + this.f262018h.hashCode()) * 31) + this.f262019i.hashCode()) * 31) + this.f262020j.hashCode()) * 31) + Integer.hashCode(this.f262021k)) * 31) + this.f262022l.hashCode()) * 31) + Integer.hashCode(this.f262023m);
    }

    public String toString() {
        return "FTSReportItem25147(sessionId=" + this.f262011a + ", searchId=" + this.f262012b + ", requestId=" + this.f262013c + ", sceneType=" + this.f262014d + ", scene=" + this.f262015e + ", actionId=" + this.f262016f + ", clientTimestamp=" + this.f262017g + ", featureInfo=" + this.f262018h + ", itemInfo=" + this.f262019i + ", docInfo=" + this.f262020j + ", reqBusinessType=" + this.f262021k + ", parentSearchID=" + this.f262022l + ", h5Version=" + this.f262023m + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(String str, String str2, String str3, int i16, int i17, f fVar, long j16, String str4, String str5, String str6, int i18, String str7, int i19, int i26, i iVar) {
        long jCurrentTimeMillis;
        String str8 = (i26 & 2) != 0 ? "" : str2;
        String str9 = (i26 & 4) != 0 ? "" : str3;
        int i27 = (i26 & 8) != 0 ? 1 : i16;
        if ((i26 & 64) != 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = j16;
        }
        this(str, str8, str9, i27, i17, fVar, jCurrentTimeMillis, str4, (i26 & 256) != 0 ? "" : str5, (i26 & 512) != 0 ? "" : str6, (i26 & 1024) != 0 ? 0 : i18, (i26 & 2048) != 0 ? "" : str7, (i26 & 4096) != 0 ? 2 : i19);
    }
}
