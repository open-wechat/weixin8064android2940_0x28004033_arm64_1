package p42;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f324295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RenderView f324296e;

    public k0(List list, RenderView renderView) {
        this.f324295d = list;
        this.f324296e = renderView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f324295d.iterator();
        while (it.hasNext()) {
            this.f324296e.addView((View) it.next());
        }
    }
}
