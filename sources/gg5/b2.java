package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

/* loaded from: classes6.dex */
public class b2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable_test_base_config", false);
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (booleanQueryParameter) {
            y3.g("https://dldir1v6.qq.com/weixin/android/wxweb/updateConfig_test.xml");
            SharedPreferences.Editor editorEdit = x3.h("UPDATEINFOTAG").edit();
            editorEdit.putLong("nLastFetchConfigTime", 0L);
            editorEdit.commit();
            eg5.o.V().a();
            eg5.p.T().a();
        } else {
            y3.g("");
            SharedPreferences.Editor editorEdit2 = x3.h("UPDATEINFOTAG").edit();
            editorEdit2.putLong("nLastFetchConfigTime", 0L);
            editorEdit2.commit();
            eg5.o.V().a();
            eg5.p.T().a();
        }
        return wf5.a.b();
    }
}
