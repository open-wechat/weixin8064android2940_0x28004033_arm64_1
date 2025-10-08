package q2;

import java.util.Comparator;

/* loaded from: classes12.dex */
public final /* synthetic */ class w$$a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        float f16 = wVar.K;
        float f17 = wVar2.K;
        return (f16 > f17 ? 1 : (f16 == f17 ? 0 : -1)) == 0 ? kotlin.jvm.internal.o.i(wVar.B, wVar2.B) : Float.compare(f16, f17);
    }
}
