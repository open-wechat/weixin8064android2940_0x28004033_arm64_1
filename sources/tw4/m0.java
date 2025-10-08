package tw4;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f367724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f367725e;

    public m0(String str, ArrayList arrayList) {
        this.f367724d = str;
        this.f367725e = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.setHeaderTitle(this.f367724d);
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f367725e;
            if (i16 >= arrayList.size()) {
                return;
            }
            g4Var.f(i16, (CharSequence) arrayList.get(i16));
            i16++;
        }
    }
}
