package com.tencent.mm.sandbox.monitor;

import com.tencent.mm.app.h4;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;
import vn.q;

/* loaded from: classes11.dex */
public class n implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f181822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f181823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f181824f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f181825g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PByteArray f181826h;

    public n(int i16, String str, String str2, String str3, PByteArray pByteArray) {
        this.f181822d = i16;
        this.f181823e = str;
        this.f181824f = str2;
        this.f181825g = str3;
        this.f181826h = pByteArray;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MMBugReporter";
    }

    @Override // java.lang.Runnable
    public void run() {
        h4.a(32);
        String str = "https://" + a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("support.weixin.qq.com", "support.weixin.qq.com");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("/cgi-bin/mmsupport-bin/stackreport?version=");
        sb6.append(Integer.toHexString(lf.f366626g));
        sb6.append("&devicetype=");
        sb6.append(q.f384892a);
        sb6.append("&filelength=");
        sb6.append(this.f181822d);
        sb6.append("&sum=");
        sb6.append(this.f181823e);
        sb6.append("&reporttype=1&NewReportType=");
        sb6.append(x8.q1((Integer) f.f181809a.get(this.f181824f)));
        String str2 = this.f181825g;
        if (str2 != null && !str2.isEmpty()) {
            sb6.append("&username=");
            sb6.append(str2);
        }
        m2.j("MicroMsg.MMBugReporter", "full url = " + sb6.toString(), null);
        String string = sb6.toString();
        PByteArray pByteArray = this.f181826h;
        boolean zA = m.a(string, pByteArray.value);
        if (!zA && !(zA = m.a(string, pByteArray.value))) {
            zA = m.a(string.replace("https://", "http://"), pByteArray.value);
        }
        if (zA) {
            h4.a(33);
        } else {
            h4.a(34);
        }
    }
}
