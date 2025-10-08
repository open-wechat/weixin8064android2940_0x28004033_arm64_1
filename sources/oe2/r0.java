package oe2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import tq4.lf;

/* loaded from: classes4.dex */
public final class r0 extends jj0.g {
    public r0(p0 p0Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jj0.g
    public void b(sj0.a item, oj0.h fileNameCreator, jj0.b callback) {
        String str;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(fileNameCreator, "fileNameCreator");
        kotlin.jvm.internal.o.g(callback, "callback");
        q3 q3Var = (q3) item.f356742a;
        if (q3Var.getMediaType() == f40.f119621e) {
            str = q3Var.getUrl() + q3Var.i();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnDownloader", "[loadByCdn] finder image, " + q3Var.getMediaType() + ' ' + q3Var.i() + " uniqueValue=" + q3Var.m() + ' ' + str, null);
        } else {
            str = q3Var.M() + q3Var.l();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnDownloader", "[loadByCdn] finder image, " + q3Var.getMediaType() + ' ' + q3Var.l() + " uniqueValue=" + q3Var.m() + ' ' + str, null);
        }
        String str2 = "https://" + w9.a(R.string.fyt) + "/?version=%d&uin=%s&nettype=%d&signal=%d%s";
        Integer numValueOf = Integer.valueOf(lf.f366626g);
        String strA = rj.v.a(rg0.j1.b().h());
        Integer numValueOf2 = Integer.valueOf(w4.k(com.tencent.mm.sdk.platformtools.a3.f181960a));
        com.tencent.mm.sdk.platformtools.i0 i0Var = com.tencent.mm.sdk.platformtools.v0.f182545a;
        String str3 = String.format(str2, Arrays.copyOf(new Object[]{numValueOf, strA, numValueOf2, Integer.valueOf(i0Var.c()), ""}, 5));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        dm.i iVar = new dm.i();
        iVar.f214947d = "task_FinderCdnDownloader";
        if (((Boolean) ((o32.g) ((oh5.n) a20.La).getValue()).p()).booleanValue()) {
            iVar.N = "X-Support-Wxam:1\r\n";
        }
        j9 j9Var = j9.f96800a;
        String str4 = j9.f96809j + q3Var.m();
        w6.h(str4);
        w6.v(new r6(str4).q());
        boolean z16 = false;
        try {
            String host = new URL(str).getHost();
            ArrayList arrayList = new ArrayList();
            int iF = com.tencent.mm.network.n.f(host, false, arrayList);
            ArrayList arrayList2 = new ArrayList();
            int iF2 = com.tencent.mm.network.n.f(host, true, arrayList2);
            iVar.field_mediaId = q3Var.m();
            iVar.f214940u1 = str;
            iVar.F1 = q3Var.h();
            iVar.f214941v1 = host;
            iVar.f214942w1 = str3;
            iVar.f214943x1 = str4;
            int size = arrayList.size();
            String[] strArr = new String[size];
            for (int i16 = 0; i16 < size; i16++) {
                strArr[i16] = arrayList.get(i16);
            }
            iVar.f214944y1 = strArr;
            int size2 = arrayList2.size();
            String[] strArr2 = new String[size2];
            for (int i17 = 0; i17 < size2; i17++) {
                strArr2[i17] = arrayList2.get(i17);
            }
            iVar.f214945z1 = strArr2;
            iVar.A1 = iF;
            iVar.B1 = iF2;
            iVar.C1 = false;
            iVar.D1 = "" + i0Var.c();
            iVar.E1 = "";
            iVar.f214951h = 3;
            iVar.G1 = 251;
            iVar.H1 = 20201;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnDownloader", "attachSnsImgTaskInfo decodeKey:%s, imageUrl:%s", q3Var.h(), str);
            z16 = true;
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderCdnDownloader", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCdnDownloader", "attachSnsImgTaskInfo fail:" + e16, null);
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCdnDownloader", "attachSnsImgTaskInfo failed", null);
            callback.a();
            return;
        }
        iVar.f214949f = new q0(q3Var, callback, str4);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(iVar)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnDownloader", "SubCoreCdnTransport addRecvTask suc", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderCdnDownloader", "SubCoreCdnTransport addRecvTask failed", null);
            callback.a();
        }
    }

    public r0(p0 p0Var, int i16, kotlin.jvm.internal.i iVar) {
    }
}
