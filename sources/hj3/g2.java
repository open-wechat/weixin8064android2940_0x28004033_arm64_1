package hj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.ui.gk;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import q90.t4;
import r90.p4;

/* loaded from: classes6.dex */
public final class g2 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f262179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(Context context) throws Throwable {
        WxUdrResource wxUdrResourceMa;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlinx.coroutines.y0.b();
        View.inflate(context, R.layout.dxr, this);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.s_e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(getSpannableString());
        View viewFindViewById2 = findViewById(R.id.s_d);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setText(context.getString(R.string.n2q));
        View viewFindViewById3 = findViewById(R.id.s_c);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f262179d = (LinearLayout) viewFindViewById3;
        com.tencent.mm.udr.e0 e0Var = (com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class);
        ArrayList<bj3.e> arrayList = null;
        if (e0Var != null && (wxUdrResourceMa = ((com.tencent.mm.udr.r0) e0Var).ma("ilinkres_806b4baf", "SecondCutPromotionItems")) != null) {
            m2.j("UDRSecondCutPromotionItems", "Resource info: %s", wxUdrResourceMa.toString());
            String str = wxUdrResourceMa.postPath;
            if (str == null) {
                m2.e("UDRSecondCutPromotionItems", "resource.postPath is null", null);
            } else {
                r6 r6Var = new r6(str, "resource");
                if (r6Var.m() && r6Var.w()) {
                    String strK = e8.k("config.json", false, true);
                    z7 z7Var = r6Var.f199852d;
                    if (strK != null && !strK.isEmpty()) {
                        String str2 = z7Var.f199965f;
                        z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
                    }
                    z2 z2VarO = a3.f199467a.o(z7Var, null);
                    if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                        try {
                            String strN = w6.N(z7Var.toString());
                            String str3 = k2.l() ? "description_zh_Hans" : k2.m() ? "description_zh_Hant" : "description_en";
                            try {
                                JSONArray jSONArray = new JSONArray(strN);
                                ArrayList arrayList2 = new ArrayList();
                                ys4.c.d(jSONArray, new bj3.f(r6Var, str3, arrayList2));
                                arrayList = arrayList2;
                            } catch (ClassCastException e16) {
                                m2.e("UDRSecondCutPromotionItems", "ClassCastException: " + e16.getMessage(), null);
                            } catch (JSONException e17) {
                                m2.e("UDRSecondCutPromotionItems", "Parse config json error: " + e17.getMessage(), null);
                            }
                        } catch (IOException unused) {
                            m2.e("UDRSecondCutPromotionItems", "Read config file %s failed", z7Var.toString());
                        }
                    } else {
                        m2.s("UDRSecondCutPromotionItems", "Config file doesn't exist", null);
                    }
                }
            }
        }
        LinearLayout linearLayout = this.f262179d;
        if (arrayList == null) {
            Context context2 = linearLayout.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            kj3.q qVar = new kj3.q(context2);
            qVar.a(R.raw.icons_outlined_giff_effect_on, R.string.n0u);
            linearLayout.addView(qVar);
            Context context3 = linearLayout.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            kj3.q qVar2 = new kj3.q(context3);
            qVar2.a(R.raw.icons_outlined_crop, R.string.n0t);
            linearLayout.addView(qVar2);
            Context context4 = linearLayout.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            kj3.q qVar3 = new kj3.q(context4);
            qVar3.a(R.raw.icons_outlined_clock_1_0, R.string.n0s);
            linearLayout.addView(qVar3);
        } else {
            for (bj3.e eVar : arrayList) {
                Context context5 = getContext();
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                kj3.q qVar4 = new kj3.q(context5);
                String iconPath = eVar.f16517a;
                kotlin.jvm.internal.o.g(iconPath, "iconPath");
                String text = eVar.f16518b;
                kotlin.jvm.internal.o.g(text, "text");
                ((gj0.b) kk3.w0.f291013a.h(iconPath)).c(qVar4.f290651d);
                qVar4.f290652e.setText(text);
                linearLayout.addView(qVar4);
            }
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(this, "video_edit_other_miaojian_jump");
        aVar.ae(this, 32, 32337);
        aVar.Wd(this, "post_session_id", ((t4) ((p4) bv4.n0.c(p4.class))).fa());
    }

    private final SpannableString getSpannableString() throws Resources.NotFoundException {
        String strR = is4.a.r(getContext(), R.string.n2r);
        SpannableString spannableString = new SpannableString(strR);
        kotlin.jvm.internal.o.d(strR);
        int iH = wk5.n0.H(strR, '~', 0, false, 6, null);
        int iL = wk5.n0.L(strR, '~', 0, false, 6, null);
        if (iH != -1 && iH != iL) {
            f2 f2Var = new f2(is4.a.h(getContext(), R.dimen.aih) / 2);
            int i16 = iH + 1;
            spannableString.setSpan(f2Var, iH, i16, 17);
            spannableString.setSpan(f2Var, iL, iL + 1, 17);
            Drawable drawableE = gk.e(getContext(), R.raw.icons_outlined_miaojian, -16777216);
            int iH2 = is4.a.h(getContext(), R.dimen.f36509cq);
            drawableE.setBounds(0, 0, iH2, iH2);
            spannableString.setSpan(new e2(drawableE), iH, i16, 33);
        }
        return spannableString;
    }
}
