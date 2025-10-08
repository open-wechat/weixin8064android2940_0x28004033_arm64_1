package lo2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f298907d;

    public b(g gVar) {
        this.f298907d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/seek/FinderSeekHelper$attachFastSeek$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f298907d;
        FinderThumbPlayerProxy finderThumbPlayerProxy = gVar.f298914b;
        if (finderThumbPlayerProxy != null) {
            long currentPlayMs = finderThumbPlayerProxy.getCurrentPlayMs();
            g.b(gVar, currentPlayMs, currentPlayMs < 10000 ? 0L : currentPlayMs - 10000, finderThumbPlayerProxy.getVideoDurationMs());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/seek/FinderSeekHelper$attachFastSeek$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
