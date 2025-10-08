package qu3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class p1 implements com.tencent.mm.plugin.sns.ad.widget.living.g0 {

    /* renamed from: a */
    public final LivingDescBarLayout f340361a;

    /* renamed from: b */
    public uq3.t0 f340362b;

    public p1(LivingDescBarLayout livingDescBarLayout) {
        this.f340361a = livingDescBarLayout;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        uq3.t0 t0Var = this.f340362b;
        if (t0Var == null) {
            m2.e("SnsAdRollHelper", "checkLoadImage, adRollInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return;
        }
        LivingDescBarLayout livingDescBarLayout = this.f340361a;
        if (livingDescBarLayout == null) {
            m2.e("SnsAdRollHelper", "checkLoadImage, rollingBar is null", null);
            SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return;
        }
        String str = t0Var.iconUrl;
        if (x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("setDefaultIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
            ImageView imageView = livingDescBarLayout.f153877d;
            if (imageView != null) {
                imageView.setImageResource(R.raw.ad_living_description_icon);
            }
            SnsMethodCalculate.markEndTimeMs("setDefaultIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
            m2.j("SnsAdRollHelper", "checkLoadImage, iconUrl is null", null);
            SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return;
        }
        if (!str.equals((String) livingDescBarLayout.getTag(R.id.n1z))) {
            SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            if (x8.K0(str)) {
                SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            } else {
                String strL = mx3.t0.l("adId_mm", str);
                if (x8.K0(strL) || !w6.k(strL)) {
                    livingDescBarLayout.setTag(R.id.n1z, str);
                    livingDescBarLayout.hashCode();
                    bv3.m.d(str, new m1(this, new WeakReference(livingDescBarLayout), str));
                    SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
                } else {
                    c(strL, livingDescBarLayout);
                    SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.g0
    public String b(int i16) {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        SnsMethodCalculate.markStartTimeMs("getAdRollInfoTextList", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        uq3.t0 t0Var = this.f340362b;
        ArrayList arrayList = new ArrayList();
        if (t0Var != null) {
            arrayList.addAll(t0Var.f375032a);
        }
        SnsMethodCalculate.markEndTimeMs("getAdRollInfoTextList", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        if (i16 < 0 || i16 >= arrayList.size()) {
            SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return "";
        }
        String str = (String) arrayList.get(i16);
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        return str;
    }

    public final void c(String str, LivingDescBarLayout livingDescBarLayout) {
        SnsMethodCalculate.markStartTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        if (x8.K0(str)) {
            m2.e("SnsAdRollHelper", "setImageBitmapAsync, path is null", null);
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        } else if (livingDescBarLayout == null) {
            m2.e("SnsAdRollHelper", "setImageBitmapAsync, bar is null", null);
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new o1(this, str, livingDescBarLayout));
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        }
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("setRollingBarAdapter", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        LivingDescBarLayout livingDescBarLayout = this.f340361a;
        if (livingDescBarLayout == null) {
            m2.e("SnsAdRollHelper", "setRollingBarAdapter, rollingBar is null", null);
            SnsMethodCalculate.markEndTimeMs("setRollingBarAdapter", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return;
        }
        if (!livingDescBarLayout.a()) {
            m2.j("SnsAdRollHelper", "setRollingBarAdapter, rollingBar adapter is not empty", null);
            livingDescBarLayout.b();
            SnsMethodCalculate.markEndTimeMs("setRollingBarAdapter", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        } else if (getCount() == 0) {
            m2.j("SnsAdRollHelper", "setRollingBarAdapter, adRollInfoTextList size is 0", null);
            SnsMethodCalculate.markEndTimeMs("setRollingBarAdapter", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        } else {
            livingDescBarLayout.setSlideAdapter(this);
            SnsMethodCalculate.markEndTimeMs("setRollingBarAdapter", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        }
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("setRollingBarStatus", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        LivingDescBarLayout livingDescBarLayout = this.f340361a;
        if (livingDescBarLayout == null) {
            m2.e("SnsAdRollHelper", "setRollingBarStatus, rollingBar is null", null);
            SnsMethodCalculate.markEndTimeMs("setRollingBarStatus", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return;
        }
        if (getCount() == 0) {
            m2.j("SnsAdRollHelper", "setRollingBarStatus, adRollInfoTextList size is 0", null);
            livingDescBarLayout.setVisibility(4);
            livingDescBarLayout.c();
        } else {
            livingDescBarLayout.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("setRollingBarStatus", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.g0
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        SnsMethodCalculate.markStartTimeMs("getAdRollInfoTextList", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        uq3.t0 t0Var = this.f340362b;
        ArrayList arrayList = new ArrayList();
        if (t0Var != null) {
            arrayList.addAll(t0Var.f375032a);
        }
        SnsMethodCalculate.markEndTimeMs("getAdRollInfoTextList", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        if (bv3.b0.b(arrayList)) {
            SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
            return 0;
        }
        int size = arrayList.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper");
        return size;
    }
}
