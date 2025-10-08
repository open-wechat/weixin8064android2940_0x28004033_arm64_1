package li5;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki5.d f298323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ki5.d dVar) {
        super(1);
        this.f298323d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(o.b((ki5.d) obj, this.f298323d));
    }
}
