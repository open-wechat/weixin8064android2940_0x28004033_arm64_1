package sp0;

import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Segment f357844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f357845e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Segment segment, r rVar) {
        super(0);
        this.f357844d = segment;
        this.f357845e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        Segment segment = this.f357844d;
        if (segment instanceof WhenWhereSegment) {
            kq0.b bVar = kq0.b.f293544e;
            xo0.c cVar = xo0.c.f425693d;
            this.f357845e.f4((WhenWhereSegment) segment, bVar, cVar);
        }
        return f0.f319900a;
    }
}
