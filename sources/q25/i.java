package q25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import rg0.j1;

/* loaded from: classes.dex */
public final class i extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f332758d;

    /* renamed from: e */
    public final String f332759e;

    /* renamed from: f */
    public final String f332760f;

    /* renamed from: g */
    public e2 f332761g;

    /* renamed from: h */
    public final LinkedList f332762h;

    public i(AppCompatActivity activity, String chatroom, String ownerHeadDisplay) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        kotlin.jvm.internal.o.g(ownerHeadDisplay, "ownerHeadDisplay");
        this.f332758d = activity;
        this.f332759e = chatroom;
        this.f332760f = ownerHeadDisplay;
        oh5.h.a(g.f332754d);
        this.f332762h = new LinkedList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int size;
        e2 e2Var;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        LinkedList linkedList = this.f332762h;
        e2 e2Var2 = this.f332761g;
        if (linkedList != null && e2Var2 != null) {
            int size2 = linkedList.size();
            int i16 = request.f335199b;
            if (i16 < size2) {
                int size3 = linkedList.size();
                int i17 = request.f335200c;
                if (size3 > i16 + i17) {
                    dVar.f335203b = true;
                    size = i17 + i16;
                } else {
                    size = linkedList.size();
                }
                ArrayList arrayList = new ArrayList();
                while (i16 < size) {
                    arrayList.add(linkedList.get(i16));
                    i16++;
                }
                for (d3 d3Var : zu4.e.f447591a.f(arrayList)) {
                    if (((int) d3Var.f61774x2) != 0) {
                        e2Var = e2Var2;
                        v25.b bVar = new v25.b(e2Var2, null, null, 0, 0, null, 62, null);
                        s25.h hVar = s25.j.G;
                        int i18 = s25.j.R;
                        String strH1 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                        dVar.f335204c.add(v25.b.f377975g.a(this.f332758d, hVar.a(strH1, i18, 0), d3Var, i18, this.f332760f, bVar));
                    } else {
                        e2Var = e2Var2;
                    }
                    e2Var2 = e2Var;
                }
            }
        }
        us4.i.d(scope, null, new h(h2VarB, dVar, null), 1, null);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return 1;
    }

    @Override // qb3.f
    public void onCreate() {
        List<String> listJ0;
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f332759e);
        this.f332761g = e2VarG0;
        if (e2VarG0 == null || (listJ0 = e2VarG0.J0()) == null) {
            return;
        }
        for (String str : listJ0) {
            if (e2VarG0.O0(str)) {
                this.f332762h.add(str);
            }
        }
    }
}
