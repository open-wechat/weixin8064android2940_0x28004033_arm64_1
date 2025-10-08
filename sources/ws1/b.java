package ws1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.finder.s;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f416846d;

    public b(g gVar, h hVar) {
        this.f416846d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = (l) view.getTag();
        this.f416846d.f416871x.f416873e.l1(lVar.f416880b);
        vs1.a.b(13, s.CTRL_INDEX, lVar.f416888j, 81, "", "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
