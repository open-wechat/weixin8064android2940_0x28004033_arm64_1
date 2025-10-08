package mx3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class u0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f307649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f307650f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f307651g;

    public u0(String str, Context context, Intent intent, int i16) {
        this.f307648d = str;
        this.f307649e = context;
        this.f307650f = intent;
        this.f307651g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strH;
        boolean zU;
        String str;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$1");
        qs3.y yVar = (qs3.y) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$1");
        String str2 = this.f307648d;
        if (yVar == null || TextUtils.isEmpty(yVar.b()) || !z0.u(yVar.b())) {
            strH = "";
            zU = false;
        } else {
            strH = bv3.o0.h(yVar.b(), str2);
            if (TextUtils.isEmpty(strH)) {
                strH = str2;
            }
            zU = z0.u(strH);
        }
        Context context = this.f307649e;
        if (zU) {
            Intent intent = this.f307650f;
            fs3.g.b(context, intent, strH);
            intent.putExtra("sns_landing_pages_xml", strH);
            Context context2 = this.f307649e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            str = "invoke";
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper$1", "invoke", "(Lcom/tencent/mm/plugin/sns/ad/landingpage/dynamic/PageElement;)Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper$1", "invoke", "(Lcom/tencent/mm/plugin/sns/ad/landingpage/dynamic/PageElement;)Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (ADXml.isTwistAdCanvas(strH) || ADXml.isShakeAdCanvas(strH) || ADXml.isSimpleSharedShakeAd(strH)) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        } else {
            str = "invoke";
            m2.j("AdLandingPagesParseHelper", "jumpNative() use old xml", null);
            z0.y(str2, gl.m.COL_ADXML, context, false, this.f307651g);
        }
        String str3 = str;
        SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$1");
        return f0Var;
    }
}
