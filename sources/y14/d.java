package y14;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.network.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import dm.i;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import jj0.g;
import kotlin.jvm.internal.o;
import oj0.h;
import rg0.j1;
import rj.k;
import tq4.lf;
import v14.c0;
import v14.v;
import v14.w;
import wq4.x16;
import wv.l;
import xv.z;

/* loaded from: classes4.dex */
public final class d extends g {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // jj0.g
    public void b(sj0.a data, h fileNameCreator, jj0.b callback) {
        String strConcat;
        boolean z16;
        o.g(data, "data");
        o.g(fileNameCreator, "fileNameCreator");
        o.g(callback, "callback");
        Object obj = data.f356742a;
        e eVar = (e) obj;
        String str = "https://" + w9.a(R.string.fyt) + "/?version=%d&uin=%s&nettype=%d&signal=%d%s";
        Integer numValueOf = Integer.valueOf(lf.f366626g);
        v vVar = w.f377876t;
        String strA = rj.v.a(j1.b().h());
        Integer numValueOf2 = Integer.valueOf(w4.k(a3.f181960a));
        i0 i0Var = v0.f182545a;
        String str2 = String.format(str, Arrays.copyOf(new Object[]{numValueOf, strA, numValueOf2, Integer.valueOf(i0Var.c()), ""}, 5));
        o.f(str2, "format(...)");
        i iVar = new i();
        iVar.f214947d = "task_StoryDownloader";
        StringBuilder sb6 = new StringBuilder("loadDataImp ");
        sb6.append(obj);
        sb6.append(" story ");
        x16 x16Var = eVar.f428743d;
        sb6.append(x16Var.f413919f);
        m2.j("MicroMsg.Loader.StoryDownloader", sb6.toString(), null);
        StringBuilder sb7 = new StringBuilder();
        c0 c0Var = c0.f377846a;
        String str3 = eVar.f428743d.f413919f;
        String str4 = eVar.f428744e;
        if (str3 == null) {
            strConcat = "";
        } else {
            String strConcat2 = c0Var.a(str4).concat("pic/");
            byte[] bytes = str3.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            strConcat = c0Var.e(strConcat2, k.g(bytes)).concat(".d");
        }
        sb7.append(strConcat);
        sb7.append((!x8.K0(data.toString()) ? k.g(data.toString().getBytes()) : null) + ".tmp");
        String string = sb7.toString();
        try {
            String host = new URL(x16Var.f413921h).getHost();
            ArrayList arrayList = new ArrayList();
            int iF = n.f(host, false, arrayList);
            ArrayList arrayList2 = new ArrayList();
            int iF2 = n.f(host, true, arrayList2);
            iVar.field_mediaId = x16Var.f413917d + '_';
            iVar.f214940u1 = x16Var.f413921h;
            iVar.f214941v1 = host;
            iVar.f214942w1 = str2;
            iVar.f214943x1 = string;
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
            iVar.F1 = x16Var.f413935y;
            iVar.f214951h = 3;
            iVar.G1 = 100;
            iVar.H1 = 20201;
            m2.j("MicroMsg.Loader.StoryDownloader", "attachSnsImgTaskInfo reqDownType:%s", iVar);
            z16 = true;
        } catch (MalformedURLException e16) {
            m2.n("MicroMsg.Loader.StoryDownloader", e16, "", new Object[0]);
            m2.s("MicroMsg.Loader.StoryDownloader", "attachSnsImgTaskInfo fail:" + e16, null);
            z16 = false;
        }
        if (!z16) {
            m2.s("MicroMsg.Loader.StoryDownloader", "attachSnsImgTaskInfo failed", null);
            callback.a();
            return;
        }
        iVar.f214949f = new c(eVar, callback, string);
        if (((l) ((z) n0.c(z.class))).aa(iVar)) {
            m2.j("MicroMsg.Loader.StoryDownloader", "SubCoreCdnTransport addRecvTask suc", null);
        } else {
            m2.s("MicroMsg.Loader.StoryDownloader", "SubCoreCdnTransport addRecvTask failed", null);
            callback.a();
        }
    }
}
