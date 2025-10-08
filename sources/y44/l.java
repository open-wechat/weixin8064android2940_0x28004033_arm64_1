package y44;

import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f429760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(0);
        this.f429760d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f429760d.getIntent().getIntExtra("reportEnterScene", 0));
    }
}
