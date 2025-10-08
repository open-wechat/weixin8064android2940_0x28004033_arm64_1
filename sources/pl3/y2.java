package pl3;

import java.util.LinkedList;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class y2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f328341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ad5 f328342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ll3.d f328343f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f328344g;

    public y2(LinkedList linkedList, ad5 ad5Var, d3 d3Var, ll3.d dVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f328341d = linkedList;
        this.f328342e = ad5Var;
        this.f328343f = dVar;
        this.f328344g = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f328341d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str = (String) obj;
            LinkedList valueAlias = this.f328342e.f394675m;
            kotlin.jvm.internal.o.f(valueAlias, "valueAlias");
            String str2 = (String) ph5.n0.Y(valueAlias, i16);
            if (str2 != null) {
                g4Var.g(i16, str + '(' + str2 + ')', 0);
            } else {
                g4Var.g(i16, String.valueOf(str), 0);
            }
            if (kotlin.jvm.internal.o.b(this.f328343f.f298703g, str)) {
                this.f328344g.R1 = i16;
            }
            i16 = i17;
        }
    }
}
