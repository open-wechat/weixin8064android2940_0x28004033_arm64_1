package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import java.util.Iterator;
import wq4.ul;
import wq4.w35;

/* loaded from: classes8.dex */
public class s1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul f264079d;

    public s1(CollectMainUI collectMainUI, ul ulVar) {
        this.f264079d = ulVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        String str;
        Iterator it = this.f264079d.f411710e.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            w35 w35Var = (w35) it.next();
            if (w35Var != null && (str = w35Var.f413131d) != null) {
                g4Var.f(i16, str);
                i16++;
            }
        }
    }
}
