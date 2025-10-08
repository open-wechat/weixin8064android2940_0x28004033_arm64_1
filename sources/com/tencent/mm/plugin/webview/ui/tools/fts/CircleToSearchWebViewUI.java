package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CircleToSearchClient2WebEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class CircleToSearchWebViewUI extends MMFTSSOSHomeWebViewUI {

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.fts.CircleToSearchWebViewUI$1 */
    class AnonymousClass1 extends IListener<CircleToSearchClient2WebEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1728345878;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            dl.y2 y2Var;
            CircleToSearchClient2WebEvent circleToSearchClient2WebEvent = (CircleToSearchClient2WebEvent) iEvent;
            CircleToSearchWebViewUI circleToSearchWebViewUI = CircleToSearchWebViewUI.this;
            try {
                y2Var = circleToSearchClient2WebEvent.f51406g;
            } catch (JSONException unused) {
            }
            if (y2Var != null && y2Var.f214621a == circleToSearchWebViewUI.f174208g4) {
                HashMap map = new HashMap();
                map.put("event", y2Var.f214622b);
                map.put("data", new JSONObject(y2Var.f214623c));
                circleToSearchWebViewUI.b9(new s0(this, map));
                return true;
            }
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public void g9() {
        super.g9();
        String stringExtra = getIntent().getStringExtra("key_circle_search_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        CircleToSearchClient2WebEvent circleToSearchClient2WebEvent = new CircleToSearchClient2WebEvent();
        int i16 = this.f174208g4;
        dl.y2 y2Var = circleToSearchClient2WebEvent.f51406g;
        y2Var.f214621a = i16;
        y2Var.f214622b = APMidasPluginInfo.LAUNCH_INTERFACE_INIT;
        y2Var.f214623c = stringExtra;
        circleToSearchClient2WebEvent.e();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dyr;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new AnonymousClass1(this).alive();
    }
}
