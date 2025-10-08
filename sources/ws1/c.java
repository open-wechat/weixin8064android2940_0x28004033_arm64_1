package ws1;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import ss1.q;
import ts1.s;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f416847d;

    public c(g gVar, h hVar) {
        this.f416847d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = (l) view.getTag();
        g gVar = this.f416847d;
        gVar.f416871x.f416873e.j1(lVar.f416880b);
        if (gVar.f416871x.f416872d.getResources().getString(R.string.gax).equals(gVar.f416861n.getText().toString())) {
            rs1.l.c(gVar.f416871x.f416872d, lVar.f416895q, lVar.f416882d, lVar.f416896r);
            vs1.a.b(13, 1303, lVar.f416888j, 22, lVar.f416882d, "", "");
        } else if (gVar.f416871x.f416872d.getResources().getString(R.string.g1c).equals(gVar.f416861n.getText().toString())) {
            os1.a aVarD = m0.d(lVar.f416882d);
            if (aVarD == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (w6.k(aVarD.field_filePath)) {
                rs1.l.a(aVarD.field_downloadId, false, null);
                vs1.a.b(13, 1303, lVar.f416888j, 44, lVar.f416882d, "", "");
            }
        } else {
            Intent intent = new Intent();
            intent.putExtra("appId", lVar.f416882d);
            intent.addFlags(67108864);
            ((q) ((s) n0.c(s.class))).sa(gVar.f416871x.f416872d, intent, null);
            vs1.a.b(13, 1303, lVar.f416888j, 23, lVar.f416882d, "", "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/search/DownloadSearchAdapter$SearchViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
