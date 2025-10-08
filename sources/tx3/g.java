package tx3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import j61.q0;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f368016d;

    /* renamed from: e */
    public final /* synthetic */ h f368017e;

    public g(h hVar, Bitmap bitmap) {
        this.f368017e = hVar;
        this.f368016d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$3$1");
        h hVar = this.f368017e;
        Bitmap bitmap = this.f368016d;
        if (bitmap == null) {
            m2.j("ContentFragment", "decode img fail, set bg color %s", hVar.f368020f);
            int i16 = ContentFragment.P;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            ContentFragment contentFragment = hVar.f368021g;
            contentFragment.getClass();
            SnsMethodCalculate.markStartTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            contentFragment.d0();
            SnsMethodCalculate.markEndTimeMs(q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        } else {
            m2.j("ContentFragment", "set bg with bitmap", null);
            ContentFragment contentFragment2 = hVar.f368021g;
            int i17 = ContentFragment.P;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            Map map = contentFragment2.f156008d;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            ((WeakHashMap) map).put(hVar.f368020f, bitmap);
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            hVar.f368021g.c0(bitmap);
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$3$1");
    }
}
