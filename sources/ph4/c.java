package ph4;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final a f327376a;

    /* renamed from: b, reason: collision with root package name */
    public final b f327377b;

    /* renamed from: c, reason: collision with root package name */
    public final String f327378c;

    /* renamed from: d, reason: collision with root package name */
    public final String f327379d;

    /* renamed from: e, reason: collision with root package name */
    public final String f327380e;

    /* renamed from: f, reason: collision with root package name */
    public final int f327381f;

    /* renamed from: g, reason: collision with root package name */
    public final String f327382g;

    /* renamed from: h, reason: collision with root package name */
    public final String f327383h;

    /* renamed from: i, reason: collision with root package name */
    public final String f327384i;

    /* renamed from: j, reason: collision with root package name */
    public final String f327385j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f327386k;

    /* renamed from: l, reason: collision with root package name */
    public int f327387l;

    /* renamed from: m, reason: collision with root package name */
    public int f327388m;

    /* renamed from: n, reason: collision with root package name */
    public String f327389n;

    public c(a actionId, b actionType, String sessionId, String searchId, String requestId, int i16, String query, String docInfo, String itemInfo, String h5Version, boolean z16) {
        o.g(actionId, "actionId");
        o.g(actionType, "actionType");
        o.g(sessionId, "sessionId");
        o.g(searchId, "searchId");
        o.g(requestId, "requestId");
        o.g(query, "query");
        o.g(docInfo, "docInfo");
        o.g(itemInfo, "itemInfo");
        o.g(h5Version, "h5Version");
        this.f327376a = actionId;
        this.f327377b = actionType;
        this.f327378c = sessionId;
        this.f327379d = searchId;
        this.f327380e = requestId;
        this.f327381f = i16;
        this.f327382g = query;
        this.f327383h = docInfo;
        this.f327384i = itemInfo;
        this.f327385j = h5Version;
        this.f327386k = z16;
        this.f327387l = 3;
        this.f327388m = 6;
        this.f327389n = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final d a() throws UnsupportedEncodingException {
        String strB;
        String str;
        String str2;
        int i16;
        String str3;
        String strB2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ?? r36 = new Object[17];
        r36[0] = "";
        r36[1] = this.f327378c;
        r36[2] = this.f327379d;
        r36[3] = "";
        r36[4] = this.f327380e;
        r36[5] = Long.valueOf(jCurrentTimeMillis);
        r36[6] = Integer.valueOf(this.f327376a.f327355d);
        String str4 = this.f327384i;
        boolean z16 = str4.length() > 0;
        b bVar = this.f327377b;
        if (!z16) {
            int i17 = 65;
            switch (bVar.ordinal()) {
                case 15:
                    strB2 = "navbar";
                    break;
                case 16:
                    strB2 = r0.b("AI\u641c\u7d22", ProtocolPackage.ServerEncoding);
                    o.f(strB2, "encode(...)");
                    break;
                case 17:
                    strB2 = r0.b("\u95eeAI", ProtocolPackage.ServerEncoding);
                    o.f(strB2, "encode(...)");
                    break;
                default:
                    strB2 = r0.b("\u641c\u7d22\u6846", ProtocolPackage.ServerEncoding);
                    o.f(strB2, "encode(...)");
                    i17 = 64;
                    break;
            }
            str4 = "1|" + i17 + '|' + strB2;
        }
        r36[7] = str4;
        String str5 = this.f327383h;
        if (!(str5.length() > 0)) {
            String str6 = "aisearch";
            switch (bVar.ordinal()) {
                case 0:
                    strB = LiteAppCenter.FRAMEWORK_TYPE_NONE;
                    i16 = 0;
                    str3 = strB;
                    break;
                case 1:
                    strB = "voice";
                    i16 = 0;
                    str3 = strB;
                    break;
                case 2:
                    str = oa.a.SEARCH;
                    str6 = str;
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 3:
                    str = "txtbox";
                    str6 = str;
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 4:
                    strB = r0.b("\u6df1\u5ea6\u601d\u8003", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str6 = "deepthink";
                    str3 = str6;
                    i16 = 1;
                    break;
                case 5:
                    strB = r0.b("\u95ee\u771f\u4eba", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str6 = "ask_realpeople";
                    str3 = str6;
                    i16 = 1;
                    break;
                case 6:
                    strB = "photo";
                    str2 = strB;
                    str3 = str2;
                    i16 = 2;
                    break;
                case 7:
                    str = "phototake";
                    str6 = str;
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 8:
                    strB = "photoselect";
                    str2 = strB;
                    str3 = str2;
                    i16 = 2;
                    break;
                case 9:
                    strB = "photocancel";
                    i16 = 3;
                    str3 = strB;
                    break;
                case 10:
                    strB = "add";
                    i16 = 3;
                    str3 = strB;
                    break;
                case 11:
                    str = "addfile";
                    str6 = str;
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 12:
                    strB = "addbiz";
                    str2 = strB;
                    str3 = str2;
                    i16 = 2;
                    break;
                case 13:
                    strB = "addfinder";
                    i16 = 3;
                    str3 = strB;
                    break;
                case 14:
                    strB = "addcancel";
                    i16 = 4;
                    str3 = strB;
                    break;
                case 15:
                    strB = r0.b("\u95ee\u5143\u5b9d", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str2 = "askyuanbao";
                    str3 = str2;
                    i16 = 2;
                    break;
                case 16:
                    strB = r0.b("AI\u641c\u7d22", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str3 = str6;
                    i16 = 1;
                    break;
                case 17:
                    strB = r0.b("\u95eeAI", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str3 = str6;
                    i16 = 1;
                    break;
                case 18:
                    str6 = "gesture_back";
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 19:
                    str6 = "swipe_back";
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 20:
                    str6 = "upbutton_back";
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 21:
                    str6 = "h5_back";
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 22:
                    str6 = "cancle";
                    strB = str6;
                    str3 = str6;
                    i16 = 1;
                    break;
                case 23:
                    strB = r0.b("\u5927\u5bb6\u5728\u641c", ProtocolPackage.ServerEncoding);
                    o.f(strB, "encode(...)");
                    str3 = "hotsearch";
                    i16 = 3;
                    break;
                default:
                    strB = "";
                    i16 = 0;
                    str3 = strB;
                    break;
            }
            str5 = i16 + '|' + i16 + '|' + strB + "||||||" + str3 + '|';
        }
        r36[8] = str5;
        ?? ValueOf = this.f327385j;
        if (!(ValueOf.length() > 0)) {
            ValueOf = Integer.valueOf(o1.a(0));
        }
        r36[9] = ValueOf;
        r36[10] = Integer.valueOf(this.f327387l);
        r36[11] = Integer.valueOf(this.f327381f);
        r36[12] = Integer.valueOf(this.f327388m);
        r36[13] = r0.b(this.f327389n, ProtocolPackage.ServerEncoding);
        r36[14] = Long.valueOf(jCurrentTimeMillis);
        r36[15] = this.f327386k ? "1" : "0";
        String str7 = this.f327382g;
        r36[16] = r0.b(str7 != null ? str7 : "", ProtocolPackage.ServerEncoding);
        return new d(26897, n0.e0(c0.i(r36), ",", null, null, 0, null, null, 62, null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f327376a == cVar.f327376a && this.f327377b == cVar.f327377b && o.b(this.f327378c, cVar.f327378c) && o.b(this.f327379d, cVar.f327379d) && o.b(this.f327380e, cVar.f327380e) && this.f327381f == cVar.f327381f && o.b(this.f327382g, cVar.f327382g) && o.b(this.f327383h, cVar.f327383h) && o.b(this.f327384i, cVar.f327384i) && o.b(this.f327385j, cVar.f327385j) && this.f327386k == cVar.f327386k;
    }

    public int hashCode() {
        return (((((((((((((((((((this.f327376a.hashCode() * 31) + this.f327377b.hashCode()) * 31) + this.f327378c.hashCode()) * 31) + this.f327379d.hashCode()) * 31) + this.f327380e.hashCode()) * 31) + Integer.hashCode(this.f327381f)) * 31) + this.f327382g.hashCode()) * 31) + this.f327383h.hashCode()) * 31) + this.f327384i.hashCode()) * 31) + this.f327385j.hashCode()) * 31) + Boolean.hashCode(this.f327386k);
    }

    public String toString() {
        return "Report26897Item(actionId=" + this.f327376a + ", actionType=" + this.f327377b + ", sessionId=" + this.f327378c + ", searchId=" + this.f327379d + ", requestId=" + this.f327380e + ", bizType=" + this.f327381f + ", query=" + this.f327382g + ", docInfo=" + this.f327383h + ", itemInfo=" + this.f327384i + ", h5Version=" + this.f327385j + ", isCache=" + this.f327386k + ')';
    }
}
