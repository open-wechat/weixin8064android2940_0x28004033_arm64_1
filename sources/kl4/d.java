package kl4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import rg0.j1;
import tq4.lf;
import vn.q;
import vn.w0;

/* loaded from: classes9.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelabAppInfoUI f291329d;

    public d(WelabAppInfoUI welabAppInfoUI) {
        this.f291329d = welabAppInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws UnsupportedEncodingException {
        WelabAppInfoUI welabAppInfoUI = this.f291329d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            int iH = j1.b().h();
            String strEncode = URLEncoder.encode(lf.f366623d, ProtocolPackage.ServerEncoding);
            String strEncode2 = URLEncoder.encode("" + x8.j0(), ProtocolPackage.ServerEncoding);
            String strEncode3 = URLEncoder.encode(w0.g(true), ProtocolPackage.ServerEncoding);
            String strEncode4 = URLEncoder.encode(lf.f366621b, ProtocolPackage.ServerEncoding);
            String strEncode5 = URLEncoder.encode(lf.f366622c, ProtocolPackage.ServerEncoding);
            String strEncode6 = URLEncoder.encode(q.f384896e, ProtocolPackage.ServerEncoding);
            j1.b();
            String strEncode7 = URLEncoder.encode(rg0.m.e(), ProtocolPackage.ServerEncoding);
            String strEncode8 = URLEncoder.encode(x8.i0(a3.f181960a), ProtocolPackage.ServerEncoding);
            StringBuilder sb6 = new StringBuilder("&uin=");
            sb6.append(iH);
            sb6.append("&deviceName=");
            sb6.append(strEncode);
            sb6.append("&timeZone=");
            sb6.append(strEncode2);
            sb6.append("&imei=");
            sb6.append(strEncode3);
            sb6.append("&deviceBrand=");
            sb6.append(strEncode4);
            sb6.append("&deviceModel=");
            sb6.append(strEncode5);
            sb6.append("&ostype=");
            sb6.append(strEncode6);
            sb6.append("&clientSeqID=");
            sb6.append(strEncode7);
            sb6.append("&signature=");
            sb6.append(strEncode8);
            sb6.append("&scene=");
            sb6.append(x8.K0("") ? 0 : 1);
            String string = sb6.toString();
            String str = (("https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=feedback/index") + "&from=" + URLEncoder.encode(welabAppInfoUI.f177888f.field_expId + "|" + welabAppInfoUI.f177887e) + "&version=" + lf.f366626g + "&rev=" + String.valueOf(z.f182620e).trim() + "&lang=" + k2.f(a3.f181960a) + "&" + string) + "#/comment/4134";
            Intent intent = new Intent();
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", str);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "\u610f\u89c1\u53cd\u9988");
            intent.putExtra("neverGetA8Key", true);
            intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            oq4.l.j(welabAppInfoUI, "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (UnsupportedEncodingException e16) {
            m2.e("WelabAppInfoUI", "[oneliang]UnsupportedEncodingException:%s", e16.getMessage());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
