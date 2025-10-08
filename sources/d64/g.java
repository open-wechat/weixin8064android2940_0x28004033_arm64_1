package d64;

import e64.g2;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16) {
        super(1);
        this.f208432d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((g2) obj).f219105d.f219025q == this.f208432d);
    }
}
