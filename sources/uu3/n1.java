package uu3;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f375924f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f375925g;

    public n1(d3 d3Var, m2 m2Var, String str, String str2) {
        this.f375922d = d3Var;
        this.f375923e = m2Var;
        this.f375924f = str;
        this.f375925g = str2;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        JSONObject jSONObjectG;
        String strX;
        AppCompatTextView appCompatTextViewC;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3$1");
        mt3.r rVar = (mt3.r) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3$1");
        d3 d3Var = this.f375922d;
        AppCompatImageView appCompatImageViewB = d3Var.b();
        if (appCompatImageViewB != null) {
            appCompatImageViewB.setTag(R.id.n1z, "");
        }
        m2 m2Var = this.f375923e;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(m2Var.j(), "null in observe AdDownloadModel! " + this.f375924f + ' ' + this.f375925g, null);
            AppCompatImageView appCompatImageViewB2 = d3Var.b();
            if (appCompatImageViewB2 != null) {
                appCompatImageViewB2.setImageResource(R.raw.light_download_icon);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.j(), "observeActionLinkUI state = " + rVar.a(), null);
            int iA = rVar.a();
            if (iA == 1) {
                AppCompatTextView appCompatTextViewC2 = d3Var.c();
                if (appCompatTextViewC2 != null) {
                    appCompatTextViewC2.setText(R.string.f48935j62);
                }
            } else if (iA == 2) {
                AppCompatTextView appCompatTextViewC3 = d3Var.c();
                if (appCompatTextViewC3 != null) {
                    appCompatTextViewC3.setText(R.string.j67);
                }
            } else if (iA == 3) {
                AppCompatTextView appCompatTextViewC4 = d3Var.c();
                if (appCompatTextViewC4 != null) {
                    appCompatTextViewC4.setText(R.string.f48936j63);
                }
            } else if (iA != 5) {
                AppCompatTextView appCompatTextViewC5 = d3Var.c();
                if (appCompatTextViewC5 != null && (jSONObjectG = p4.f375976a.g(appCompatTextViewC5)) != null && (strX = s3.f376019a.x(jSONObjectG, MimeTypes.BASE_TYPE_TEXT, d3Var.d())) != null && (appCompatTextViewC = d3Var.c()) != null) {
                    appCompatTextViewC.setText(strX);
                }
            } else {
                AppCompatTextView appCompatTextViewC6 = d3Var.c();
                if (appCompatTextViewC6 != null) {
                    appCompatTextViewC6.setText(R.string.f48937j64);
                }
            }
            if (rVar.a() == 5) {
                AppCompatImageView appCompatImageViewB3 = d3Var.b();
                if (appCompatImageViewB3 != null) {
                    appCompatImageViewB3.setImageResource(R.raw.album_advertise_link_icon);
                }
            } else {
                AppCompatImageView appCompatImageViewB4 = d3Var.b();
                if (appCompatImageViewB4 != null) {
                    appCompatImageViewB4.setImageResource(R.raw.light_download_icon);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3$1");
        return f0Var;
    }
}
