package cp2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import tw4.u7;
import wq4.n62;
import wq4.o00;
import zd2.v0;

/* loaded from: classes3.dex */
public final class z implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f205205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f205206b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f205207c;

    public z(k0 k0Var, int i16, ViewGroup viewGroup) {
        this.f205205a = k0Var;
        this.f205206b = i16;
        this.f205207c = viewGroup;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        ArrayList arrayList;
        LinkedList list;
        LinkedList list2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        k0 k0Var = this.f205205a;
        k0Var.A.b();
        n62 n62Var = ((v0) k0Var.P0(v0.class)).O5;
        int i16 = fVar.f66520a;
        ap2.g0 g0Var = k0Var.f205178y;
        if (i16 == 0 && fVar.f66521b == 0) {
            if (g0Var != null) {
                g0Var.f8529n = true;
                boolean z16 = g0Var.f8527i;
                ArrayList arrayList2 = g0Var.f8524f;
                int i17 = this.f205206b;
                if (!z16) {
                    Object obj2 = arrayList2.get(i17);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    if (((o00) obj2).getInteger(2) == 0) {
                        g0Var.v(i17);
                    } else {
                        g0Var.w(i17);
                    }
                } else if (((o00) arrayList2.get(i17)).getInteger(2) == 0) {
                    Iterator it = arrayList2.iterator();
                    int i18 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        o00 o00Var = (o00) next;
                        if (i18 == i17) {
                            g0Var.v(i18);
                        } else if (o00Var.getInteger(2) == 1) {
                            g0Var.w(i18);
                        }
                        i18 = i19;
                    }
                } else {
                    Iterator it5 = arrayList2.iterator();
                    int i26 = 0;
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        int i27 = i26 + 1;
                        if (i26 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        if (((o00) next2).getInteger(2) == 1) {
                            g0Var.w(i26);
                        }
                        i26 = i27;
                    }
                }
                g0Var.notifyItemRangeChanged(0, g0Var.getItemCount(), Boolean.TRUE);
            }
            if (n62Var != null && (list2 = n62Var.getList(2)) != null) {
                list2.clear();
            }
            if (g0Var != null && (arrayList = g0Var.f8524f) != null && n62Var != null && (list = n62Var.getList(2)) != null) {
                list.addAll(arrayList);
            }
        } else {
            ViewGroup viewGroup = this.f205207c;
            u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.ejg));
        }
        if (g0Var != null) {
            g0Var.f8528m = false;
        }
        return oh5.f0.f319900a;
    }
}
