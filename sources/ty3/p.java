package ty3;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import q90.t4;
import r90.p4;
import wk5.n0;

/* loaded from: classes4.dex */
public final class p extends UIComponent {

    /* renamed from: d */
    public LinearLayout f368193d;

    /* renamed from: e */
    public int f368194e;

    /* renamed from: f */
    public String f368195f;

    /* renamed from: g */
    public String f368196g;

    /* renamed from: h */
    public String f368197h;

    /* renamed from: i */
    public String f368198i;

    /* renamed from: m */
    public boolean f368199m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f368195f = "";
        this.f368196g = "";
        this.f368197h = "";
        this.f368198i = "";
    }

    public final void B3(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("changeSameCutVisible", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        if (z16 && this.f368199m) {
            LinearLayout linearLayout = this.f368193d;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.f368193d;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(4);
            }
        }
        SnsMethodCalculate.markEndTimeMs("changeSameCutVisible", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
    }

    public final void C3(String str) {
        SnsMethodCalculate.markStartTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        LinearLayout linearLayout = this.f368193d;
        if (linearLayout == null) {
            SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
            return;
        }
        TextView textView = (TextView) findViewById(R.id.onp);
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
            return;
        }
        linearLayout.setVisibility(0);
        this.f368199m = true;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.g(this.f368195f, 1);
            String strA = kk3.j0.f290940a.a();
            if (TextUtils.isEmpty(strA)) {
                strA = is4.a.r(getContext(), R.string.je7);
            }
            String str2 = strA;
            kotlin.jvm.internal.o.d(str2);
            if (n0.y(str2, "X", false)) {
                SpannableString spannableString = new SpannableString(str2);
                Drawable drawableI = is4.a.i(getContext(), R.drawable.cf0);
                int iH = is4.a.h(getContext(), R.dimen.c9);
                drawableI.setBounds(0, 0, (drawableI.getIntrinsicWidth() * iH) / drawableI.getIntrinsicHeight(), iH);
                ImageSpan imageSpan = new ImageSpan(drawableI, 2);
                int I = n0.I(str2, "X", 0, false, 6, null);
                spannableString.setSpan(imageSpan, I, I + 1, 33);
                textView.setText(spannableString);
            } else {
                textView.setText(str2);
            }
        } else {
            textView.setText(str);
        }
        SnsMethodCalculate.markEndTimeMs("dealCutSameJumpView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FlexibleSameStyleUIC", "on activity result reqCode:" + i16 + " resultCode:" + i17, null);
        if (4098 == i16) {
            m2.j("MicroMsg.FlexibleSameStyleUIC", "REQUEST_CODE_CUT_SAME callback ", null);
            if (intent != null) {
                String stringExtra = intent.getStringExtra("key_export_video_path");
                String stringExtra2 = intent.getStringExtra("key_export_video_cover_path");
                if (TextUtils.isEmpty(stringExtra)) {
                    m2.e("MicroMsg.FlexibleSameStyleUIC", "template video path is null", null);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
                    return;
                }
                try {
                    Intent intent2 = new Intent();
                    intent2.putExtra("KSightPath", stringExtra);
                    boolean zGa = ((t4) ((p4) bv4.n0.c(p4.class))).ga();
                    kk3.c0 c0Var = kk3.c0.f290904a;
                    kotlin.jvm.internal.o.d(stringExtra);
                    intent2.putExtra("KSightThumbPath", c0Var.e(stringExtra2, stringExtra, zGa ? 288 : -1));
                    intent2.putExtra("Ksnsupload_type", 14);
                    intent2.putExtra("KSnsVideoTempalteInfo", intent.getByteArrayExtra("key_video_template_info"));
                    intent2.putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                    intent2.putExtra("KSnsFrom", 20);
                    oq4.l.j(getContext(), "sns", ".ui.SnsUploadUI", intent2, null);
                    getActivity().finish();
                } catch (Exception unused) {
                }
                m2.j("MicroMsg.FlexibleSameStyleUIC", "REQUEST_CODE_TEMPLATE_VIDEO path:%s, mjCoverPath:%s", stringExtra, stringExtra2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0193  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.p.onCreate(android.os.Bundle):void");
    }
}
