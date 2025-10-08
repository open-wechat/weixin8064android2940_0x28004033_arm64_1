package mi2;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f305468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f305469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, String str) {
        super(0);
        this.f305468d = fVar;
        this.f305469e = str;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f305468d;
        li2.d dVar = fVar.f305476g;
        if (dVar != null) {
            dVar.e();
        }
        String str = this.f305469e;
        if (str.length() == 0) {
            fVar.f305477h.clear();
        }
        fVar.f305472c = str;
        f.a(fVar);
        return f0.f319900a;
    }
}
