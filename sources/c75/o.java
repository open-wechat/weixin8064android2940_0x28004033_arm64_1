package c75;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class o {
    public static final void a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            long jA = fp.d.a();
            jVar.f20383c = jA;
            jVar.f20384d = jA - jVar.f20382b;
            m2.j("MicroMsg.ExposeTimeRecordListener", "updateTimeRecord: " + jVar, null);
        }
    }

    public static final void b(RecyclerView recyclerView, p pVar, di5.l canStartExpose) {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(canStartExpose, "canStartExpose");
        s65.a1.g(recyclerView, new l(pVar, canStartExpose));
        s65.a1.h(recyclerView, new m(recyclerView));
    }

    public static final void c(View view, v vVar) {
        kotlin.jvm.internal.o.g(view, "<this>");
        s65.a1.h(view, vVar != null ? new n(vVar) : null);
    }
}
