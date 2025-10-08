package l4;

import android.view.View;
import androidx.compose.ui.platform.i4;
import com.tencent.mm.R;
import g4.y1;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;
import uh5.f;
import vk5.m;

/* loaded from: classes12.dex */
public abstract class a {
    public static final void a(View view) {
        o.g(view, "<this>");
        y1 y1Var = new y1(view, null);
        m mVar = new m();
        mVar.f384148g = f.a(y1Var, mVar, mVar);
        while (mVar.hasNext()) {
            ArrayList arrayList = b((View) mVar.next()).f295633a;
            for (int iH = c0.h(arrayList); -1 < iH; iH--) {
                ((i4) ((b) arrayList.get(iH))).f6275a.d();
            }
        }
    }

    public static final c b(View view) {
        c cVar = (c) view.getTag(R.id.kz9);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(R.id.kz9, cVar2);
        return cVar2;
    }
}
