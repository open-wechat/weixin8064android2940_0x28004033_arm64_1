package ke;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import io.flutter.embedding.android.FlutterSurfaceView;
import io.flutter.embedding.android.FlutterTextureView;
import io.flutter.embedding.android.RenderMode;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public static final g f288603a = new g();

    /* renamed from: b */
    public static final LinkedList f288604b = new LinkedList();

    /* renamed from: c */
    public static final AtomicBoolean f288605c = new AtomicBoolean(false);

    /* renamed from: d */
    public static boolean f288606d;

    public final w a(Context context, boolean z16) {
        j jVar = new j(context);
        return z16 ? new w(jVar, new FlutterTextureView(jVar)) : new w(jVar, new FlutterSurfaceView(jVar));
    }

    public final w b(Context context, boolean z16) {
        w wVar;
        kotlin.jvm.internal.o.g(context, "context");
        Iterator it = f288604b.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            wVar = (w) next;
            if ((z16 && wVar.getRenderMode() == RenderMode.texture) || (!z16 && wVar.getRenderMode() == RenderMode.surface)) {
                it.remove();
                wVar.d(context);
                break;
            }
        }
        wVar = null;
        return wVar == null ? a(context, z16) : wVar;
    }

    public final void c(w view) {
        kotlin.jvm.internal.o.g(view, "view");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        view.d(context);
        view.setWxKeyboardAction(null);
        if (!(f288606d && view.getRenderMode() == RenderMode.texture) && (f288606d || view.getRenderMode() != RenderMode.surface)) {
            return;
        }
        f288604b.addLast(view);
    }
}
