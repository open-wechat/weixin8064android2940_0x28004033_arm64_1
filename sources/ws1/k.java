package ws1;

import android.content.pm.PackageInfo;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader_app.search.DownloadSearchUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import js1.s;

/* loaded from: classes9.dex */
public class k implements h3 {

    /* renamed from: d */
    public final /* synthetic */ String f416877d;

    /* renamed from: e */
    public final /* synthetic */ DownloadSearchUI f416878e;

    public k(DownloadSearchUI downloadSearchUI, String str) {
        this.f416878e = downloadSearchUI;
        this.f416877d = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        js1.k kVar;
        ks1.c cVar;
        ks1.c cVar2;
        m2.j("MicroMsg.DownloadSearchUI", "errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        DownloadSearchUI downloadSearchUI = this.f416878e;
        if (!downloadSearchUI.f91976m && !downloadSearchUI.isFinishing()) {
            downloadSearchUI.f91972f.setVisibility(8);
            if (i16 == 0 && i17 == 0) {
                s sVar = (s) oVar.f66621b.f66604a;
                String str2 = this.f416877d;
                if (sVar == null || (kVar = sVar.f283881e) == null || x8.L0(kVar.f283860d)) {
                    downloadSearchUI.f91971e.setVisibility(8);
                    downloadSearchUI.f91973g.setVisibility(0);
                    downloadSearchUI.f91973g.setText(downloadSearchUI.getString(R.string.bsl, str2));
                    vs1.a.b(13, 1304, 0, 1, "", "", "");
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = sVar.f283881e.f283860d.iterator();
                    int i18 = 0;
                    while (it.hasNext()) {
                        js1.j jVar = (js1.j) it.next();
                        l lVar = null;
                        if (jVar != null) {
                            l lVar2 = new l();
                            lVar2.f416879a = 3;
                            js1.e eVar = jVar.f283858d;
                            if (eVar != null) {
                                ks1.k kVar2 = eVar.f283848d;
                                js1.d dVar = eVar.f283850f;
                                if (dVar != null) {
                                    lVar2.f416887i = dVar.f283847d;
                                }
                                if (kVar2 != null) {
                                    ks1.d dVar2 = kVar2.f293918d;
                                    ks1.e eVar2 = kVar2.f293919e;
                                    ks1.g gVar = kVar2.f293920f;
                                    if (dVar2 != null && dVar2.f293891i == 0) {
                                        lVar2.f416882d = dVar2.f293886d;
                                        lVar2.f416883e = jVar.f283859e;
                                        lVar2.f416884f = dVar2.f293888f;
                                        lVar2.f416895q = dVar2.f293890h;
                                        if (eVar2 != null) {
                                            LinkedList linkedList = eVar2.f293895e;
                                            if (!x8.L0(linkedList)) {
                                                lVar2.f416885g = linkedList;
                                            }
                                        }
                                        if (gVar != null && (cVar2 = gVar.f293903d) != null) {
                                            lVar2.f416896r = cVar2.f293867e;
                                            lVar2.f416886h = cVar2.f293868f;
                                        }
                                        lVar2.f416880b = str2;
                                        lVar2.f416881c = 1;
                                        if (gVar != null && (cVar = gVar.f293903d) != null) {
                                            PackageInfo packageInfoA = zc1.b.a(a3.f181960a, cVar.f293867e);
                                            os1.a aVarD = m0.d(lVar2.f416882d);
                                            if (packageInfoA == null) {
                                                if (aVarD != null && aVarD.field_status == 3 && w6.k(aVarD.field_filePath)) {
                                                    lVar2.f416881c = 4;
                                                }
                                            } else if (packageInfoA.versionCode < gVar.f293903d.f293871i) {
                                                lVar2.f416881c = 3;
                                            } else {
                                                lVar2.f416881c = 2;
                                            }
                                            ks1.c cVar3 = gVar.f293903d;
                                            lVar2.f416889k = cVar3.f293881v;
                                            lVar2.f416890l = cVar3.f293884y;
                                            lVar2.f416891m = cVar3.f293878s;
                                            lVar2.f416892n = cVar3.f293882w;
                                            lVar2.f416893o = cVar3.f293883x;
                                            lVar2.f416894p = cVar3.A;
                                        }
                                        lVar = lVar2;
                                    }
                                }
                            }
                        }
                        if (lVar != null) {
                            i18++;
                            lVar.f416888j = i18;
                            arrayList.add(lVar);
                        }
                    }
                    downloadSearchUI.f91973g.setVisibility(8);
                    downloadSearchUI.f91971e.o1(arrayList);
                    vs1.a.b(13, 1303, 0, 1, "", "", "");
                }
            }
        }
        return 0;
    }
}
