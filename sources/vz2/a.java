package vz2;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import wq4.rz2;
import wq4.sz2;
import wq4.wn3;

/* loaded from: classes6.dex */
public class a implements v {

    /* renamed from: a */
    public final /* synthetic */ h f387483a;

    /* renamed from: b */
    public final /* synthetic */ rz2 f387484b;

    /* renamed from: c */
    public final /* synthetic */ boolean f387485c;

    /* renamed from: d */
    public final /* synthetic */ i f387486d;

    public a(i iVar, h hVar, rz2 rz2Var, boolean z16) {
        this.f387486d = iVar;
        this.f387483a = hVar;
        this.f387484b = rz2Var;
        this.f387485c = z16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        int i18;
        m2.j("LiteApp.LiteAppGetA8Key", "errType:%d errCode:%d ", Integer.valueOf(i16), Integer.valueOf(i17));
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        boolean z16 = fVar instanceof sz2;
        h hVar = this.f387483a;
        if (!z16) {
            m2.e("LiteApp.LiteAppGetA8Key", "getA8Key call back resp is null", null);
            if (hVar != null) {
                hVar.a();
                return;
            }
            return;
        }
        sz2 sz2Var = (sz2) fVar;
        m2.j("LiteApp.LiteAppGetA8Key", "fullurl:" + sz2Var.f410298d, null);
        String str2 = sz2Var.f410298d;
        if (str2 == null) {
            if (hVar != null) {
                hVar.a();
                return;
            }
            return;
        }
        int iIndexOf = str2.indexOf("?");
        if (iIndexOf < 0 || (i18 = iIndexOf + 1) >= sz2Var.f410298d.length()) {
            m2.e("LiteApp.LiteAppGetA8Key", "paramPos invalid", null);
            if (hVar != null) {
                hVar.a();
                return;
            }
            return;
        }
        String strSubstring = sz2Var.f410298d.substring(i18);
        int iIndexOf2 = strSubstring.indexOf("#");
        if (iIndexOf2 >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf2);
        }
        String[] strArrSplit = strSubstring.split("&");
        if (strArrSplit == null) {
            m2.e("LiteApp.LiteAppGetA8Key", "params invalid", null);
            if (hVar != null) {
                hVar.a();
                return;
            }
            return;
        }
        g gVar = new g(this.f387486d);
        gVar.f387504b = this.f387484b.f409421y;
        for (String str3 : strArrSplit) {
            int iIndexOf3 = str3.indexOf(61);
            if (iIndexOf3 >= 0) {
                String strTrim = str3.substring(0, iIndexOf3).trim();
                if (this.f387485c || (!strTrim.equals("uin") && !strTrim.equals("exportKey") && !strTrim.equals("exportkey"))) {
                    if (gVar.f387503a == null) {
                        gVar.f387503a = str3;
                    } else {
                        gVar.f387503a += "&" + str3;
                    }
                    gVar.f387506d.put(strTrim, str3.substring(iIndexOf3 + 1).trim());
                }
            } else if (gVar.f387503a == null) {
                gVar.f387503a = str3;
            } else {
                gVar.f387503a += "&" + str3;
            }
        }
        Iterator it = sz2Var.f410315x.iterator();
        while (it.hasNext()) {
            wn3 wn3Var = (wn3) it.next();
            gVar.f387505c.put(wn3Var.f413561d, wn3Var.f413562e);
        }
        if (hVar != null) {
            hVar.b(gVar);
        }
    }
}
