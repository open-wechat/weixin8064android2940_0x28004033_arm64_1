package nt2;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f314621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(0);
        this.f314621d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f314621d.getIntent().getIntExtra("MediaTabInitTabSelectIndex", 0));
    }
}
