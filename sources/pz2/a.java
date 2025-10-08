package pz2;

import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f331920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j jVar) {
        super(0);
        this.f331920d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f331920d.getIntent().getStringExtra("always_select_contact");
    }
}
