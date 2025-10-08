package q23;

import com.tencent.mm.plugin.magicbrush.i4;
import com.tencent.mm.plugin.magicbrush.l6;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b1 b1Var) {
        super(0);
        this.f332580d = b1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedListAa = ((l6) ((i4) bv4.n0.c(i4.class))).aa(this.f332580d.A, "magicbrush");
        int iC = ph5.b1.c(ph5.d0.q(linkedListAa, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj : linkedListAa) {
            linkedHashMap.put((String) obj, obj);
        }
        return linkedHashMap;
    }
}
