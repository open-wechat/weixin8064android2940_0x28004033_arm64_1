package d15;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.m0;

/* loaded from: classes3.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final v a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        f fVar = v.f207547g;
        Object obj = v.f207549i.get(key);
        if (obj instanceof v) {
            return (v) obj;
        }
        return null;
    }

    public final v b(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        g gVar = (g) m0.c(v.f207548h).remove(activity.getIntent().getStringExtra("intent_key_view_performer_builder"));
        if (gVar == null) {
            return null;
        }
        gVar.f207486h = new WeakReference(activity);
        if (gVar.f207481c == null) {
            gVar.f207481c = activity.getWindow();
        }
        gVar.f207480b = activity.getWindow();
        gVar.f207488j.isEmpty();
        gVar.f207489k.isEmpty();
        Window window = gVar.f207480b;
        m2.j("ViewFluentPerformer", "[build] " + gVar, null);
        v vVar = new v(gVar);
        vVar.h();
        return vVar;
    }
}
