package ic2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.sdk.platformtools.m2;
import ec2.q;
import ec2.r;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class b implements x {

    /* renamed from: d */
    public final /* synthetic */ h f269252d;

    public b(h hVar) {
        this.f269252d = hVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        h hVar = this.f269252d;
        int i17 = hVar.f269264q;
        ArrayList arrayList = hVar.f269262o;
        arrayList.size();
        hVar.a();
        if (hVar.f269264q < arrayList.size() && i16 < arrayList.size()) {
            r.f220444a.a(5, ((fc2.a) arrayList.get(i16)).f227710d.f260519b.f410319e, ((fc2.a) arrayList.get(hVar.f269264q)).f227710d.f260519b.f410319e);
        }
        fy fyVar = (fy) hVar.f269258h;
        fyVar.getClass();
        q qVarV1 = fyVar.v1();
        int size = (qVarV1.f220431c.size() * 10000) + i16;
        m2.j("MultiStreamWidget", "notifySelected position: " + i16 + " pos: " + size, null);
        MultiStreamRecyclerView multiStreamRecyclerView = qVarV1.f220430b;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(size));
        Collections.reverse(arrayList2);
        ie0.a.d(multiStreamRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/multistream/FinderLiveMultiStreamWidget", "notifySelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        multiStreamRecyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(multiStreamRecyclerView, "com/tencent/mm/plugin/finder/live/multistream/FinderLiveMultiStreamWidget", "notifySelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        qVarV1.f220443o = true;
    }
}
