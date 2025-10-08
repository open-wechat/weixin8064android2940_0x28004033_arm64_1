package uz3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.item.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class u implements wx3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f377156a;

    public u(s0 s0Var) {
        this.f377156a = s0Var;
    }

    @Override // wx3.u
    public void a(boolean z16, String str, Bitmap bitmap, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$2");
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "ImageLoader onFinish, isSucc=" + z16 + ", errInfo=" + str, null);
        s0 s0Var = this.f377156a;
        if (s0Var.f159506v == null) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onFinish, mViewHolder==null", null);
            SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$2");
            return;
        }
        com.tencent.mm.plugin.sns.storage.p pVar = s0Var.f159505u;
        String str3 = pVar != null ? pVar.f156361g : "";
        if (str2 == null || !str2.equals(str3)) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onFinish, url != nowUrl", null);
        } else {
            s0Var.f159506v.K0.j(bitmap, str2);
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$2");
    }

    @Override // wx3.u
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$2");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$2");
    }
}
