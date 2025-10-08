package oj5;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import ji5.k;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;
import ph5.x0;

/* loaded from: classes10.dex */
public final class a {
    public a(i iVar) {
    }

    public final b a(InputStream stream) {
        o.g(stream, "stream");
        DataInputStream dataInputStream = new DataInputStream(stream);
        k kVar = new k(1, dataInputStream.readInt());
        ArrayList arrayList = new ArrayList(d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            ((x0) it).b();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrP0 = n0.P0(arrayList);
        return new b(Arrays.copyOf(iArrP0, iArrP0.length));
    }
}
