package cm3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public i f25253d;

    /* renamed from: e, reason: collision with root package name */
    public String f25254e;

    /* renamed from: f, reason: collision with root package name */
    public long f25255f;

    public a(i iVar, String str, long j16, int i16, kotlin.jvm.internal.i iVar2) {
        iVar = (i16 & 1) != 0 ? null : iVar;
        str = (i16 & 2) != 0 ? null : str;
        j16 = (i16 & 4) != 0 ? 0L : j16;
        this.f25253d = iVar;
        this.f25254e = str;
        this.f25255f = j16;
    }

    public final a a(String json) {
        o.g(json, "json");
        a aVar = new a(null, null, 0L, 7, null);
        lf0.g gVar = new lf0.g(json);
        try {
            k kVar = l.E;
            String string = gVar.getString("info");
            o.f(string, "getString(...)");
            aVar.f25253d = kVar.f(string);
            aVar.f25254e = gVar.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            aVar.f25255f = gVar.getLong("order");
        } catch (Exception e16) {
            m2.e("MicroMsg.ExclusiveInfo", "ExclusiveInfo fromJson fail:" + e16, null);
        }
        return aVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        a other = (a) obj;
        o.g(other, "other");
        return o.j(this.f25255f, other.f25255f);
    }
}
