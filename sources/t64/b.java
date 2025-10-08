package t64;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import rg0.j1;
import rj.v;
import tq4.lf;
import xv.z;

/* loaded from: classes4.dex */
public final class b extends jj0.g {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // jj0.g
    public void b(sj0.a url, oj0.h fileNameCreator, jj0.b callback) {
        boolean z16;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(fileNameCreator, "fileNameCreator");
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder();
        Object obj = url.f356742a;
        n nVar = (n) obj;
        sb6.append(nVar.f361809d);
        String str = nVar.f361812g;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        String string = sb6.toString();
        String str2 = "https://" + w9.a(R.string.fyt) + "/?version=%d&uin=%s&nettype=%d&signal=%d%s";
        Integer numValueOf = Integer.valueOf(lf.f366626g);
        String strA = v.a(j1.b().h());
        Integer numValueOf2 = Integer.valueOf(w4.k(a3.f181960a));
        i0 i0Var = v0.f182545a;
        String str3 = String.format(str2, Arrays.copyOf(new Object[]{numValueOf, strA, numValueOf2, Integer.valueOf(i0Var.c()), ""}, 5));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        dm.i iVar = new dm.i();
        iVar.f214947d = "task_FinderCdnDownloader";
        String str4 = nVar.f361810e;
        m2.j("MicroMsg.CdnImageDownloder", "start load tmpFileFilePath:" + str4 + ", url:" + nVar.f361809d, null);
        w6.v(new r6(str4).q());
        kotlin.jvm.internal.o.f(obj, "value(...)");
        n nVar2 = (n) obj;
        try {
            String host = new URL(string).getHost();
            ArrayList arrayList = new ArrayList();
            int iF = com.tencent.mm.network.n.f(host, false, arrayList);
            ArrayList arrayList2 = new ArrayList();
            int iF2 = com.tencent.mm.network.n.f(host, true, arrayList2);
            String strM = nVar2.m();
            String str5 = nVar2.f361811f;
            iVar.field_mediaId = strM;
            iVar.f214940u1 = string;
            iVar.F1 = str5;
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
            iVar.G1 = 150;
            iVar.H1 = 20201;
            m2.j("MicroMsg.CdnImageDownloder", "attachSnsImgTaskInfo, imageUrl:%s\uff0c " + str5, string);
            z16 = true;
        } catch (MalformedURLException e16) {
            m2.n("MicroMsg.CdnImageDownloder", e16, "", new Object[0]);
            m2.s("MicroMsg.CdnImageDownloder", "attachSnsImgTaskInfo fail:" + e16, null);
            z16 = false;
        }
        if (!z16) {
            m2.s("MicroMsg.CdnImageDownloder", "attachSnsImgTaskInfo failed", null);
            callback.a();
            return;
        }
        iVar.f214949f = new a(this, str4, callback);
        if (((wv.l) ((z) n0.c(z.class))).aa(iVar)) {
            m2.j("MicroMsg.CdnImageDownloder", "SubCoreCdnTransport addRecvTask succ", null);
        } else {
            m2.s("MicroMsg.CdnImageDownloder", "SubCoreCdnTransport addRecvTask failed", null);
            callback.a();
        }
    }
}
