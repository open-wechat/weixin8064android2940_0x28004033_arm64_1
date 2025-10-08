package a25;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import b25.l0;
import java.util.ArrayList;
import l43.t;
import l43.w;

/* loaded from: classes3.dex */
public final class c extends l43.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // l43.m
    public l43.n y0(Context context, l43.p apiCenter, t type) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        kotlin.jvm.internal.o.g(type, "type");
        if (b.f813a[type.ordinal()] != 1) {
            return new l43.h(apiCenter);
        }
        ArrayList arrayList = new ArrayList();
        s43.g gVar = new s43.g(apiCenter);
        arrayList.add(gVar);
        apiCenter.d(s43.c.class, gVar);
        b25.t tVar = new b25.t(apiCenter);
        arrayList.add(tVar);
        apiCenter.d(s43.a.class, tVar);
        l0 l0Var = new l0(apiCenter);
        arrayList.add(l0Var);
        apiCenter.d(n.class, l0Var);
        return new w(apiCenter, arrayList);
    }
}
