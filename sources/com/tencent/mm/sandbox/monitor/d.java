package com.tencent.mm.sandbox.monitor;

import com.tencent.mm.app.h4;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import tq4.lf;
import vn.q;

/* loaded from: classes11.dex */
public class d implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f181803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f181804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f181805f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f181806g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PByteArray f181807h;

    public d(int i16, String str, String str2, String str3, PByteArray pByteArray) {
        this.f181803d = i16;
        this.f181804e = str;
        this.f181805f = str2;
        this.f181806g = str3;
        this.f181807h = pByteArray;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "CrashUpload_upload";
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, IOException {
        h4.a(32);
        boolean z16 = false;
        String str = "https://" + a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("support.weixin.qq.com", "support.weixin.qq.com");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("/cgi-bin/mmsupport-bin/stackreport?version=");
        sb6.append(Integer.toHexString(lf.f366626g));
        sb6.append("&devicetype=");
        sb6.append(q.f384892a);
        sb6.append("&filelength=");
        sb6.append(this.f181803d);
        sb6.append("&sum=");
        sb6.append(this.f181804e);
        sb6.append("&reporttype=1&NewReportType=");
        sb6.append(x8.q1((Integer) f.f181809a.get(this.f181805f)));
        String str2 = this.f181806g;
        if (str2 != null && !str2.equals("")) {
            sb6.append("&username=");
            sb6.append(str2);
        }
        try {
            if (x8.O(qy1.d.g().j("clicfg_crash_upload_retry_open_v2", "1", false, true), 0) == 1) {
                z16 = true;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.CrashUpload", "get retry x error" + sb6.toString(), null);
            m2.n("MicroMsg.CrashUpload", e16, "", new Object[0]);
        }
        String string = sb6.toString();
        PByteArray pByteArray = this.f181807h;
        boolean zA = f.a(string, pByteArray.value);
        if (!zA && z16 && !(zA = f.a(string, pByteArray.value))) {
            zA = f.a(string.replace("https://", "http://"), pByteArray.value);
        }
        if (zA) {
            h4.a(33);
        } else {
            h4.a(34);
        }
    }
}
