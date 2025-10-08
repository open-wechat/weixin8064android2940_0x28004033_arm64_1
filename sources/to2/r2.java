package to2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.wa5;

/* loaded from: classes2.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final wa5 f366347a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f366348b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f366349c;

    /* renamed from: d, reason: collision with root package name */
    public long f366350d;

    /* renamed from: e, reason: collision with root package name */
    public ra f366351e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f366352f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f366353g;

    /* renamed from: h, reason: collision with root package name */
    public long f366354h;

    /* renamed from: i, reason: collision with root package name */
    public ra f366355i;

    /* renamed from: j, reason: collision with root package name */
    public int f366356j;

    /* renamed from: k, reason: collision with root package name */
    public long f366357k;

    public r2(wa5 session, int i16, kotlin.jvm.internal.i iVar) {
        session = (i16 & 1) != 0 ? new wa5() : session;
        kotlin.jvm.internal.o.g(session, "session");
        this.f366347a = session;
    }

    public String toString() {
        StringBuilder sb6;
        if (this.f366353g) {
            sb6 = new StringBuilder();
            sb6.append("left exposed time=" + this.f366354h + " isExp=" + this.f366352f + " count=" + this.f366356j + ' ' + this.f366355i);
        } else {
            sb6 = null;
        }
        if (this.f366349c) {
            if (sb6 == null) {
                sb6 = new StringBuilder();
            }
            sb6.append("right exposed time=" + this.f366350d + " isExp=" + this.f366348b + ' ' + this.f366351e);
        }
        String string = sb6 != null ? sb6.toString() : null;
        return string == null ? "" : string;
    }
}
