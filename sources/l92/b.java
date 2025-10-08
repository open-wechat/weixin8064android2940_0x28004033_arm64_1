package l92;

import android.graphics.Rect;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f296808a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f296809b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f296810c;

    /* renamed from: d, reason: collision with root package name */
    public final int f296811d;

    /* renamed from: e, reason: collision with root package name */
    public final int f296812e;

    /* renamed from: f, reason: collision with root package name */
    public final int f296813f;

    /* renamed from: g, reason: collision with root package name */
    public final int f296814g;

    /* renamed from: h, reason: collision with root package name */
    public final float f296815h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f296816i;

    public b(LinkedHashMap micViewRect, LinkedHashMap micLayoutInfo, Rect viewRootRect, int i16, int i17, int i18, int i19, float f16, LinkedList micCoverDataList) {
        o.g(micViewRect, "micViewRect");
        o.g(micLayoutInfo, "micLayoutInfo");
        o.g(viewRootRect, "viewRootRect");
        o.g(micCoverDataList, "micCoverDataList");
        this.f296808a = micViewRect;
        this.f296809b = micLayoutInfo;
        this.f296810c = viewRootRect;
        this.f296811d = i16;
        this.f296812e = i17;
        this.f296813f = i18;
        this.f296814g = i19;
        this.f296815h = f16;
        this.f296816i = micCoverDataList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f296808a, bVar.f296808a) && o.b(this.f296809b, bVar.f296809b) && o.b(this.f296810c, bVar.f296810c) && this.f296811d == bVar.f296811d && this.f296812e == bVar.f296812e && this.f296813f == bVar.f296813f && this.f296814g == bVar.f296814g && Float.compare(this.f296815h, bVar.f296815h) == 0 && o.b(this.f296816i, bVar.f296816i);
    }

    public int hashCode() {
        return (((((((((((((((this.f296808a.hashCode() * 31) + this.f296809b.hashCode()) * 31) + this.f296810c.hashCode()) * 31) + Integer.hashCode(this.f296811d)) * 31) + Integer.hashCode(this.f296812e)) * 31) + Integer.hashCode(this.f296813f)) * 31) + Integer.hashCode(this.f296814g)) * 31) + Float.hashCode(this.f296815h)) * 31) + this.f296816i.hashCode();
    }

    public String toString() {
        return "FinderLiveMicInfoData(micViewRect=" + this.f296808a + ", micLayoutInfo=" + this.f296809b + ", viewRootRect=" + this.f296810c + ", mode=" + this.f296811d + ", voiceMode=" + this.f296812e + ", liveMode=" + this.f296813f + ", liveSubMode=" + this.f296814g + ", anchorVideoRate=" + this.f296815h + ", micCoverDataList=" + this.f296816i + ')';
    }
}
