package o35;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import g4.w1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes12.dex */
public abstract class x {

    /* renamed from: a */
    public static final oh5.g f316447a = oh5.h.a(s.f316426d);

    public static final w2 a(RecyclerView recyclerView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        Field declaredField = RecyclerView.class.getDeclaredField("e");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(recyclerView);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Recycler");
        return (w2) obj;
    }

    public static final ArrayList b(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        ArrayList arrayList = new ArrayList();
        w1 w1Var = new w1(recyclerView);
        while (w1Var.hasNext()) {
            h3 h3VarL0 = recyclerView.l0((View) w1Var.next());
            if (h3VarL0 != null) {
                arrayList.add(h3VarL0);
            }
        }
        return arrayList;
    }

    public static final void c(RecyclerView recyclerView, b observer) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(observer, "observer");
        c2 adapter = recyclerView.getAdapter();
        if (adapter != null && !kotlin.jvm.internal.o.b(observer.f316376a, adapter)) {
            observer.a(adapter);
            observer.f316376a = adapter;
        }
        w2 w2VarA = a(recyclerView);
        a aVar = new a(observer, recyclerView);
        Field declaredField = w2.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(w2VarA, aVar);
    }

    public static r d(RecyclerView recyclerView, int i16, int i17, boolean z16, b0 b0Var, q3 q3Var, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        if ((i18 & 8) != 0) {
            b0Var = new b0();
        }
        b0 viewPool = b0Var;
        if ((i18 & 16) != 0) {
            q3Var = new q3("AsyncBindViewHandler");
            q3Var.setLogging(false);
        }
        q3 asyncHandler = q3Var;
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(viewPool, "viewPool");
        kotlin.jvm.internal.o.g(asyncHandler, "asyncHandler");
        m2.j("DynamicViewCacheEx", "supportAsyncBindView", null);
        r rVar = new r(recyclerView, i16, i17, z17, viewPool, asyncHandler);
        recyclerView.setViewCacheExtension(rVar);
        return rVar;
    }

    public static boolean e(RecyclerView recyclerView, List viewTypeCount, b0 b0Var, q3 q3Var, int i16, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if ((i16 & 2) != 0) {
            b0Var = new b0();
        }
        b0 viewPool = b0Var;
        if ((i16 & 4) != 0) {
            q3Var = (q3) ((oh5.n) f316447a).getValue();
        }
        q3 asyncHandler = q3Var;
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(viewTypeCount, "viewTypeCount");
        kotlin.jvm.internal.o.g(viewPool, "viewPool");
        kotlin.jvm.internal.o.g(asyncHandler, "asyncHandler");
        recyclerView.setRecycledViewPool(viewPool);
        h0 h0Var = new h0();
        c0 c0Var = new c0();
        recyclerView.post(new u(recyclerView, c0Var, h0Var, asyncHandler));
        c(recyclerView, new w(h0Var, asyncHandler, viewTypeCount, c0Var, viewPool, recyclerView));
        return true;
    }
}
