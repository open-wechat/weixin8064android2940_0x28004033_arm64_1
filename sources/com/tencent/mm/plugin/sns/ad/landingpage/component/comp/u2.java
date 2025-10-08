package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f153231e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(k3 k3Var, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f153230d = k3Var;
        this.f153231e = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        u2 u2Var = new u2(this.f153230d, this.f153231e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        return u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        Object objInvokeSuspend = ((u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapCreateBitmap;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k3 k3Var = this.f153230d;
        k3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getDisplayType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getDisplayType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        double d16 = k3Var.f153146u == 0 ? 2.725d : 0.7348314606741573d;
        Bitmap bitmap = this.f153231e;
        if ((bitmap.getWidth() + 0.0d) / bitmap.getHeight() > d16) {
            int width = (int) ((bitmap.getWidth() - (bitmap.getHeight() * d16)) / 2);
            int height = bitmap.getHeight();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf((int) (bitmap.getHeight() * d16)));
            arrayList.add(0);
            arrayList.add(Integer.valueOf(width));
            arrayList.add(bitmap);
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initBlurBG$1$blurBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initBlurBG$1$blurBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        } else {
            int height2 = (int) ((bitmap.getHeight() - (bitmap.getWidth() / d16)) / 2);
            int width2 = bitmap.getWidth();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf((int) (bitmap.getWidth() / d16)));
            arrayList2.add(Integer.valueOf(width2));
            arrayList2.add(Integer.valueOf(height2));
            arrayList2.add(0);
            arrayList2.add(bitmap);
            Object obj3 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initBlurBG$1$blurBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
            ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initBlurBG$1$blurBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        }
        kotlin.jvm.internal.o.d(bitmapCreateBitmap);
        try {
            Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapCreateBitmap, 50);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
            return bitmapS;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1$blurBitmap$1");
            return null;
        }
    }
}
