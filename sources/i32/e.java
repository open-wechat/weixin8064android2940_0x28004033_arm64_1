package i32;

import android.util.SparseArray;
import g32.s2;
import kotlin.jvm.internal.o;
import sf2.g1;

/* loaded from: classes2.dex */
public final class e implements k {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f266594a = new SparseArray();

    @Override // i32.k
    public boolean a(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        g1 g1Var = (g1) this.f266594a.get(i16);
        if (g1Var != null) {
            loadedInfo.f101927e.add(0, g1Var);
        }
        return false;
    }

    @Override // i32.k
    public boolean b(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean c(s2 resp, int i16, int i17) {
        o.g(resp, "resp");
        return false;
    }
}
