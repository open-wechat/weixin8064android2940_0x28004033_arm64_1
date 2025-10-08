package pz2;

import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f331928d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331928d;
        return Integer.valueOf(jVar.getIntent().getIntExtra("Select_Conv_Type", jVar.f331930d));
    }
}
