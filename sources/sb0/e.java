package sb0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CircleSearchKvReportStruct;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

@cv4.b
/* loaded from: classes9.dex */
public final class e extends bv4.w implements tb0.p0 {

    /* renamed from: d, reason: collision with root package name */
    public String f354297d = "";

    public void aa(Context context, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!x8.K0(str)) {
            da(context, i16, i17, ph5.b1.d(new oh5.l("imgPath", str)));
            return;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int i18 = c4.f198366n;
        b4 b4Var = new b4(context2);
        b4Var.d(R.string.nui);
        b4Var.c();
    }

    public void da(Context context, int i16, int i17, Map extras) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extras, "extras");
        ya(i16, i17, tb0.o0.f362982e, extras);
        Intent intent = new Intent(context, (Class<?>) MMFTSImageRecognitionUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        intent.putExtra("entrance", i17);
        Map mapR = ph5.c1.r(extras);
        mapR.remove("reportInfoFor33399");
        Object obj = extras.get("imgPath");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            if (str.length() > 0) {
                intent.putExtra("image_url", str);
                mapR.remove("imgPath");
            }
        }
        Object obj2 = extras.get("base64ImageData");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            if (str2.length() > 0) {
                intent.putExtra("image_url", si4.b.f356657a.d(str2));
                mapR.remove("base64ImageData");
            }
        }
        intent.putExtra("extras", String.valueOf(yh.l0.a(mapR)));
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUI", "(Landroid/content/Context;IILjava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUI", "(Landroid/content/Context;IILjava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUI", "(Landroid/content/Context;IILjava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUI", "(Landroid/content/Context;IILjava/util/Map;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public int fa(int i16, int i17) {
        if (i17 == 1) {
            return R.raw.icons_filled_image_recognize_logo;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(c.f354286d, false) ? R.raw.icons_filled_image_recognize_logo : R.raw.icons_filled_search_logo;
    }

    public String ga(int i16, int i17) throws Resources.NotFoundException {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47173cg4);
        oy1.e eVar = (oy1.e) e0Var;
        eVar.getClass();
        String strKa = eVar.Ka("clicfg_circle_to_search_business_name", string, true);
        kotlin.jvm.internal.o.f(strKa, "getExpt(...)");
        return strKa;
    }

    public boolean ma(int i16, int i17) {
        if (com.tencent.mm.plugin.websearch.o1.a(0) >= 80212018 && !mh4.l2.l()) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(new d(i16, i17), 0) == 1;
        }
        return false;
    }

    public void sa(int i16, int i17, tb0.o0 actionType) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        ya(i16, i17, actionType, ph5.q0.f327432d);
    }

    public void ya(int i16, int i17, tb0.o0 actionType, Map extras) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(extras, "extras");
        Object obj = extras.get("searchScene");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int i18 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue <= 0) {
            iIntValue = si4.b.f356657a.a(i16);
        }
        int iOrdinal = actionType.ordinal();
        if (iOrdinal == 0) {
            this.f354297d = "";
        } else if (iOrdinal == 1) {
            String strF = mh4.l2.f(iIntValue);
            kotlin.jvm.internal.o.f(strF, "genSessionId(...)");
            this.f354297d = strF;
        }
        CircleSearchKvReportStruct circleSearchKvReportStruct = new CircleSearchKvReportStruct();
        circleSearchKvReportStruct.f52951d = circleSearchKvReportStruct.b("sessionid", this.f354297d, true);
        circleSearchKvReportStruct.f52952e = iIntValue;
        circleSearchKvReportStruct.f52953f = i17;
        circleSearchKvReportStruct.f52954g = System.currentTimeMillis();
        switch (actionType.ordinal()) {
            case 0:
                i18 = 2001;
                break;
            case 1:
                i18 = 3000;
                break;
            case 2:
                i18 = 2000;
                break;
            case 3:
                i18 = 3224;
                break;
            case 4:
                i18 = 6815;
                break;
            case 5:
                i18 = 6816;
                break;
            case 6:
                i18 = 6823;
                break;
        }
        circleSearchKvReportStruct.f52955h = i18;
        Object obj2 = extras.get("reportInfoFor33399");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str != null) {
            circleSearchKvReportStruct.f52956i = circleSearchKvReportStruct.b("action_value", eo.r0.b(str, ProtocolPackage.ServerEncoding), true);
        }
        circleSearchKvReportStruct.k();
        mh4.e3.m(circleSearchKvReportStruct);
    }
}
