package j01;

import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.k2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f275263d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity appCompatActivity) {
        super(1);
        this.f275263d = appCompatActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Button it = (Button) obj;
        o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        AppCompatActivity appCompatActivity = this.f275263d;
        sb6.append(appCompatActivity.getString(R.string.gi2));
        sb6.append(k2.d());
        String string = sb6.toString();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        intent.putExtra("KRightBtn", true);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(appCompatActivity, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        return f0.f319900a;
    }
}
