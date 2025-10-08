package af1;

import android.util.Size;
import oh5.f0;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Size f2849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f2850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, Size size, s sVar) {
        super(1);
        this.f2848d = z16;
        this.f2849e = size;
        this.f2850f = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue() && this.f2848d) {
            Size size = s.G;
            Size size2 = this.f2849e;
            if (!kotlin.jvm.internal.o.b(size, size2)) {
                this.f2850f.p(size2);
            }
        }
        return f0.f319900a;
    }
}
