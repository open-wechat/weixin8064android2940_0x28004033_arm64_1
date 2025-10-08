package li4;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f298307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f298307d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f298307d.getIntent(), "FTS_GLOBAL_TEACH_SETTING_DELEGATE");
        return new WeakReference(objA instanceof d ? (d) objA : null);
    }
}
