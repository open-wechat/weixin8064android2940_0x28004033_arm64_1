package s65;

import android.os.Handler;
import android.os.Looper;
import android.util.Printer;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes14.dex */
public abstract class a1 {

    /* renamed from: a */
    public static final Handler f352334a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public static final HashMap f352335b = new HashMap();

    /* renamed from: c */
    public static final HashMap f352336c = new HashMap();

    public static final void a(int i16, b1 b1Var) {
        boolean z16 = b1Var.f352351b;
        HashMap map = f352336c;
        HashMap map2 = f352335b;
        HashMap map3 = z16 ? map : map2;
        if (map3.containsKey(Integer.valueOf(i16))) {
            return;
        }
        map3.put(Integer.valueOf(i16), b1Var);
        s0 s0Var = new s0(b1Var);
        View view = b1Var.f352350a;
        if (view.getTag(R.id.dkk) != null) {
            Object tag = view.getTag(R.id.dkk);
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.view.View.OnAttachStateChangeListener");
            view.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) tag);
        }
        view.setTag(R.id.dkk, s0Var);
        view.addOnAttachStateChangeListener(s0Var);
        b1Var.f352353d = s0Var;
        r0 r0Var = r0.f352606a;
        r0.f352609d = map2.size();
        r0.f352610e = map.size();
    }

    public static final b1 b(View view) {
        return (b1) f352335b.get(Integer.valueOf(view.hashCode()));
    }

    public static final b1 c(View view) {
        return (b1) f352336c.get(Integer.valueOf(view.hashCode()));
    }

    public static final b1 d(int i16) {
        HashMap map = f352335b;
        b1 b1Var = (b1) map.get(Integer.valueOf(i16));
        if (b1Var != null) {
            b1Var.f352352c = -1L;
            b1Var.f352353d = null;
            b1Var.f352359j = true;
        }
        HashMap map2 = f352336c;
        b1 b1Var2 = (b1) map2.get(Integer.valueOf(i16));
        if (b1Var2 != null) {
            b1Var2.f352352c = -1L;
            b1Var2.f352353d = null;
            b1Var2.f352359j = true;
        }
        r0 r0Var = r0.f352606a;
        r0.f352609d = map.size();
        r0.f352610e = map2.size();
        return b1Var;
    }

    public static final Printer e(Looper looper) {
        kotlin.jvm.internal.o.g(looper, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Field declaredField = Looper.class.getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(looper);
            if (obj instanceof Printer) {
                return (Printer) obj;
            }
            return null;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
            return null;
        }
    }

    public static final void f(di5.a call) {
        kotlin.jvm.internal.o.g(call, "call");
        long id6 = Thread.currentThread().getId();
        Handler handler = f352334a;
        if (id6 == handler.getLooper().getThread().getId()) {
            call.invoke();
        } else {
            handler.post(new t0(call));
        }
    }

    public static final void g(RecyclerView recyclerView, m0 m0Var) {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        f(new w0(m0Var, recyclerView));
    }

    public static final void h(View view, n0 n0Var) {
        kotlin.jvm.internal.o.g(view, "<this>");
        f(new x0(n0Var, view));
    }

    public static final void i(View view, n0 n0Var) {
        kotlin.jvm.internal.o.g(view, "<this>");
        f(new z0(n0Var, view));
    }
}
