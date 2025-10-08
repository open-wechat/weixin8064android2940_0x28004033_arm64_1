package mw4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class k {
    public static final i a(View view, String transitionName, Object obj) {
        List list;
        o.g(view, "<this>");
        o.g(transitionName, "transitionName");
        Objects.toString(obj);
        view.toString();
        view.setTransitionName(transitionName);
        if (view instanceof ow4.a) {
            Context context = view.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (list = d.f307406a.a(activity).f307404e) != null) {
                list.add(new WeakReference(view));
            }
        }
        i iVar = new i(transitionName, obj);
        view.setTag(R.id.msq, iVar);
        return iVar;
    }
}
