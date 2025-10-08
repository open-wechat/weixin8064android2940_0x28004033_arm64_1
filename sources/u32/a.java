package u32;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final oh5.l a(float f16, float f17) {
        Object obj;
        Integer numValueOf = Integer.valueOf(R.dimen.f36482c2);
        Integer numValueOf2 = Integer.valueOf(R.dimen.f36546dr);
        if (f16 <= 0.0f || f17 <= 0.0f) {
            a aVar = b.f369284g;
            return new oh5.l(numValueOf2, numValueOf);
        }
        float f18 = f16 / f17;
        Object[] array = b.f369286i.toArray(new b[0]);
        if (array.length == 0) {
            obj = null;
        } else {
            Object obj2 = array[0];
            int length = array.length - 1;
            if (length != 0) {
                float fAbs = Math.abs(f18 - ((b) obj2).f369287d);
                ph5.x0 it = new ji5.k(1, length).iterator();
                while (((ji5.j) it).f280347f) {
                    Object obj3 = array[it.b()];
                    float fAbs2 = Math.abs(f18 - ((b) obj3).f369287d);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        obj2 = obj3;
                        fAbs = fAbs2;
                    }
                }
            }
            obj = obj2;
        }
        b bVar = (b) obj;
        if (bVar != null) {
            return new oh5.l(Integer.valueOf(bVar.f369288e), Integer.valueOf(bVar.f369289f));
        }
        a aVar2 = b.f369284g;
        return new oh5.l(numValueOf2, numValueOf);
    }
}
