package ob;

import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f317620a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final f f317621b;

    /* renamed from: c, reason: collision with root package name */
    public c[] f317622c;

    /* renamed from: d, reason: collision with root package name */
    public Set f317623d;

    public e(f fVar) {
        this.f317621b = fVar;
    }

    public void a(float f16) {
        ArrayList arrayList = this.f317620a;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            d dVar = (d) arrayList.get(i16);
            if (f16 == 1.0f) {
                dVar.f317605c = dVar.f317606d;
                dVar.f317617o = 0.0f;
                dVar.f317618p = 0.0f;
            }
            float f17 = dVar.f317604b.f317626c;
            float fAbs = ((Math.abs(dVar.f317609g - dVar.f317608f) * f17) * f16) / f17;
            int i17 = (int) fAbs;
            float f18 = dVar.f317618p * (1.0f - f16);
            int i18 = dVar.f317619q;
            dVar.f317611i = ((fAbs - i17) * f17 * i18) + f18;
            dVar.f317610h = dVar.f317608f + (i17 * i18);
            dVar.f317612j = f17;
            float f19 = dVar.f317613k;
            dVar.f317614l = f19 + ((dVar.f317615m - f19) * f16);
        }
    }
}
