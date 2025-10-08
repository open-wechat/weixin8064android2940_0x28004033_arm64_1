package com.tencent.xweb;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.rtmp.TXLiveConstants;
import gg5.w3;
import org.json.JSONStringer;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class x2 {

    /* renamed from: a, reason: collision with root package name */
    public int f204611a;

    /* renamed from: b, reason: collision with root package name */
    public String f204612b;

    /* renamed from: c, reason: collision with root package name */
    public String f204613c;

    /* renamed from: d, reason: collision with root package name */
    public String f204614d;

    /* renamed from: e, reason: collision with root package name */
    public String f204615e;

    /* renamed from: f, reason: collision with root package name */
    public String f204616f;

    /* renamed from: g, reason: collision with root package name */
    public String f204617g;

    /* renamed from: h, reason: collision with root package name */
    public int f204618h;

    /* renamed from: i, reason: collision with root package name */
    public long f204619i;

    /* renamed from: j, reason: collision with root package name */
    public int f204620j;

    /* renamed from: k, reason: collision with root package name */
    public String f204621k;

    /* renamed from: l, reason: collision with root package name */
    public final WebView f204622l;

    public x2(int i16, int i17, WebView webView) {
        this.f204611a = i16;
        this.f204618h = i17;
        this.f204622l = webView;
    }

    public String toString() {
        WebView webView = this.f204622l;
        boolean z16 = false;
        if (webView != null && webView.v(2002)) {
            if (TextUtils.isEmpty(this.f204613c)) {
                w3.c("XWebScript", "checkValid failed jsSrcValue invalid = " + this.f204613c);
            } else if (TextUtils.isEmpty(this.f204612b)) {
                w3.c("XWebScript", "checkValid failed jsSrcKind invalid = " + this.f204612b);
            } else if (this.f204611a >= 0) {
                long j16 = this.f204619i;
                if (j16 != 0 && this.f204620j <= 0) {
                    w3.c("XWebScript", "checkValid failed bufferSize invalid = " + this.f204620j);
                } else if (this.f204620j != 0 && j16 == 0) {
                    w3.c("XWebScript", "checkValid failed bufferAddr invalid = " + this.f204619i);
                } else if (TextUtils.isEmpty(this.f204617g) || webView.v(2008)) {
                    z16 = true;
                } else {
                    w3.c("XWebScript", "not support jsparam as file path, apk ver = " + XWalkEnvironment.d());
                }
            } else {
                w3.c("XWebScript", "checkValid failed compile mode invalid = " + this.f204611a);
            }
        }
        if (!z16) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("//XWEB_SCRIPT:");
        JSONStringer jSONStringer = new JSONStringer();
        try {
            if (webView.v(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION)) {
                this.f204618h |= 2048;
            }
            JSONStringer jSONStringerValue = jSONStringer.object().key("compile_mode").value(this.f204611a).key("cache_option").value(this.f204618h).key("js_src_kind").value(this.f204612b).key("js_src").value(this.f204613c);
            if (!TextUtils.isEmpty(this.f204614d)) {
                jSONStringerValue = jSONStringerValue.key("cache_key").value(this.f204614d);
            }
            if (!TextUtils.isEmpty(this.f204615e)) {
                jSONStringerValue = jSONStringerValue.key("append_script").value(this.f204615e);
            }
            if (!TextUtils.isEmpty(this.f204617g)) {
                jSONStringerValue = jSONStringerValue.key("js_param_kind").value(ConstantsKinda.INTENT_LITEAPP_PATH).key("js_param").value(this.f204617g);
            } else if (this.f204619i != 0 && this.f204620j != 0) {
                jSONStringerValue = jSONStringerValue.key("js_param_kind").value("buffer").key("js_param").value(Long.toHexString(this.f204619i)).key("js_param_length").value(this.f204620j);
            }
            if (!TextUtils.isEmpty(this.f204621k)) {
                jSONStringerValue = jSONStringerValue.key("js_filename").value(this.f204621k);
            }
            jSONStringerValue.endObject();
            sb6.append(jSONStringerValue.toString());
            if (webView != null && webView.v(2004)) {
                sb6.append("XWEB_SCRIPT_END\n\r" + this.f204616f);
            }
        } catch (Throwable th6) {
            w3.d("XWebScript", "xweb script create failed, error", th6);
        }
        return sb6.toString();
    }
}
