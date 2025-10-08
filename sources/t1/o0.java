package t1;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f360169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var) {
        super(0);
        this.f360169d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k1.i iVar = this.f360169d.f360186d;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                n0 n0Var = (n0) objArr[i17];
                HashSet hashSet = n0Var.f360166c;
                if (!hashSet.isEmpty()) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        n0Var.f360164a.invoke(it.next());
                    }
                    hashSet.clear();
                }
                i17++;
            } while (i17 < i16);
        }
        return oh5.f0.f319900a;
    }
}
