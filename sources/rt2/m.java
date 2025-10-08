package rt2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* loaded from: classes10.dex */
public final class m implements gt2.p {

    /* renamed from: a */
    public final /* synthetic */ o f349481a;

    public m(o oVar) {
        this.f349481a = oVar;
    }

    @Override // gt2.p
    public void a(List deleted, boolean z16) {
        boolean z17;
        Set setB0;
        List list;
        List list2;
        kotlin.jvm.internal.o.g(deleted, "deleted");
        o oVar = this.f349481a;
        Activity context = oVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p0) zVar.a((AppCompatActivity) context).a(p0.class)).f349512g.B = deleted.size();
        oVar.getClass();
        Set setV0 = ph5.n0.V0(deleted);
        if (deleted.isEmpty()) {
            return;
        }
        di5.a aVar = oVar.f349496g;
        qt2.a aVar2 = aVar != null ? (qt2.a) aVar.invoke() : null;
        String str = oVar.f349495f;
        if (aVar2 == null) {
            m2.j(str, "removeDeleted: failed", null);
            return;
        }
        if (!z16) {
            m2.j(str, "removeDeleted: skip refreshUI", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) oVar.f349500n;
        ListIterator listIterator = arrayList.listIterator();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        while (true) {
            z17 = true;
            if (!listIterator.hasNext()) {
                break;
            }
            ht2.b bVar = (ht2.b) listIterator.next();
            boolean zRemoveAll = kotlin.jvm.internal.m0.a(bVar.f264804b).removeAll(setV0);
            if (kotlin.jvm.internal.o.b(bVar.f264803a, oVar.M3())) {
                ht2.b bVar2 = oVar.f349502p;
                if (kotlin.jvm.internal.o.b(bVar.f264805c, bVar2 != null ? bVar2.f264805c : null) && zRemoveAll) {
                    c0Var.f292771d = true;
                    ht2.b bVar3 = oVar.f349502p;
                    if (bVar3 != null && (list2 = bVar3.f264804b) != null) {
                        list2.size();
                    }
                }
            }
            if (bVar.f264804b.isEmpty() && arrayList.size() > 1) {
                listIterator.remove();
            }
        }
        ArrayList arrayList2 = aVar2.f339701g;
        kotlin.jvm.internal.o.f(arrayList2, "getSelectedMediaItems(...)");
        Set setB02 = ph5.n0.b0(arrayList2, setV0);
        ht2.b bVar4 = oVar.f349502p;
        boolean z18 = (bVar4 != null && (list = bVar4.f264804b) != null && list.isEmpty()) && (arrayList.isEmpty() ^ true);
        if (z18 || (!c0Var.f292771d && !(!setB02.isEmpty()))) {
            z17 = false;
        }
        if (z17) {
            ArrayList arrayList3 = aVar2.f339700f;
            kotlin.jvm.internal.o.f(arrayList3, "getAllMediaItems(...)");
            setB0 = ph5.n0.b0(arrayList3, setV0);
        } else {
            setB0 = ph5.r0.f327433d;
        }
        m2.j(str, "removeDeleted: " + setB02.size() + ", " + setB0.size() + ", " + Thread.currentThread().getName() + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
        ft2.p0.m().c(new n(oVar, setB02, z18, z17, setB0, c0Var));
    }
}
