package kk4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.m7;
import com.tencent.mm.plugin.webview.ui.tools.widget.w3;
import com.tencent.mm.plugin.webview.ui.tools.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gl.d4;
import java.util.Map;

/* loaded from: classes6.dex */
public class n extends w3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f291074e;

    public n(q qVar) {
        this.f291074e = qVar;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        q qVar = this.f291074e;
        m2.j("MicroMsg.GameFloatWebView", "closeWindow", null);
        try {
            qVar.f291082d.removeView(qVar.f291081c);
            qVar.a();
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        int i17;
        m2.j("MicroMsg.GameFloatWebView", "game float invokeAsResult, actionCode = " + i16, null);
        Bundle bundle2 = new Bundle();
        int i18 = 1;
        q qVar = this.f291074e;
        if (i16 == 18) {
            s0 s0Var = qVar.f291083e;
            bundle2.putString("KPublisherId", s0.f291099a);
            s0 s0Var2 = qVar.f291083e;
            String str = s0.f291100b;
            int i19 = s0.f291101c;
            qVar.getClass();
            if (i19 != 0) {
                i18 = i19;
            } else if (str == null || str.length() <= 0) {
                i18 = 0;
            } else {
                v0 v0Var = qVar.f291084f;
                if (v0Var != null) {
                    try {
                        if (!v0Var.hb(str)) {
                            i17 = qVar.f291084f.w7(str) ? 7 : 8;
                        }
                        i18 = i17;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.GameFloatWebView", "getScene fail, ex = " + e16.getMessage(), null);
                    }
                }
            }
            m2.j("MicroMsg.GameFloatWebView", "KGetA8KeyScene = %s", Integer.valueOf(i18));
            bundle2.putInt("getA8KeyScene", i18);
        } else if (i16 == 37) {
            qVar.f291080b.runOnUiThread(new j(this, bundle.getString("show_kb_placeholder"), bundle.getInt("show_kb_max_length"), bundle.getInt("show_kb_show_remind_word_count")));
        } else if (i16 == 43) {
            qVar.f291080b.runOnUiThread(new l(this, bundle.getString("set_page_title_text"), z0.c(bundle.getString("set_page_title_color"), qVar.f291080b.getResources().getColor(R.color.f35427bl))));
        } else if (i16 == 79) {
            qVar.f291080b.runOnUiThread(new k(this, bundle2));
        } else if (i16 == 84) {
            CharSequence mMTitle = qVar.f291080b.getMMTitle();
            bundle2.putString("webview_current_url", null);
            bundle2.putString("webview_current_title", mMTitle != null ? mMTitle.toString() : "");
            bundle2.putString("webview_current_desc", "");
        } else if (i16 == 87) {
            p pVar = qVar.f291087i;
            boolean z16 = pVar.f177389v;
            String str2 = pVar.f177390w;
            Map map = pVar.f177391x;
            if (z16) {
                bundle2.putString("result", "not_return");
            } else {
                boolean z17 = x8.f182599a;
                bundle2.putString("full_url", str2 == null ? "" : str2);
                if (map == null || map.size() == 0) {
                    bundle2.putInt("set_cookie", 0);
                } else {
                    bundle2.putInt("set_cookie", 1);
                    for (String str3 : map.keySet()) {
                        com.tencent.xweb.d.g().b(str2 == null ? "" : str2, str3 + "=" + ((String) map.get(str3)));
                    }
                    com.tencent.xweb.d.g().flush();
                    Object[] objArr = new Object[1];
                    objArr[0] = com.tencent.xweb.d.g().a(str2 != null ? str2 : "");
                    m2.j("MicroMsg.GameFloatWebView", "cookies:%s", objArr);
                }
            }
        } else if (i16 == 95) {
            qVar.f291093o.f291108f.c(bundle);
            m2.j("MicroMsg.GameFloatWebView", "set game float page time data", null);
        } else if (i16 == 99) {
            s0 s0Var3 = qVar.f291083e;
            int i26 = s0.f291101c;
            bundle2.putInt("geta8key_scene", i26);
            m2.j("MicroMsg.GameFloatWebView", "Key value: getA8KeyScene(%d)", Integer.valueOf(i26));
        } else if (i16 == 101) {
            bundle.setClassLoader(GameWebViewUI.class.getClassLoader());
            Context context = qVar.f291079a;
            String string = bundle.getString("open_ui_with_webview_ui_plugin_name");
            String string2 = bundle.getString("open_ui_with_webview_ui_plugin_entry");
            Intent intentPutExtras = new Intent().putExtras(bundle.getBundle("open_ui_with_webview_ui_extras"));
            s0 s0Var4 = qVar.f291083e;
            oq4.l.j(context, string, string2, intentPutExtras.putExtra("KPublisherId", s0.f291099a), null);
        } else if (i16 == 6001) {
            boolean z18 = bundle.getBoolean("clear_webview_cache_clear_cookie", false);
            m2.j("MicroMsg.GameFloatWebView", "includeCookie = %b", Boolean.valueOf(z18));
            Intent intent = new Intent();
            intent.putExtra("tools_process_action_code_key", "com.tencent.mm.intent.ACTION_CLEAR_WEBVIEW_CACHE");
            intent.putExtra("tools_clean_webview_cache_ignore_cookie", z18);
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).getClass();
            com.tencent.mm.xwebutil.r0.a(intent);
        } else if (i16 == 53) {
            qVar.f291080b.runOnUiThread(new m(this, bundle));
        } else if (i16 == 54) {
            boolean z19 = bundle.getBoolean("add_shortcut_status");
            gj4.m mVar = qVar.f291085g;
            if (mVar != null) {
                mVar.z(z19);
            }
        } else if (i16 == 252) {
            qVar.f291089k.f64184o = 1;
            qVar.f291090l.f291031h = System.currentTimeMillis();
        } else if (i16 != 253) {
            switch (i16) {
                case CodecError.FLUSH_CODECEXCEPTION /* 90001 */:
                    String strA = com.tencent.xweb.d.g().a(null);
                    m2.j("MicroMsg.GameFloatWebView", "url = %s, cookie = %s", null, strA);
                    bundle2.putString("cookie", strA);
                    bundle2.putFloat(Constants.PARAM_DENSITY, is4.a.g(qVar.f291080b));
                    break;
                case 90002:
                    m7.f175628i.d(bundle.getString("traceid"), bundle.getString(d4.COL_USERNAME));
                    break;
                default:
                    m2.e("MicroMsg.GameFloatWebView", "undefine action code!!!", null);
                    break;
            }
        } else {
            qVar.f291090l.f291032i = System.currentTimeMillis();
        }
        return bundle2;
    }
}
