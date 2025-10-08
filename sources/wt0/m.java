package wt0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.lang.ref.Reference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class m extends rj.l {

    /* renamed from: k */
    public final Map f417034k;

    /* renamed from: l */
    public final /* synthetic */ n f417035l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, int i16) {
        super(i16);
        this.f417035l = nVar;
        this.f417034k = new ConcurrentHashMap();
    }

    @Override // rj.l, rj.j
    public void clear() {
        try {
            super.clear();
        } catch (IllegalStateException e16) {
            m2.n("LRUMap", e16, "clear", new Object[0]);
        }
        ((ConcurrentHashMap) this.f417034k).clear();
    }

    @Override // rj.l, rj.j
    public void e(rj.g gVar) {
        clear();
        ((ConcurrentHashMap) this.f417034k).clear();
    }

    @Override // rj.l, com.tencent.mm.sdk.platformtools.u2
    public int g(Object obj, Object obj2) {
        Reference reference = (Reference) obj2;
        int iA = 0;
        if (reference == null) {
            return 0;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f417034k;
        Integer num = (Integer) concurrentHashMap.get(reference);
        if (num != null && num.intValue() >= 0) {
            return num.intValue();
        }
        Bitmap bitmap = (Bitmap) reference.get();
        if (bitmap != null && !bitmap.isRecycled()) {
            iA = x3.a.a(bitmap);
        }
        concurrentHashMap.put(reference, Integer.valueOf(iA));
        return iA;
    }

    @Override // rj.l, com.tencent.mm.sdk.platformtools.u2
    public void o(boolean z16, Object obj, Object obj2, Object obj3) {
        Object obj4 = (String) obj;
        Reference reference = (Reference) obj2;
        Reference reference2 = (Reference) obj3;
        n nVar = this.f417035l;
        int size = ((u2) nVar.f417036a).size() / 10;
        int iQ = ((u2) nVar.f417036a).q() / 10;
        if (reference != null) {
            reference.get();
        }
        if (reference2 != null) {
            reference2.get();
        }
        super.o(z16, obj4, reference, reference2);
        Bitmap bitmap = reference == null ? null : (Bitmap) reference.get();
        if (bitmap != (reference2 != null ? (Bitmap) reference2.get() : null) && bitmap != null) {
            bitmap.isRecycled();
        }
        ((ConcurrentHashMap) this.f417034k).remove(reference);
    }
}
