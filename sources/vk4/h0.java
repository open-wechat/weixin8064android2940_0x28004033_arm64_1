package vk4;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public long f384003a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f384005c;

    /* renamed from: d, reason: collision with root package name */
    public int f384006d;

    /* renamed from: e, reason: collision with root package name */
    public int f384007e;

    /* renamed from: b, reason: collision with root package name */
    public String f384004b = "";

    /* renamed from: f, reason: collision with root package name */
    public String f384008f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f384009g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f384010h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f384011i = -1;

    public final void a(int i16) {
        if (this.f384011i > 0) {
            return;
        }
        this.f384011i = i16;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f384003a;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 86400000) {
            jCurrentTimeMillis = 0;
        }
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[10];
        objArr[0] = ba.a(this.f384004b);
        String str = this.f384004b;
        String str2 = "";
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("__biz");
                long jU = x8.U(uri.getQueryParameter("mid"), 0L);
                int iO = x8.O(uri.getQueryParameter("idx"), 0);
                if (!x8.K0(queryParameter) && jU >= 0) {
                    str2 = "id://local/i.html?__biz=" + queryParameter + "&mid=" + jU + "&idx=" + iO;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewLongClickReportHelper", "getUrlId ex " + e16.getMessage(), null);
            }
        }
        objArr[1] = str2;
        objArr[2] = Integer.valueOf(this.f384005c ? 1 : 0);
        objArr[3] = Integer.valueOf(this.f384006d);
        objArr[4] = Integer.valueOf(this.f384007e);
        objArr[5] = Long.valueOf(jCurrentTimeMillis);
        objArr[6] = ba.a(this.f384008f);
        objArr[7] = this.f384009g;
        objArr[8] = Integer.valueOf(i16);
        objArr[9] = this.f384010h;
        fVar.c(19208, objArr);
    }
}
