package uz3;

import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.item.o0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sk;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t implements xv3.e {

    /* renamed from: a */
    public final /* synthetic */ o0 f377155a;

    public t(o0 o0Var) {
        this.f377155a = o0Var;
    }

    @Override // xv3.e
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$4");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        o0 o0Var = this.f377155a;
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        int i16 = 0;
        while (true) {
            try {
                if (i16 >= sk.f160586d[2]) {
                    break;
                }
                MaskImageView imageView = ((MaskImageWithLivePhotoTagView) o0Var.f159487z.T.findViewById(sk.f160590h[i16])).getImageView();
                if (imageView != null) {
                    m2.j("MiroMsg.PhotoTimeLineItem", "doOnShake, succ", null);
                    imageView.performClick();
                    break;
                }
                i16++;
            } catch (Exception e16) {
                m2.e("MiroMsg.PhotoTimeLineItem", "doOnShake, exp=" + e16, null);
                pw3.p.c("doOnShake, photoAdItem", e16);
            }
        }
        m2.s("MiroMsg.PhotoTimeLineItem", "doOnShake, failed", null);
        SnsMethodCalculate.markEndTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$4");
    }
}
