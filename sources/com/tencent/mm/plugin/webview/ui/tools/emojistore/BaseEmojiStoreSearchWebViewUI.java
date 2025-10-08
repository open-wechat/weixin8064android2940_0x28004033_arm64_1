package com.tencent.mm.plugin.webview.ui.tools.emojistore;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.Menu;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.l7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.tools.v2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import fk4.a;
import fk4.b;
import fk4.c;
import fk4.d;
import fk4.e;
import gj4.m;
import gj4.x2;
import gj4.z1;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class BaseEmojiStoreSearchWebViewUI extends WebViewUI implements j7 {

    /* renamed from: q3, reason: collision with root package name */
    public k7 f174084q3;

    /* renamed from: r3, reason: collision with root package name */
    public String f174085r3;

    /* renamed from: s3, reason: collision with root package name */
    public int f174086s3;

    /* renamed from: t3, reason: collision with root package name */
    public boolean f174087t3;

    /* renamed from: u3, reason: collision with root package name */
    public boolean f174088u3 = true;

    /* renamed from: v3, reason: collision with root package name */
    public int f174089v3;

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void D7(int i16, Bundle bundle) {
        m2.j("MicroMsg.emoji.BaseEmojiStoreSearchWebViewUI", "handleEmojiStoreAction action:%d", Integer.valueOf(i16));
        switch (i16) {
            case CodecError.RESET_CODECEXCEPTION /* 80001 */:
                String string = bundle.getString("emoji_store_json_data");
                boolean z16 = bundle.getBoolean("emoji_store_new_query", true);
                String string2 = bundle.getString("emoji_store_page_buf");
                long j16 = bundle.getLong("emoji_store_search_id");
                m mVar = this.f173806x0;
                if (!mVar.f247431i) {
                    m2.e("MicroMsg.JsApiHandler", "onEmojiStoreGetSearchData fail, not ready", null);
                    break;
                } else {
                    m2.j("MicroMsg.JsApiHandler", "onEmojiStoreGetSearchData success, ready", null);
                    HashMap map = new HashMap();
                    map.put("json", string);
                    map.put("newQuery", Boolean.valueOf(z16));
                    map.put("nextPageBuffer", string2);
                    mVar.O = j16;
                    String strC = x2.c("getSearchEmotionDataCallBack", map, mVar.f247439q, mVar.f247440r);
                    m2.j("MicroMsg.JsApiHandler", "event:%s", strC);
                    x3.h(new z1(mVar, strC));
                    break;
                }
            case 80002:
                this.f173806x0.D(true);
                break;
            default:
                super.D7(i16, bundle);
                break;
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        v2 v2Var = this.f174084q3.f197215h;
        if (v2Var != null) {
            v2Var.c();
        }
        showVKB();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (this.f174088u3 && x8.K0(str)) {
            this.f174088u3 = false;
            if (!this.f174087t3) {
                x3.i(new c(this), 500L);
                return;
            }
            v2 v2Var = this.f174084q3.f197215h;
            if (v2Var != null) {
                v2Var.c();
            }
            showVKB();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean Q7() {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public c3 U6() {
        c3 c3VarU6 = super.U6();
        c3VarU6.D(new e(this, null));
        return c3VarU6;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void a8() {
        finish();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean f8() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a8t;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        if (str != null) {
            str = str.trim();
        }
        this.f174085r3 = str;
        if (!x8.K0(str)) {
            this.f174085r3 = str;
            this.F2.post(new d(this));
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.f174086s3);
            bundle.putString("nextPageBuffer", "");
            bundle.putString("keyword", this.f174085r3);
            bundle.putInt("webview_instance_id", hashCode());
            bundle.putLong("searchID", this.f173806x0.O);
            try {
                v0 v0Var = this.B1;
                if (v0Var != null) {
                    v0Var.A6(1, bundle);
                } else {
                    m2.e("MicroMsg.emoji.BaseEmojiStoreSearchWebViewUI", "invoker should not be null", null);
                }
            } catch (RemoteException e16) {
                m2.n("MicroMsg.emoji.BaseEmojiStoreSearchWebViewUI", e16, "doSearch", new Object[0]);
            }
        }
        hideVKB();
        g0.INSTANCE.c(13054, Integer.valueOf(this.f174089v3), 1, x8.K0(str) ? "" : str.replace(",", " "));
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void o8() throws InterruptedException {
        super.o8();
        this.f174085r3 = getIntent().getStringExtra("keyword");
        this.f174086s3 = getIntent().getIntExtra("type", 0);
        this.f174087t3 = getIntent().getBooleanExtra("showkeyboard", false);
        this.f174089v3 = getIntent().getIntExtra("sence", 0);
        this.f173760g.setOnTouchListener(new a(this));
        k7 k7Var = new k7();
        this.f174084q3 = k7Var;
        addSearchMenu(true, k7Var);
        this.f174084q3.c(false);
        this.f174084q3.f197216i = this;
        showOptionMenu(false);
        l7 l7Var = this.P2;
        if (l7Var != null) {
            l7Var.e(true);
        }
        this.f173760g.setOnLongClickListener(new b(this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        k7 k7Var = this.f174084q3;
        if (k7Var == null) {
            return true;
        }
        k7Var.j(this, menu);
        this.f174084q3.q(getString(R.string.bxt));
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onDestroy();
    }
}
