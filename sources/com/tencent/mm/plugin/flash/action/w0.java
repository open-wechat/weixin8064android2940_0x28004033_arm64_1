package com.tencent.mm.plugin.flash.action;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceFlashActionUI f128992d;

    public w0(FaceFlashActionUI faceFlashActionUI) {
        this.f128992d = faceFlashActionUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        FaceFlashActionUI faceFlashActionUI = this.f128992d;
        faceFlashActionUI.Q6(is4.a.d(faceFlashActionUI.getContext(), R.color.BW_0));
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_youtusdk_switch, false) && faceFlashActionUI.f128905e.getVisibility() == 8) {
            m2.j("MicroMsg.FaceFlashActionUI", "showFailedLayout [%s]FaceFlashActivity showFailedLayout, has shown", null);
            return;
        }
        faceFlashActionUI.f128905e.setVisibility(8);
        if (mq2.a.f()) {
            faceFlashActionUI.S6("fail");
        } else {
            faceFlashActionUI.f128906f.setVisibility(0);
        }
        faceFlashActionUI.f128906f.setCircleY(faceFlashActionUI.f128905e.getCircleY());
        faceFlashActionUI.f128906f.f128901p = faceFlashActionUI.f128905e.f128871f.getVisibility() == 0;
        FaceFlashActionProcessLayout faceFlashActionProcessLayout = faceFlashActionUI.f128906f;
        String str = faceFlashActionUI.f128909i;
        int height = faceFlashActionUI.getContentView().getHeight();
        faceFlashActionProcessLayout.getClass();
        m2.j("MicroMsg.FaceFlashActionProcessLayout", "showFailedAnimation", null);
        try {
            if (faceFlashActionProcessLayout.f128901p) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128899n.getLayoutParams();
                layoutParams.removeRule(3);
                int iP = height - oj.p(faceFlashActionProcessLayout.getContext());
                int i16 = (int) faceFlashActionProcessLayout.f128900o;
                double d16 = iP * 0.5d;
                if (i16 > d16) {
                    layoutParams.topMargin = ((int) d16) - is4.a.b(a3.f181960a, 100);
                } else {
                    layoutParams.topMargin = i16 - is4.a.b(a3.f181960a, 100);
                }
                faceFlashActionProcessLayout.f128899n.setLayoutParams(layoutParams);
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128899n.getLayoutParams();
                layoutParams2.addRule(3, R.id.dnt);
                layoutParams2.topMargin = is4.a.b(a3.f181960a, 48);
                faceFlashActionProcessLayout.f128899n.setLayoutParams(layoutParams2);
            }
            faceFlashActionProcessLayout.f128895g.setImageResource(R.drawable.t6);
            faceFlashActionProcessLayout.f128895g.startAnimation(faceFlashActionProcessLayout.f128902q);
            faceFlashActionProcessLayout.f128894f.setImageDrawable(is4.a.i(faceFlashActionProcessLayout.getContext(), R.raw.icons_filled_error3));
            faceFlashActionProcessLayout.f128894f.startAnimation(faceFlashActionProcessLayout.f128904s);
            JSONObject jSONObject = new JSONObject(str);
            faceFlashActionProcessLayout.f128893e.setText(mq2.a.b(jSONObject, is4.a.r(faceFlashActionProcessLayout.getContext(), R.string.c6l)));
            String strOptString = jSONObject.optString("otherVerifyTitle");
            m2.j("MicroMsg.FaceFlashActionProcessLayout", "otherVerifyTitle is :%s", strOptString);
            if (TextUtils.isEmpty(strOptString)) {
                faceFlashActionProcessLayout.f128897i.setVisibility(4);
                faceFlashActionProcessLayout.f128896h.setBackgroundResource(R.drawable.td);
                faceFlashActionProcessLayout.f128896h.setTextColor(faceFlashActionProcessLayout.getContext().getResources().getColor(R.color.lo));
            } else {
                faceFlashActionProcessLayout.f128896h.setBackgroundResource(R.drawable.t_);
                faceFlashActionProcessLayout.f128896h.setTextColor(faceFlashActionProcessLayout.getContext().getResources().getColor(R.color.li));
                faceFlashActionProcessLayout.f128897i.setVisibility(0);
                faceFlashActionProcessLayout.f128897i.setText(strOptString);
                faceFlashActionProcessLayout.f128897i.setOnClickListener(new c0(faceFlashActionProcessLayout, jSONObject));
            }
            String strOptString2 = jSONObject.optString("err_feedback", "");
            faceFlashActionProcessLayout.f128898m.setVisibility(TextUtils.isEmpty(strOptString2) ? 4 : 0);
            oj.o0(faceFlashActionProcessLayout.f128898m.getPaint(), 0.8f);
            String string = faceFlashActionProcessLayout.getContext().getResources().getString(R.string.c6s);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new sz1.c0(string, faceFlashActionProcessLayout.getContext().getResources().getColor(R.color.vo), faceFlashActionProcessLayout.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_2), true, new d0(faceFlashActionProcessLayout, jSONObject, strOptString2)), 0, spannableString.length(), 17);
            faceFlashActionProcessLayout.f128898m.setClickable(true);
            TextView textView = faceFlashActionProcessLayout.f128898m;
            x90.u uVar = (x90.u) bv4.n0.c(x90.u.class);
            faceFlashActionProcessLayout.getContext();
            ((w90.e) uVar).getClass();
            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
            faceFlashActionProcessLayout.f128898m.setText(spannableString);
            boolean z16 = jSONObject.optInt("err_retry", 1) == 1;
            faceFlashActionProcessLayout.f128896h.setVisibility(0);
            faceFlashActionProcessLayout.f128896h.setText(z16 ? is4.a.r(faceFlashActionProcessLayout.getContext(), R.string.c7v) : is4.a.r(faceFlashActionProcessLayout.getContext(), R.string.c7r));
            faceFlashActionProcessLayout.f128896h.setOnClickListener(new e0(faceFlashActionProcessLayout, z16, jSONObject, strOptString));
            if (faceFlashActionProcessLayout.f128897i.getVisibility() == 0 && faceFlashActionProcessLayout.f128898m.getVisibility() == 0) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128897i.getLayoutParams();
                layoutParams3.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 108);
                faceFlashActionProcessLayout.f128897i.setLayoutParams(layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128896h.getLayoutParams();
                layoutParams4.removeRule(12);
                layoutParams4.addRule(2, R.id.dnk);
                layoutParams4.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 16);
                faceFlashActionProcessLayout.f128896h.setLayoutParams(layoutParams4);
            }
            if (faceFlashActionProcessLayout.f128897i.getVisibility() != 0 && faceFlashActionProcessLayout.f128898m.getVisibility() != 0) {
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128896h.getLayoutParams();
                layoutParams5.addRule(12);
                layoutParams5.removeRule(2);
                layoutParams5.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 96);
                faceFlashActionProcessLayout.f128896h.setLayoutParams(layoutParams5);
            }
            if (faceFlashActionProcessLayout.f128897i.getVisibility() == 0 && faceFlashActionProcessLayout.f128898m.getVisibility() != 0) {
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128897i.getLayoutParams();
                layoutParams6.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 96);
                faceFlashActionProcessLayout.f128897i.setLayoutParams(layoutParams6);
                RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128896h.getLayoutParams();
                layoutParams7.removeRule(12);
                layoutParams7.addRule(2, R.id.dnk);
                layoutParams7.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 16);
                faceFlashActionProcessLayout.f128896h.setLayoutParams(layoutParams7);
            }
            if (faceFlashActionProcessLayout.f128897i.getVisibility() != 0 && faceFlashActionProcessLayout.f128898m.getVisibility() == 0) {
                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) faceFlashActionProcessLayout.f128896h.getLayoutParams();
                layoutParams8.addRule(12);
                layoutParams8.removeRule(2);
                layoutParams8.bottomMargin = is4.a.b(faceFlashActionProcessLayout.getContext(), 108);
                faceFlashActionProcessLayout.f128896h.setLayoutParams(layoutParams8);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "parse face failed result error.%s", str);
            faceFlashActionProcessLayout.f128893e.setText(str);
            faceFlashActionProcessLayout.f128898m.setVisibility(4);
            faceFlashActionProcessLayout.f128896h.setVisibility(0);
            faceFlashActionProcessLayout.f128896h.setText(is4.a.r(faceFlashActionProcessLayout.getContext(), R.string.c7v));
            faceFlashActionProcessLayout.f128896h.setOnClickListener(new f0(faceFlashActionProcessLayout));
        }
        String str2 = faceFlashActionUI.f128909i;
        try {
            lq2.c.h(new JSONObject(str2).optInt(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 1));
        } catch (JSONException e17) {
            m2.n("MicroMsg.FaceFlashManagerError", e17, "parse face fail result error.%s", str2);
        }
    }
}
