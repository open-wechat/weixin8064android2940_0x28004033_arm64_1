package ke2;

import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rl;
import wq4.tp1;
import wq4.up1;
import wq4.y36;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f288865d;

    /* renamed from: e */
    public final /* synthetic */ up1 f288866e;

    /* renamed from: f */
    public final /* synthetic */ j f288867f;

    /* renamed from: g */
    public final /* synthetic */ tp1 f288868g;

    public h(LinkedList linkedList, up1 up1Var, j jVar, tp1 tp1Var) {
        this.f288865d = linkedList;
        this.f288866e = up1Var;
        this.f288867f = jVar;
        this.f288868g = tp1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        up1 up1Var;
        LinkedList linkedList;
        LinkedList linkedList2 = this.f288865d;
        Iterator it = linkedList2.iterator();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = -1;
            up1Var = this.f288866e;
            if (!zHasNext) {
                i18 = -1;
                break;
            } else {
                if (((rl) it.next()).f409145d == up1Var.f411833f) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        if (i18 < 0) {
            i18 = 0;
        }
        rl rlVar = (rl) ph5.n0.Y(linkedList2, i18);
        if (rlVar != null && (linkedList = rlVar.f409147f) != null) {
            Iterator it5 = linkedList.iterator();
            int i19 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((y36) it5.next()).f414877d == up1Var.f411834g) {
                    i16 = i19;
                    break;
                }
                i19++;
            }
            if (i16 >= 0) {
                i17 = i16;
            }
        }
        m2.j("FinderLiveRequestSongPanel", "default tab type " + up1Var.f411833f + " pos " + i18 + ", default sub tab type " + up1Var.f411834g + " pos " + i17, null);
        j jVar = this.f288867f;
        jVar.U(i18, linkedList2, i17, this.f288868g);
        if (i18 != 0) {
            TabLayout tabLayout = jVar.K;
            if (tabLayout == null) {
                kotlin.jvm.internal.o.o("tabLayout");
                throw null;
            }
            ea.i iVarK = tabLayout.k(i18);
            if (iVarK != null) {
                iVarK.b();
            }
        }
        j.R(jVar);
    }
}
