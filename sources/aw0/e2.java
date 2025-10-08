package aw0;

import com.tencent.mm.autogen.mmdata.rpt.DownloadVideoInfoStruct;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f9734d;

    /* renamed from: e */
    public final /* synthetic */ String[] f9735e;

    /* renamed from: f */
    public final /* synthetic */ String f9736f;

    /* renamed from: g */
    public final /* synthetic */ String f9737g;

    /* renamed from: h */
    public final /* synthetic */ int f9738h;

    /* renamed from: i */
    public final /* synthetic */ String f9739i;

    /* renamed from: m */
    public final /* synthetic */ String f9740m;

    /* renamed from: n */
    public final /* synthetic */ long f9741n;

    /* renamed from: o */
    public final /* synthetic */ long f9742o;

    /* renamed from: p */
    public final /* synthetic */ int f9743p;

    /* renamed from: q */
    public final /* synthetic */ int f9744q;

    /* renamed from: r */
    public final /* synthetic */ String f9745r;

    public e2(String str, String[] strArr, String str2, String str3, int i16, String str4, String str5, long j16, long j17, int i17, int i18, String str6) {
        this.f9734d = str;
        this.f9735e = strArr;
        this.f9736f = str2;
        this.f9737g = str3;
        this.f9738h = i16;
        this.f9739i = str4;
        this.f9740m = str5;
        this.f9741n = j16;
        this.f9742o = j17;
        this.f9743p = i17;
        this.f9744q = i18;
        this.f9745r = str6;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        String str = this.f9734d;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SubCoreMediaRpt", "get media info is null. %s", str);
            return;
        }
        int iL = (int) w6.l(str);
        String[] strArr = this.f9735e;
        if (strArr != null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String str2 : strArr) {
                stringBuffer.append(str2);
                stringBuffer.append("|");
            }
            string = stringBuffer.toString();
        } else {
            string = null;
        }
        int iF = w4.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        String strFa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).fa(str);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.f9736f);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9737g);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9738h);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9739i);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9740m);
        stringBuffer2.append(",");
        stringBuffer2.append(iF);
        stringBuffer2.append(",");
        stringBuffer2.append(strFa);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9741n);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9742o);
        stringBuffer2.append(",");
        stringBuffer2.append(iL);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152630a);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152631b / 1000);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152636g / 1000);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152634e);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152632c);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152633d);
        stringBuffer2.append(",");
        stringBuffer2.append(string);
        stringBuffer2.append(",");
        stringBuffer2.append(bVarC.f152635f);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9743p);
        stringBuffer2.append(",");
        stringBuffer2.append(this.f9744q);
        stringBuffer2.append(",");
        stringBuffer2.append(xa4.c.a(this.f9745r));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreMediaRpt", "download video rpt %s ", stringBuffer2.toString());
        new DownloadVideoInfoStruct(stringBuffer2.toString()).k();
    }
}
