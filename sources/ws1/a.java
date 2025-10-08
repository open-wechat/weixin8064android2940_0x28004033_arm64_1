package ws1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.finder.s;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f416845d;

    public a(g gVar, h hVar) {
        this.f416845d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f416845d.f416871x.f416873e.k1();
        vs1.a.b(13, s.CTRL_INDEX, 21, 81, "", "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
