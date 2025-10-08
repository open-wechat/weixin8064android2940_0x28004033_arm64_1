package tx3;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import mx3.g0;
import mx3.t0;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f368018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f368019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f368020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ContentFragment f368021g;

    public h(ContentFragment contentFragment, String str, String str2, String str3) {
        this.f368021g = contentFragment;
        this.f368018d = str;
        this.f368019e = str2;
        this.f368020f = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g0 g0Var;
        Bitmap bitmapF;
        Bitmap bitmapCreateBitmap;
        ContentFragment contentFragment = this.f368021g;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$3");
        String str = this.f368018d;
        m2.j("ContentFragment", "download bg ok path %s ", str);
        try {
            int i16 = ContentFragment.P;
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            g0Var = contentFragment.B;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        } catch (Exception e16) {
            m2.e("ContentFragment", "the backgroundCoverUrl is set error ,because " + e16.toString(), null);
        }
        if (g0Var.f307530b) {
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            SnsMethodCalculate.markStartTimeMs("setBlurHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            x3.i(new m(contentFragment), 1000L);
            SnsMethodCalculate.markEndTimeMs("setBlurHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            String strL = t0.l(this.f368019e, this.f368020f + "_blurimg");
            if (!w6.k(strL)) {
                Bitmap bitmapF2 = x.F(str, null);
                if (bitmapF2 != null) {
                    float fMax = (bitmapF2.getHeight() < ContentFragment.S(contentFragment) || bitmapF2.getWidth() < ContentFragment.N(contentFragment)) ? Math.max((ContentFragment.N(contentFragment) * 1.0f) / bitmapF2.getWidth(), (ContentFragment.S(contentFragment) * 1.0f) / bitmapF2.getHeight()) : 1.0f;
                    Bitmap bitmapV0 = x.v0(bitmapF2, 0.0f, fMax, fMax);
                    int width = (bitmapV0.getWidth() - ContentFragment.N(contentFragment)) >>> 1;
                    int height = (bitmapV0.getHeight() - ContentFragment.S(contentFragment)) >>> 1;
                    try {
                        int iN = ContentFragment.N(contentFragment);
                        int iS = ContentFragment.S(contentFragment);
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iS));
                        arrayList.add(Integer.valueOf(iN));
                        arrayList.add(Integer.valueOf(height));
                        arrayList.add(Integer.valueOf(width));
                        arrayList.add(bitmapV0);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment$3", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                        bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment$3", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    } catch (OutOfMemoryError e17) {
                        m2.n("ContentFragment", e17, "", new Object[0]);
                        bitmapCreateBitmap = null;
                    }
                    com.tencent.mm.memory.r rVarA = bitmapCreateBitmap != null ? uw3.a.a(bitmapCreateBitmap, strL, Color.argb(140, 0, 0, 0), 180) : null;
                    bitmapF = rVarA == null ? null : rVarA.f64962d;
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$3");
            }
            bitmapF = x.F(strL, null);
        } else {
            bitmapF = x.F(str, null);
        }
        x3.h(new g(this, bitmapF));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$3");
    }
}
