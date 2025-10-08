package mx3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class v0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f307654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f307655e;

    public v0(Intent intent, Context context) {
        this.f307654d = intent;
        this.f307655e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$2");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$2");
        m2.j("AdLandingPagesParseHelper", "jumpNative() use replaced xml", null);
        Intent intent = this.f307654d;
        intent.putExtra("sns_landing_pages_xml", str);
        Context context = this.f307655e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper$2", "invoke", "(Ljava/lang/String;)Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper$2", "invoke", "(Ljava/lang/String;)Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (ADXml.isTwistAdCanvas(str) || ADXml.isShakeAdCanvas(str) || ADXml.isSimpleSharedShakeAd(str)) {
            ((Activity) this.f307655e).overridePendingTransition(0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$2");
        return f0Var;
    }
}
