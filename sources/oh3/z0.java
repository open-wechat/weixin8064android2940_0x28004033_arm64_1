package oh3;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import dl.ba;
import vz1.g4;

/* loaded from: classes7.dex */
public abstract class z0 {
    public static vz1.d2 a(long j16) {
        return ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16);
    }

    public static String b(rh3.b bVar) {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 2;
        baVar.f212395f = bVar.f345980a;
        favoriteOperationEvent.e();
        return favoriteOperationEvent.f51592h.f212474c;
    }
}
