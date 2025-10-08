package y4;

import android.view.Choreographer;
import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public abstract class k extends q {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f429430b;

    /* renamed from: c, reason: collision with root package name */
    public final Choreographer f429431c;

    /* renamed from: d, reason: collision with root package name */
    public final s f429432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i jankStats, View view) {
        super(jankStats);
        kotlin.jvm.internal.o.g(jankStats, "jankStats");
        kotlin.jvm.internal.o.g(view, "view");
        this.f429430b = new WeakReference(view);
        Choreographer choreographer = Choreographer.getInstance();
        kotlin.jvm.internal.o.f(choreographer, "getInstance(...)");
        this.f429431c = choreographer;
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        Object tag = view.getTag(R.id.jid);
        if (tag == null) {
            tag = new s();
            view.setTag(R.id.jid, tag);
        }
        this.f429432d = (s) tag;
        new j(jankStats, this);
    }
}
