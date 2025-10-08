package vg3;

import android.os.Bundle;
import bh3.j;
import com.tencent.mm.R;
import com.tencent.mm.network.f2;
import com.tencent.mm.network.n;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import com.tencent.mm.pluginsdk.model.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: classes6.dex */
public class c extends b {

    /* renamed from: c */
    public String f381536c;

    /* renamed from: d */
    public final String f381537d;

    /* renamed from: e */
    public Bundle f381538e = null;

    /* renamed from: f */
    public final a f381539f;

    /* renamed from: g */
    public int f381540g;

    public c(String str, String str2, a aVar) {
        this.f381536c = str;
        this.f381537d = str2;
        this.f381539f = aVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public Object a(Object[] objArr) {
        Bundle[] bundleArr = (Bundle[]) objArr;
        if (bundleArr.length > 0) {
            this.f381538e = bundleArr[0];
        }
        return g();
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void c(Object obj) {
        Bundle bundle = (Bundle) obj;
        a aVar = this.f381539f;
        if (aVar != null) {
            AttachDownloadPage attachDownloadPage = ((j) aVar).f16028a;
            if (bundle != null) {
                int i16 = bundle.getInt("result_http_code", -1);
                m2.j("MicroMsg.AttachDownloadPage", "result http code %d", Integer.valueOf(i16));
                if (i16 == 200) {
                    w6.Q(attachDownloadPage.f145609s, attachDownloadPage.N6() + ".temp", attachDownloadPage.N6());
                    attachDownloadPage.B = 3;
                    co.a.makeText(attachDownloadPage, attachDownloadPage.getString(R.string.bs5) + " : " + attachDownloadPage.P6(false), 5000).show();
                    attachDownloadPage.R6();
                    return;
                }
            }
            attachDownloadPage.B = 4;
            int i17 = attachDownloadPage.D;
            if (i17 < 5) {
                attachDownloadPage.D = i17 + 1;
                attachDownloadPage.M6();
            } else {
                co.a.makeText(attachDownloadPage, R.string.gpi, 0).show();
                attachDownloadPage.R6();
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void e(Object[] objArr) {
        Integer[] numArr = (Integer[]) objArr;
        a aVar = this.f381539f;
        if (aVar != null) {
            numArr[0].intValue();
            int i16 = AttachDownloadPage.E;
            AttachDownloadPage attachDownloadPage = ((j) aVar).f16028a;
            long jL = w6.l(attachDownloadPage.P6(true));
            attachDownloadPage.f145600g.setProgress((int) ((100 * jL) / attachDownloadPage.f145616z));
            attachDownloadPage.f145603m.setText(attachDownloadPage.getString(R.string.gpl, x8.e0(jL), x8.e0(attachDownloadPage.f145616z)));
            if (attachDownloadPage.B != 1 || attachDownloadPage.C == 0) {
                attachDownloadPage.f145603m.setVisibility(8);
            } else {
                attachDownloadPage.f145603m.setVisibility(0);
            }
            attachDownloadPage.B = 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.InputStream] */
    public final Bundle g() throws Throwable {
        ?? r66;
        BufferedOutputStream bufferedOutputStream;
        f2 f2VarD;
        int iD1;
        ?? gZIPInputStream;
        Bundle bundle = new Bundle();
        f2 f2Var = null;
        try {
            try {
                f2VarD = n.d(this.f381536c, null);
                try {
                    f2VarD.e("User-Agent", d.f381541a);
                    f2VarD.e("Accept-Charset", ProtocolPackage.ServerEncoding);
                    f2VarD.e("Accept-Encoding", "gzip, deflate");
                    Bundle bundle2 = this.f381538e;
                    if (bundle2 != null) {
                        String string = bundle2.getString("param_cookie");
                        m2.j("MicroMsg.MailHttpDownloadFileTask", "cookie %s", string);
                        f2VarD.e("Cookie", string);
                    }
                    f2VarD.i();
                    int iB = f2VarD.b();
                    bundle.putInt("result_http_code", iB);
                    if (iB != 200) {
                        m2.e("MicroMsg.MailHttpDownloadFileTask", "https get response code = %d", Integer.valueOf(iB));
                        if (iB == 302) {
                            int i16 = this.f381540g;
                            if (i16 >= 2) {
                                m2.e("MicroMsg.MailHttpDownloadFileTask", "redirect exceed max count", null);
                                f2VarD.disconnect();
                                return bundle;
                            }
                            this.f381540g = i16 + 1;
                            String strF = f2VarD.f(oa.b.LOCATION);
                            this.f381536c = strF;
                            m2.j("MicroMsg.MailHttpDownloadFileTask", "redirect to url: %s", strF);
                            Bundle bundleG = g();
                            f2VarD.disconnect();
                            return bundleG;
                        }
                    }
                    iD1 = x8.D1(f2VarD.f("Content-Length"), 0);
                    gZIPInputStream = "gzip".equalsIgnoreCase(f2VarD.f67849a.getContentEncoding()) ? new GZIPInputStream(f2VarD.getInputStream()) : "deflate".equalsIgnoreCase(f2VarD.f67849a.getContentEncoding()) ? new InflaterInputStream(f2VarD.getInputStream(), new Inflater(true), 512) : new BufferedInputStream(f2VarD.getInputStream());
                    try {
                        bufferedOutputStream = new BufferedOutputStream(w6.L(this.f381537d, false));
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedOutputStream = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th8) {
                th = th8;
                r66 = 0;
                bufferedOutputStream = null;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MailHttpDownloadFileTask", "http download file, exception: %s", e16.getMessage());
            bundle.putInt("result_http_code", -1);
        }
        try {
            byte[] bArr = new byte[4096];
            int i17 = gZIPInputStream.read(bArr);
            int i18 = i17 + 0;
            while (i17 > 0) {
                bufferedOutputStream.write(bArr, 0, i17);
                if (this.f381539f != null && iD1 > 0) {
                    this.f179179b.post(new w2(this, new Integer[]{Integer.valueOf((int) ((i18 * 100.0f) / iD1))}));
                }
                i17 = gZIPInputStream.read(bArr);
                i18 += i17;
            }
            m2.j("MicroMsg.MailHttpDownloadFileTask", "fileLength %d, totalRead %d", Integer.valueOf(iD1), Integer.valueOf(i18));
            f2VarD.disconnect();
            gZIPInputStream.close();
            bufferedOutputStream.close();
            return bundle;
        } catch (Throwable th9) {
            th = th9;
            f2Var = gZIPInputStream;
            r66 = f2Var;
            f2Var = f2VarD;
            if (f2Var != null) {
                f2Var.disconnect();
            }
            if (r66 != 0) {
                r66.close();
            }
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
            throw th;
        }
    }
}
