package th1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends h0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // th1.h0
    public Object I3(Continuation continuation) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        Collection<p3> collectionA = hh1.i.f261624a.a();
        if (this.f364477h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            hh1.g gVar = new hh1.g();
            gVar.c(0L, jCurrentTimeMillis);
            arrayList = new ArrayList(((ArrayList) collectionA).size());
            for (p3 p3Var : collectionA) {
                String strL1 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
                long jLongValue = ((Number) gVar.b(strL1, 0L, jCurrentTimeMillis).f319915d).longValue();
                String strL12 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL12, "getUsername(...)");
                arrayList.add(new z(strL12, p3Var.F0(), jLongValue));
            }
            m2.j(d05.o.TAG, "Estimate size completed, listSize=" + arrayList.size() + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } else {
            arrayList = new ArrayList(((ArrayList) collectionA).size());
            for (p3 p3Var2 : collectionA) {
                String strL13 = p3Var2.l1();
                kotlin.jvm.internal.o.f(strL13, "getUsername(...)");
                arrayList.add(new z(strL13, p3Var2.F0(), 0L));
            }
        }
        return arrayList;
    }
}
