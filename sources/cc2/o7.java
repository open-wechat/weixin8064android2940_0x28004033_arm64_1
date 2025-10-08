package cc2;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class o7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22495d;

    public o7(e8 e8Var) {
        this.f22495d = e8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        g4Var.clear();
        Iterator it = ((ArrayList) this.f22495d.f22216q).iterator();
        while (it.hasNext()) {
            ((dc2.g) it.next()).t(g4Var);
        }
    }
}
