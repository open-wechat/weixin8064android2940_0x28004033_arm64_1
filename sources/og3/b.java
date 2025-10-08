package og3;

import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f319479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f319479d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f319479d.getIntent().getStringExtra("Contact_User");
    }
}
