package pw3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsAdProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f331560d;

    public s(a0 a0Var) {
        this.f331560d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/data/SnsAdQRHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("SnsAdQRHelper", "createQRCodeMenuItem, onClick", null);
        a0 a0Var = this.f331560d;
        if (a0.a(a0Var) != null && a0.a(a0Var).i()) {
            a0.a(a0Var).t();
        }
        Intent intent = new Intent(a0.b(a0Var), (Class<?>) SnsAdProxyUI.class);
        intent.putExtra("action_type", 1);
        intent.putExtra("qrcodeStr", a0.c(a0Var));
        intent.putExtra("qrcodeType", a0.d(a0Var));
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        int i16 = a0Var.f331365e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        intent.putExtra("qrcodeVer", i16);
        intent.putExtra("aid", a0.e(a0Var).c());
        intent.putExtra("ad_scene", a0.e(a0Var).l());
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 11);
        Context contextB = a0.b(a0Var);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(contextB, arrayList2.toArray(), "com/tencent/mm/plugin/sns/data/SnsAdQRHelper$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextB.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(contextB, "com/tencent/mm/plugin/sns/data/SnsAdQRHelper$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (a0.b(a0Var) instanceof Activity) {
            ((Activity) a0.b(a0Var)).overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        }
        a0Var.p(a0.c(a0Var), !TextUtils.isEmpty(a0.c(a0Var)));
        a0Var.m();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/data/SnsAdQRHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$3");
    }
}
