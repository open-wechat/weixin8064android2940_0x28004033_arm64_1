package wg3;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

/* loaded from: classes6.dex */
public class b implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws MalformedURLException {
        Bundle bundle = (Bundle) obj;
        try {
            String string = bundle.getString("download_url", "");
            m2.j("MicroMsg.DownloadMailApkTask", "download, url %s, md5 %s", string, bundle.getString("download_md5", ""));
            URL url = new URL(string);
            new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://wx.mail.qq.com/list/readtemplate?name=wxplugin_push.html");
            oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
            rVar.a(new IPCLong(-1L));
        } catch (Exception e16) {
            rVar.a(new IPCLong(-1L));
            m2.e("MicroMsg.DownloadMailApkTask", "dz[download qq mail error:%s]", e16.toString());
            m2.n("MicroMsg.DownloadMailApkTask", e16, "", new Object[0]);
        }
    }
}
