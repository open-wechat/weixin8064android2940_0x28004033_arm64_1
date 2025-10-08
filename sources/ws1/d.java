package ws1;

import android.os.Bundle;
import android.view.View;
import bv4.n0;
import java.util.ArrayList;
import ss1.q;
import ts1.s;

/* loaded from: classes9.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f416848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f416849e;

    public d(g gVar, l lVar) {
        this.f416849e = gVar;
        this.f416848d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        bundle.putString("rawUrl", this.f416848d.f416892n);
        ((q) ((s) n0.c(s.class))).fa(this.f416849e.f416871x.f416872d, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
