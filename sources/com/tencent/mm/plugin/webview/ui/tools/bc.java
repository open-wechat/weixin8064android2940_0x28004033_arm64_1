package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class bc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f173942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173943b;

    public bc(WebViewUI webViewUI, Intent intent) {
        this.f173943b = webViewUI;
        this.f173942a = intent;
    }

    @Override // tq1.a
    public Map b(String str) {
        String stringExtra;
        String stringExtra2 = "";
        HashMap map = new HashMap();
        if (!"page_out".equals(str)) {
            return map;
        }
        WebViewUI webViewUI = this.f173943b;
        map.put("web_currenturl", webViewUI.t7());
        map.put("web_geta8keyscene", Integer.valueOf(webViewUI.getIntent().getIntExtra("geta8key_scene", 0)));
        map.put("web_publisher", webViewUI.getIntent().getStringExtra("srcUsername"));
        map.put("web_nickname", webViewUI.getIntent().getStringExtra("srcDisplayname"));
        map.put("web_username", webViewUI.getIntent().getStringExtra("geta8key_username"));
        map.put("web_publisherid", webViewUI.getIntent().getStringExtra("KPublisherId"));
        try {
            stringExtra = webViewUI.getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String stringExtra3 = this.f173942a.getStringExtra("webpageTitle");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra == null) {
                stringExtra = stringExtra3;
            }
            try {
                stringExtra2 = webViewUI.getIntent().getStringExtra("share_report_pre_msg_desc");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            stringExtra = "";
        }
        map.put("web_sharesourcetitle", stringExtra);
        map.put("web_sharesourcedesc", stringExtra2);
        return map;
    }
}
