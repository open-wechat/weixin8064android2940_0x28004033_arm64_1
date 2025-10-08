package iy3;

import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class k extends com.tencent.mm.plugin.sns.ui.o {

    /* renamed from: c, reason: collision with root package name */
    public final String f275132c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f275133d;

    /* renamed from: g, reason: collision with root package name */
    public final j f275136g;

    /* renamed from: e, reason: collision with root package name */
    public String f275134e = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f275135f = false;

    /* renamed from: h, reason: collision with root package name */
    public final Map f275137h = new LinkedHashMap();

    public k(j jVar, String str, boolean z16) {
        this.f275132c = "";
        this.f275133d = false;
        this.f275136g = null;
        this.f275136g = jVar;
        this.f275132c = str;
        this.f275133d = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0199  */
    @Override // com.tencent.mm.plugin.sns.ui.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List b() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iy3.k.b():java.util.List");
    }

    @Override // com.tencent.mm.plugin.sns.ui.o
    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapterHelper");
        j jVar = this.f275136g;
        if (jVar != null) {
            a aVar = (a) jVar;
            SnsMethodCalculate.markStartTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$1");
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(list == null ? 0 : list.size());
            m2.j("MicroMsg.SnsAlbumAdapter", "onLoadingFinish list.size=%s", objArr);
            i iVar = aVar.f275102a;
            ((ArrayList) i.v(iVar)).clear();
            c cVar = new c();
            cVar.f275104b = "my_timeline";
            ((ArrayList) i.v(iVar)).add(cVar);
            ((ArrayList) i.v(iVar)).addAll(list);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            SnsMethodCalculate.markStartTimeMs("calculateSnsCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            Iterator it = ((ArrayList) iVar.f275118d).iterator();
            while (it.hasNext()) {
                ((c) it.next()).f275103a.size();
            }
            SnsMethodCalculate.markEndTimeMs("calculateSnsCount", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            if (!list.isEmpty()) {
                c cVar2 = new c();
                cVar2.f275104b = "loading";
                ((ArrayList) i.v(iVar)).add(cVar2);
            }
            iVar.notifyDataSetChanged();
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
            b bVar = iVar.f275131t;
            if (bVar != null) {
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter");
                SnsAlbumUI snsAlbumUI = (SnsAlbumUI) bVar;
                snsAlbumUI.getClass();
                SnsMethodCalculate.markStartTimeMs("onLoadFinish", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
                if (list.isEmpty()) {
                    snsAlbumUI.f158018d.setVisibility(8);
                    snsAlbumUI.f158019e.setVisibility(0);
                } else {
                    snsAlbumUI.f158018d.setVisibility(0);
                    snsAlbumUI.f158019e.setVisibility(8);
                }
                SnsMethodCalculate.markEndTimeMs("onLoadFinish", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
            }
            SnsMethodCalculate.markEndTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapter$1");
        }
        SnsMethodCalculate.markEndTimeMs("publicNotify", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumAdapterHelper");
    }
}
