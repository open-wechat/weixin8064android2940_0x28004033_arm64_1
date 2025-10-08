package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.stub.ReadMailProxy;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f16151d;

    public x2(MailWebViewUI mailWebViewUI) {
        this.f16151d = mailWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = MailWebViewUI.f145694m;
        MailWebViewUI mailWebViewUI = this.f16151d;
        String stringExtra = mailWebViewUI.getIntent().getStringExtra("uri");
        String[] stringArrayExtra = mailWebViewUI.getIntent().getStringArrayExtra("params");
        HashMap map = new HashMap();
        for (int i17 = 0; i17 < stringArrayExtra.length; i17++) {
            int iIndexOf = stringArrayExtra[i17].indexOf("=");
            map.put(stringArrayExtra[i17].substring(0, iIndexOf), stringArrayExtra[i17].substring(iIndexOf + 1));
        }
        mailWebViewUI.f145696f = mailWebViewUI.getIntent().getStringExtra("baseurl");
        String stringExtra2 = mailWebViewUI.getIntent().getStringExtra(oa.b.METHOD);
        boolean z16 = x8.f182599a;
        if (stringExtra2 == null) {
            stringExtra2 = "get";
        }
        if (stringExtra2.length() == 0 || stringExtra == null || stringExtra.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQMail.WebViewUI", "doSend invalid argument.", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("qqmail_httpoptions_expired", false);
        bundle.putBoolean("qqmail_httpoptions_needcache", true);
        bundle.putBoolean("qqmail_httpoptions_needparse", false);
        try {
            boolean zEquals = stringExtra2.equals("get");
            ug3.j jVar = mailWebViewUI.f145698h;
            or4.k kVar = mailWebViewUI.f145699i;
            if (zEquals) {
                ((Long) new ReadMailProxy(kVar, jVar).REMOTE_CALL("get", stringExtra, map, bundle)).longValue();
            } else {
                ((Long) new ReadMailProxy(kVar, jVar).REMOTE_CALL("post", stringExtra, map, bundle)).longValue();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.QQMail.WebViewUI", "get/post, method = %s, ex = %s", stringExtra2, e16.getMessage());
        }
    }
}
