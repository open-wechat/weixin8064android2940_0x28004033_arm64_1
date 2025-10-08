package sq2;

import android.content.res.Resources;
import bo2.q;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f357949d;

    public c(q qVar) {
        this.f357949d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderDraggableLayout.m(this.f357949d, false, 1, null);
    }
}
