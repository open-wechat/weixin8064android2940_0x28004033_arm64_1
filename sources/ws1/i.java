package ws1;

import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader_app.search.DownloadSearchListView;
import com.tencent.mm.sdk.platformtools.x8;
import hx.i1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class i implements i1 {

    /* renamed from: a */
    public final /* synthetic */ DownloadSearchListView f416875a;

    public i(DownloadSearchListView downloadSearchListView) {
        this.f416875a = downloadSearchListView;
    }

    @Override // hx.i1
    public void P(int i16, long j16) {
        os1.a aVarC;
        if (i16 != 9 || (aVarC = m0.c(j16)) == null) {
            return;
        }
        h hVar = this.f416875a.Z1;
        String str = aVarC.field_appId;
        ArrayList arrayList = hVar.f416874f;
        if (x8.L0(arrayList) || x8.K0(str)) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            String str2 = lVar.f416882d;
            if (str2 != null && str2.equals(str)) {
                lVar.f416881c = 2;
            }
        }
        hVar.notifyDataSetChanged();
    }
}
