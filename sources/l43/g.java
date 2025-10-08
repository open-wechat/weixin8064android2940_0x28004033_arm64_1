package l43;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // l43.m
    public n y0(Context context, p apiCenter, t type) {
        w wVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 1) {
            ArrayList arrayList = new ArrayList();
            p43.n nVar = new p43.n(apiCenter);
            arrayList.add(nVar);
            apiCenter.d(p43.j.class, nVar);
            p43.i iVar = new p43.i(apiCenter);
            arrayList.add(iVar);
            apiCenter.d(p43.b.class, iVar);
            b53.g gVar = new b53.g(apiCenter);
            arrayList.add(gVar);
            apiCenter.d(b53.b.class, gVar);
            wVar = new w(apiCenter, arrayList);
        } else {
            if (iOrdinal != 2) {
                return new h(apiCenter);
            }
            ArrayList arrayList2 = new ArrayList();
            c53.s sVar = new c53.s(apiCenter);
            arrayList2.add(sVar);
            apiCenter.d(c53.m.class, sVar);
            c53.l lVar = new c53.l(apiCenter);
            arrayList2.add(lVar);
            apiCenter.d(c53.e.class, lVar);
            c53.d dVar = new c53.d(apiCenter);
            arrayList2.add(dVar);
            apiCenter.d(n43.h.class, dVar);
            wVar = new w(apiCenter, arrayList2);
        }
        return wVar;
    }
}
