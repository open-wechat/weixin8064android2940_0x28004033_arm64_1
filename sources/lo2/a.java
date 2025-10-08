package lo2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f298906d;

    public a(g gVar) {
        this.f298906d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/seek/FinderSeekHelper$attachFastSeek$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f298906d;
        FinderThumbPlayerProxy finderThumbPlayerProxy = gVar.f298914b;
        if (finderThumbPlayerProxy != null) {
            long videoDurationMs = finderThumbPlayerProxy.getVideoDurationMs();
            long currentPlayMs = finderThumbPlayerProxy.getCurrentPlayMs();
            long j16 = 10000;
            g.b(gVar, currentPlayMs, videoDurationMs - currentPlayMs < 10000 ? videoDurationMs - j16 : j16 + currentPlayMs, videoDurationMs);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/seek/FinderSeekHelper$attachFastSeek$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
