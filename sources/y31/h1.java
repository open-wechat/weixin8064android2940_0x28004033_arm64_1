package y31;

import android.content.Context;
import android.text.SpannableString;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WAPhoneAuthActionLogStruct;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import h21.f5;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import lb1.j2;

/* loaded from: classes8.dex */
public class h1 extends lb1.v {
    @Override // lb1.v, lb1.g0
    public void Bb(Context context, di5.l lVar) {
        tw4.e1.K(context, false, context.getString(R.string.m1), context.getString(R.string.m2), context.getString(R.string.m9), context.getString(R.string.sg), new f1(this, context, lVar), new g1(this, lVar), R.color.su, R.color.su);
    }

    @Override // lb1.v, lb1.g0
    public void D5(j2 j2Var) {
        WAPhoneAuthActionLogStruct wAPhoneAuthActionLogStruct = new WAPhoneAuthActionLogStruct();
        wAPhoneAuthActionLogStruct.f59059d = j2Var.f297169a;
        wAPhoneAuthActionLogStruct.f59060e = j2Var.f297170b;
        wAPhoneAuthActionLogStruct.f59061f = j2Var.f297171c;
        wAPhoneAuthActionLogStruct.f59062g = j2Var.f297172d;
        wAPhoneAuthActionLogStruct.f59063h = j2Var.f297173e;
        wAPhoneAuthActionLogStruct.f59064i = j2Var.f297174f;
        wAPhoneAuthActionLogStruct.f59065j = j2Var.f297175g;
        wAPhoneAuthActionLogStruct.f59066k = j2Var.f297176h;
        wAPhoneAuthActionLogStruct.f59067l = j2Var.f297177i;
        wAPhoneAuthActionLogStruct.f59068m = j2Var.f297178j;
        wAPhoneAuthActionLogStruct.f59069n = j2Var.f297179k;
        wAPhoneAuthActionLogStruct.f59070o = j2Var.f297180l;
        long j16 = j2Var.f297193y;
        wAPhoneAuthActionLogStruct.f59071p = j16;
        wAPhoneAuthActionLogStruct.f59072q = j2Var.f297182n;
        wAPhoneAuthActionLogStruct.f59073r = j2Var.f297183o;
        wAPhoneAuthActionLogStruct.f59074s = j2Var.f297184p;
        wAPhoneAuthActionLogStruct.f59075t = j2Var.f297185q;
        wAPhoneAuthActionLogStruct.f59076u = j2Var.f297186r;
        wAPhoneAuthActionLogStruct.f59077v = j2Var.f297187s;
        wAPhoneAuthActionLogStruct.f59078w = j2Var.f297188t;
        wAPhoneAuthActionLogStruct.f59079x = j2Var.f297189u;
        wAPhoneAuthActionLogStruct.f59080y = j2Var.f297190v;
        wAPhoneAuthActionLogStruct.f59081z = j2Var.f297191w;
        wAPhoneAuthActionLogStruct.A = j2Var.f297192x;
        wAPhoneAuthActionLogStruct.B = j16;
        wAPhoneAuthActionLogStruct.C = j2Var.f297194z;
        wAPhoneAuthActionLogStruct.D = wAPhoneAuthActionLogStruct.b("appid", j2Var.A, true);
        wAPhoneAuthActionLogStruct.E = wAPhoneAuthActionLogStruct.b("phoneNumber", j2Var.B, true);
        wAPhoneAuthActionLogStruct.k();
    }

    @Override // lb1.v, lb1.g0
    public void h6(Context context) {
        if (context instanceof MMActivity) {
            ((MMActivity) context).hideVKB();
        }
    }

    @Override // lb1.v, lb1.g0
    public SpannableString k9(Context context, String str, String str2) {
        String string = context.getString(R.string.a3i);
        String str3 = String.format(context.getString(R.string.a3j), string);
        f5 f5Var = new f5();
        f5Var.f258179a = str;
        f5Var.f258189k = str2;
        f5Var.f258188j = 8;
        WxaExposedParams wxaExposedParamsA = f5Var.a();
        String str4 = l9.f79361d;
        String str5 = wxaExposedParamsA.f73056d;
        String str6 = "";
        if (x8.K0(str5)) {
            m2.e("MicroMsg.AppBrandUrlBuilders", "buildExposeUrl fail, null or nil appId", null);
        } else {
            try {
                String str7 = l9.f79362e;
                Object[] objArr = new Object[5];
                objArr[0] = str5;
                String str8 = wxaExposedParamsA.f73066q;
                if (str8 == null) {
                    str8 = "";
                }
                objArr[1] = URLEncoder.encode(str8, rv.f32703b);
                objArr[2] = Integer.valueOf(wxaExposedParamsA.f73065p);
                objArr[3] = Integer.valueOf(x8.o1(Integer.valueOf(wxaExposedParamsA.f73062m), -1));
                objArr[4] = Integer.valueOf(x8.o1(Integer.valueOf(wxaExposedParamsA.f73063n), -1));
                str6 = String.format(str7, objArr);
            } catch (UnsupportedEncodingException unused) {
                m2.e("MicroMsg.AppBrandUrlBuilders", "buildExposeUrl encode fail, invalid arguments", null);
            }
        }
        a aVar = new a(str6);
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(aVar, str3.indexOf(string), str3.indexOf(string) + string.length(), 18);
        return spannableString;
    }
}
