package com.tencent.mm.plugin.sns.ad.widget.living;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import mx3.r0;
import mx3.s0;
import wq4.q84;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f153919d;

    /* renamed from: e, reason: collision with root package name */
    public int f153920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q84 f153921f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f153922g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f153923h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q84 q84Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f153921f = q84Var;
        this.f153922g = i16;
        this.f153923h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        f fVar = new f(this.f153921f, this.f153922g, this.f153923h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        Object objInvokeSuspend = ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        MMBitmapFactory$Options mMBitmapFactory$Options;
        int i16;
        int i17;
        Bitmap bitmapCreateBitmap;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        uh5.a aVar = uh5.a.f373049d;
        int i18 = this.f153920e;
        if (i18 == 0) {
            ResultKt.throwOnFailure(obj);
            MMBitmapFactory$Options mMBitmapFactory$Options2 = new MMBitmapFactory$Options();
            ((BitmapFactory.Options) mMBitmapFactory$Options2).inJustDecodeBounds = false;
            ((BitmapFactory.Options) mMBitmapFactory$Options2).inSampleSize = 2;
            String Thumb = this.f153921f.f408104i;
            kotlin.jvm.internal.o.f(Thumb, "Thumb");
            this.f153919d = mMBitmapFactory$Options2;
            this.f153920e = 1;
            SnsMethodCalculate.markStartTimeMs("downloadImgWithPath", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            s0.f307636a.a(Thumb, new r0(rVar));
            objI = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            SnsMethodCalculate.markEndTimeMs("downloadImgWithPath", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
                return aVar;
            }
            mMBitmapFactory$Options = mMBitmapFactory$Options2;
        } else {
            if (i18 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
                throw illegalStateException;
            }
            mMBitmapFactory$Options = (MMBitmapFactory$Options) this.f153919d;
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        Bitmap bitmapD = com.tencent.mm.graphics.e.d((String) objI, mMBitmapFactory$Options);
        Bitmap bitmapS = null;
        if (bitmapD == null) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
            return null;
        }
        if (bitmapD.getHeight() <= 0 || (i16 = this.f153922g) <= 0 || (i17 = this.f153923h) <= 0) {
            m2.e("MicroMsg.AdLivingStreamContainer", "download error or height is <= 0, return null", null);
        } else {
            float f16 = i16 / i17;
            if (((float) ((bitmapD.getWidth() + 0.0d) / bitmapD.getHeight())) > f16) {
                int width = (int) ((bitmapD.getWidth() - (bitmapD.getHeight() * f16)) / 2);
                int height = bitmapD.getHeight();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf((int) (bitmapD.getHeight() * f16)));
                arrayList.add(0);
                arrayList.add(Integer.valueOf(width));
                arrayList.add(bitmapD);
                Object obj2 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/living/AdLivingStreamContainer$createBlurBitmap$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/widget/living/AdLivingStreamContainer$createBlurBitmap$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            } else {
                int height2 = (int) ((bitmapD.getHeight() - (bitmapD.getWidth() / f16)) / 2);
                int width2 = bitmapD.getWidth();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf((int) (bitmapD.getWidth() / f16)));
                arrayList2.add(Integer.valueOf(width2));
                arrayList2.add(Integer.valueOf(height2));
                arrayList2.add(0);
                arrayList2.add(bitmapD);
                Object obj3 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/living/AdLivingStreamContainer$createBlurBitmap$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ad/widget/living/AdLivingStreamContainer$createBlurBitmap$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            }
            kotlin.jvm.internal.o.d(bitmapCreateBitmap);
            m2.j("MicroMsg.AdLivingStreamContainer", "return fastblur bitmap", null);
            bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapCreateBitmap, 54);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$2");
        return bitmapS;
    }
}
