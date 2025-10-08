package bg4;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import tw4.e1;
import w95.b0;
import wq4.da0;
import wq4.qc;
import wq4.up3;
import wq4.wn4;

/* loaded from: classes10.dex */
public class n extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public g0 f15725c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f15726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15726d = rVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        qc qcVar = (qc) objArr[0];
        r rVar = this.f15726d;
        String string = rVar.f200444c.getString("key_req_serial", "");
        if (qcVar == null) {
            m2.s("MicroMsg.OpenECardProcess", "empty bank item", null);
            return false;
        }
        b0 b0Var = this.f390011b;
        b0Var.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
        String str = String.format("%s %s(%s)", qcVar.f408180d, qcVar.f408182f, qcVar.f408184h);
        rVar.f200444c.putInt("key_verify_scene", 1);
        b0Var.d(new ag4.h(r.F(rVar), string, qcVar.f408185i, qcVar.f408183g, qcVar.f408181e, rVar.G(), true, false, 1, str), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof ag4.h)) {
            return false;
        }
        this.f390011b.i(Exif.PARSE_EXIF_ERROR_CORRUPT);
        ag4.h hVar = (ag4.h) n1Var;
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0 && i17 == 0) {
            wn4 wn4Var = hVar.f3189f;
            if (wn4Var.f413563d == 0) {
                if (wn4Var.f413570n != null) {
                    m2.j("MicroMsg.OpenECardProcess", "show input alert", null);
                    up3 up3Var = hVar.f3189f.f413570n;
                    g0 g0Var = this.f15725c;
                    if (g0Var == null) {
                        View viewInflate = View.inflate(mMActivity, R.layout.f44819a52, null);
                        EditText editText = (EditText) viewInflate.findViewById(R.id.dg7);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.dg8);
                        textView.setClickable(true);
                        textView.setOnTouchListener(new w0(mMActivity));
                        if (!x8.K0(up3Var.f411836e)) {
                            editText.setHint(hVar.f3189f.f413570n.f411836e);
                        }
                        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                        aVar.f198315a = hVar.f3189f.f413570n.f411835d;
                        aVar.P = 4;
                        aVar.L = viewInflate;
                        if (!x8.K0(up3Var.f411840i)) {
                            aVar.f198338v = up3Var.f411840i;
                        }
                        if (!x8.K0(up3Var.f411839h)) {
                            aVar.f198339w = up3Var.f411839h;
                        }
                        aVar.E = new l(this, editText, hVar, textView);
                        aVar.Z = false;
                        aVar.A = false;
                        aVar.H = new m(this);
                        g0 g0Var2 = new g0(mMActivity, R.style.f50314wd);
                        g0Var2.e(aVar);
                        a0 a0Var = aVar.f198329m;
                        if (a0Var != null) {
                            a0Var.a(g0Var2.f198412r);
                        }
                        this.f15725c = g0Var2;
                        g(up3Var, textView);
                        this.f15725c.show();
                    } else {
                        g(up3Var, (TextView) g0Var.findViewById(R.id.dg8));
                    }
                } else {
                    r rVar = this.f15726d;
                    rVar.f200444c.putInt("key_select_card_action", 1);
                    rVar.f200444c.putString("key_bind_card_no", hVar.f3190g);
                    rVar.f200444c.putString("key_bind_mobile_no", hVar.f3191h);
                    rVar.f200444c.putString("key_bind_bank_type", hVar.f3192i);
                    Bundle bundle = new Bundle();
                    if (hVar.f3189f.f413569m != null) {
                        m2.j("MicroMsg.OpenECardProcess", "no need verify sms", null);
                        bundle.putBoolean("key_need_verify_sms", false);
                        try {
                            rVar.f200444c.putByteArray("key_open_card_finish_title", hVar.f3189f.f413569m.toByteArray());
                        } catch (IOException e16) {
                            m2.n("MicroMsg.OpenECardProcess", e16, "", new Object[0]);
                        }
                    } else {
                        m2.j("MicroMsg.OpenECardProcess", "need verfiy sms", null);
                        bundle.putBoolean("key_need_verify_sms", true);
                        bundle.putString("key_open_card_bind_token", hVar.f3189f.f413566g);
                        bundle.putString("key_open_card_verify_msg_desc", hVar.f3189f.f413567h);
                    }
                    rVar.o(mMActivity, 0, bundle);
                }
            } else if (!ag4.f.c((WalletBaseUI) mMActivity, wn4Var.f413568i)) {
                int i18 = hVar.f3193m;
                String str2 = hVar.f3194n;
                wn4 wn4Var2 = hVar.f3189f;
                if (!ag4.f.b((WalletBaseUI) mMActivity, hVar, i18, str2, wn4Var2.f413563d, wn4Var2.f413564e)) {
                    e1.E(mMActivity, ag4.f.a(mMActivity, hVar.f3189f.f413564e, hVar.f3194n, str), "", false);
                }
            }
        } else {
            m2.s("MicroMsg.OpenECardProcess", "net error: %s", hVar);
            e1.E(mMActivity, ag4.f.a(mMActivity, str), "", false);
        }
        return true;
    }

    public final void g(up3 up3Var, TextView textView) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        da0 da0Var = up3Var.f411837f;
        if (da0Var != null && !x8.K0(da0Var.f397244d)) {
            spannableStringBuilder.append((CharSequence) up3Var.f411837f.f397244d);
            if (!x8.K0(up3Var.f411837f.f397245e)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(y1.b(up3Var.f411837f.f397245e, false)), 0, spannableStringBuilder.length(), 18);
            }
        }
        da0 da0Var2 = up3Var.f411838g;
        if (da0Var2 != null && !x8.K0(da0Var2.f397244d)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) up3Var.f411838g.f397244d);
            spannableStringBuilder.setSpan(new d7(up3Var.f411838g.f397245e, new k(this)), length, spannableStringBuilder.length(), 18);
        }
        textView.setText(spannableStringBuilder);
    }
}
