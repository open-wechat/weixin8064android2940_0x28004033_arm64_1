package uz;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import bv4.w;
import java.lang.ref.WeakReference;
import jy1.j;
import jy1.q;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes4.dex */
public final class e extends w implements vz.e {
    public void aa(RecyclerView recycleView, String sessionPageName) {
        WeakReference weakReference;
        o.g(recycleView, "recycleView");
        o.g(sessionPageName, "sessionPageName");
        q qVarA = q.a();
        qVarA.getClass();
        if (sessionPageName.isEmpty() && (weakReference = qVarA.f284679f) != null && weakReference.get() != null) {
            sessionPageName = ((Activity) qVarA.f284679f.get()).getClass().getName();
        }
        j jVarB = qVarA.b(sessionPageName);
        if (jVarB != null) {
            recycleView.f(jVarB);
        }
    }
}
