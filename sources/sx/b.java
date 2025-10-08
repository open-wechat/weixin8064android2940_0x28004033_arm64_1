package sx;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.q;
import ph5.b1;

/* loaded from: classes8.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f359439d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p[] pVarArr = {new h(), new g(), new i()};
        int iC = b1.c(3);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (int i16 = 0; i16 < 3; i16++) {
            p pVar = pVarArr[i16];
            linkedHashMap.put(Integer.valueOf(pVar.a().ordinal()), pVar);
        }
        return linkedHashMap;
    }
}
