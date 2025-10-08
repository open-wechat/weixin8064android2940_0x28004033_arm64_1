package ri2;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.c0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a */
    public static final j f346352a = new j();

    /* renamed from: b */
    public static final ConcurrentLinkedDeque f346353b = new ConcurrentLinkedDeque();

    /* renamed from: c */
    public static final c0 f346354c = new c0(200);

    public final void a(RecyclerView view, String scene) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(scene, "scene");
        ConcurrentHashMap concurrentHashMap = u.f346377a;
        if (u.f346381e && Build.VERSION.SDK_INT >= 26) {
            view.f(new s(view.getContext().getClass().getSimpleName() + '#' + scene));
        }
    }
}
