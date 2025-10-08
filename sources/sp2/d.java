package sp2;

import kotlin.jvm.internal.q;
import oh5.l;

/* loaded from: classes5.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f357876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f357877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f357878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, int i16, l lVar) {
        super(0);
        this.f357876d = str;
        this.f357877e = i16;
        this.f357878f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("uri:");
        sb6.append(this.f357876d);
        sb6.append(",errCode:");
        sb6.append(this.f357877e);
        sb6.append(",size:");
        b bVar = (b) this.f357878f.f319908e;
        sb6.append(bVar != null ? Integer.valueOf(bVar.f357871a) : null);
        return sb6.toString();
    }
}
