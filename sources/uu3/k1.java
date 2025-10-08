package uu3;

import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class k1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f375872f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f375873g;

    public k1(d3 d3Var, m2 m2Var, String str, String str2) {
        this.f375870d = d3Var;
        this.f375871e = m2Var;
        this.f375872f = str;
        this.f375873g = str2;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        JSONObject jSONObjectG;
        String strX;
        Button buttonF;
        JSONObject jSONObjectG2;
        String strX2;
        Button buttonF2;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2$1");
        mt3.r rVar = (mt3.r) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2$1");
        d3 d3Var = this.f375870d;
        AppCompatImageView appCompatImageViewB = d3Var.b();
        if (appCompatImageViewB != null) {
            appCompatImageViewB.setTag(R.id.n1z, "");
        }
        m2 m2Var = this.f375871e;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(m2Var.j(), "null in observe AdDownloadModel! " + this.f375872f + ' ' + this.f375873g, null);
            AppCompatImageView appCompatImageViewB2 = d3Var.b();
            if (appCompatImageViewB2 != null) {
                appCompatImageViewB2.setImageResource(R.raw.light_download_icon);
            }
            Button buttonF3 = d3Var.f();
            if (buttonF3 != null && (jSONObjectG2 = p4.f375976a.g(buttonF3)) != null && (strX2 = s3.f376019a.x(jSONObjectG2, MimeTypes.BASE_TYPE_TEXT, d3Var.d())) != null && (buttonF2 = d3Var.f()) != null) {
                buttonF2.setText(strX2);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(m2Var.j(), "observeActionButtonUI state = " + rVar.a(), null);
            int iA = rVar.a();
            if (iA == 1) {
                Button buttonF4 = d3Var.f();
                if (buttonF4 != null) {
                    buttonF4.setText(R.string.f48935j62);
                }
            } else if (iA == 2) {
                Button buttonF5 = d3Var.f();
                if (buttonF5 != null) {
                    buttonF5.setText(R.string.j67);
                }
            } else if (iA == 3) {
                Button buttonF6 = d3Var.f();
                if (buttonF6 != null) {
                    buttonF6.setText(R.string.f48936j63);
                }
            } else if (iA != 5) {
                Button buttonF7 = d3Var.f();
                if (buttonF7 != null && (jSONObjectG = p4.f375976a.g(buttonF7)) != null && (strX = s3.f376019a.x(jSONObjectG, MimeTypes.BASE_TYPE_TEXT, d3Var.d())) != null && (buttonF = d3Var.f()) != null) {
                    buttonF.setText(strX);
                }
            } else {
                Button buttonF8 = d3Var.f();
                if (buttonF8 != null) {
                    buttonF8.setText(R.string.f48937j64);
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
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionButtonUI$2$1");
        return f0Var;
    }
}
