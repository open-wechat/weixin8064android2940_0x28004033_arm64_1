package ek0;

import android.graphics.RectF;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lf0.g;
import ue.f;

/* loaded from: classes8.dex */
public final class b extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f221831a;

    /* renamed from: b, reason: collision with root package name */
    public final long f221832b;

    /* renamed from: c, reason: collision with root package name */
    public final String f221833c;

    /* renamed from: d, reason: collision with root package name */
    public final long f221834d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f221835e;

    /* renamed from: f, reason: collision with root package name */
    public final long f221836f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f221837g;

    /* renamed from: h, reason: collision with root package name */
    public final String f221838h;

    /* renamed from: i, reason: collision with root package name */
    public final String f221839i;

    /* renamed from: j, reason: collision with root package name */
    public final int f221840j;

    /* renamed from: k, reason: collision with root package name */
    public final String f221841k;

    /* renamed from: l, reason: collision with root package name */
    public final String f221842l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String id6, long j16, String emojiKey, long j17, RectF frame, long j18, boolean z16, String fromUserName, String toUserName, int i16, String content, String ext) {
        super(id6, frame, j16);
        o.g(id6, "id");
        o.g(emojiKey, "emojiKey");
        o.g(frame, "frame");
        o.g(fromUserName, "fromUserName");
        o.g(toUserName, "toUserName");
        o.g(content, "content");
        o.g(ext, "ext");
        this.f221831a = id6;
        this.f221832b = j16;
        this.f221833c = emojiKey;
        this.f221834d = j17;
        this.f221835e = frame;
        this.f221836f = j18;
        this.f221837g = z16;
        this.f221838h = fromUserName;
        this.f221839i = toUserName;
        this.f221840j = i16;
        this.f221841k = content;
        this.f221842l = ext;
    }

    public final String a(int i16, String session) {
        o.g(session, "session");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap(16);
        map.put("msgId", Long.valueOf(this.f221836f));
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i16));
        map.put("msgMeta", b());
        map.put("sentTime", Long.valueOf(jCurrentTimeMillis));
        HashMap map2 = new HashMap(3);
        map2.put("sessionID", session);
        map2.put("toChatName", this.f221839i);
        map2.put("messageTimestamp", Long.valueOf(jCurrentTimeMillis));
        map.put("reportInfo", map2);
        f.d(map);
        String string = new g(map).toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final Map b() {
        HashMap map = new HashMap(12);
        map.put("msgId", Long.valueOf(this.f221836f));
        map.put("ID", this.f221831a);
        map.put("isFrom", Boolean.valueOf(this.f221837g));
        map.put("msgType", Long.valueOf(this.f221834d));
        map.put("content", this.f221841k);
        map.put("emojiKey", this.f221833c);
        map.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.f221832b));
        map.put("fromUserName", this.f221838h);
        map.put("toUserName", this.f221839i);
        map.put("emojiConfigVersion", Integer.valueOf(this.f221840j));
        map.put("ext", this.f221842l);
        RectF frame = this.f221835e;
        o.g(frame, "frame");
        HashMap map2 = new HashMap();
        kk0.a aVar = kk0.a.f290827a;
        map2.put("x", Float.valueOf(aVar.a(frame.left)));
        map2.put("y", Float.valueOf(aVar.a(frame.top)));
        map2.put("w", Float.valueOf(aVar.a(frame.width())));
        map2.put("h", Float.valueOf(aVar.a(frame.height())));
        map.put("frame", map2);
        return map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f221831a, bVar.f221831a) && this.f221832b == bVar.f221832b && o.b(this.f221833c, bVar.f221833c) && this.f221834d == bVar.f221834d && o.b(this.f221835e, bVar.f221835e) && this.f221836f == bVar.f221836f && this.f221837g == bVar.f221837g && o.b(this.f221838h, bVar.f221838h) && o.b(this.f221839i, bVar.f221839i) && this.f221840j == bVar.f221840j && o.b(this.f221841k, bVar.f221841k) && o.b(this.f221842l, bVar.f221842l);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.f221831a.hashCode() * 31) + Long.hashCode(this.f221832b)) * 31) + this.f221833c.hashCode()) * 31) + Long.hashCode(this.f221834d)) * 31) + this.f221835e.hashCode()) * 31) + Long.hashCode(this.f221836f)) * 31) + Boolean.hashCode(this.f221837g)) * 31) + this.f221838h.hashCode()) * 31) + this.f221839i.hashCode()) * 31) + Integer.hashCode(this.f221840j)) * 31) + this.f221841k.hashCode()) * 31) + this.f221842l.hashCode();
    }

    public String toString() {
        return "MEMeta(id=" + this.f221831a + ", timestamp=" + this.f221832b + ", emojiKey=" + this.f221833c + ", msgType=" + this.f221834d + ", frame=" + this.f221835e + ", msgId=" + this.f221836f + ", isFrom=" + this.f221837g + ", fromUserName=" + this.f221838h + ", toUserName=" + this.f221839i + ", emojiConfigVersion=" + this.f221840j + ", content=" + this.f221841k + ", ext=" + this.f221842l + ')';
    }
}
