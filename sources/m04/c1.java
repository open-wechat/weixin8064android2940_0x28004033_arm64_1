package m04;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.InvocationTargetException;
import wq4.q84;

/* loaded from: classes4.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l1 f301693d;

    /* renamed from: e */
    public final /* synthetic */ boolean f301694e;

    /* renamed from: f */
    public final /* synthetic */ q84 f301695f;

    /* renamed from: g */
    public final /* synthetic */ SnsInfo f301696g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(l1 l1Var, boolean z16, q84 q84Var, SnsInfo snsInfo) {
        super(1);
        this.f301693d = l1Var;
        this.f301694e = z16;
        this.f301695f = q84Var;
        this.f301696g = snsInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String imagePath;
        Bitmap bitmap;
        rz4.a aVar;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
        l1 l1Var = this.f301693d;
        boolean z16 = l1Var.c() instanceof AppCompatActivity;
        Bitmap bitmapS0 = null;
        q84 media = this.f301695f;
        boolean z17 = this.f301694e;
        if (z16) {
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            SnsInfo snsInfo = this.f301696g;
            if (!z17) {
                rz4.a aVar2 = new rz4.a();
                z0 z0Var = l1.f301762g;
                String localid = snsInfo.getLocalid();
                kotlin.jvm.internal.o.f(localid, "getLocalid(...)");
                oh5.l lVarB = z0Var.b(media, localid);
                String str2 = (String) lVarB.f319907d;
                String str3 = (String) lVarB.f319908e;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareSheet", "pathResult imgPath: " + str2 + " fullPath: " + str3, null);
                if (!(str2 == null || str2.length() == 0)) {
                    if (((str3 == null || str3.length() == 0) ? 1 : 0) == 0) {
                        aVar2.r(pw3.x0.U(str3));
                        aVar2.o(str2);
                        aVar2.s(str3);
                        String localid2 = snsInfo.getLocalid();
                        kotlin.jvm.internal.o.f(localid2, "getLocalid(...)");
                        aVar2.set(aVar2.f25376d + 4, localid2);
                        aVar = aVar2;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareSheet", "path is invalid", null);
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
                return f0Var;
            }
            ey4.a aVar3 = new ey4.a();
            String strL = com.tencent.mm.plugin.sns.model.i1.l(media);
            kotlin.jvm.internal.o.f(strL, "getExistSnsDirectPath(...)");
            aVar3.s(strL);
            String localid3 = snsInfo.getLocalid();
            kotlin.jvm.internal.o.f(localid3, "getLocalid(...)");
            aVar3.set(aVar3.f25376d + 4, localid3);
            aVar = aVar3;
            ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
            Activity activityC = l1Var.c();
            a1 a1Var = new a1(this.f301693d, this.f301696g, str, this.f301694e, this.f301695f);
            ds2.t tVar = new ds2.t();
            tVar.f215825a = a1Var;
            tVar.f215829e.f215830a = 7;
            ((b45.b0) a0Var).aa(activityC, aVar, str, tVar);
        } else {
            SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            kotlin.jvm.internal.o.g(media, "media");
            if (z17) {
                imagePath = com.tencent.mm.plugin.sns.model.i1.l(media);
                kotlin.jvm.internal.o.d(imagePath);
            } else {
                String strD = f6.d(l4.ga(), media.f408099d);
                kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
                String strT = pw3.x0.T(media);
                kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
                if (w6.k(strD.concat(strT))) {
                    imagePath = strD + pw3.x0.W(media);
                } else {
                    imagePath = "";
                }
            }
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("getThumbBitmap", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                kotlin.jvm.internal.o.g(imagePath, "path");
                if (!x8.K0(imagePath)) {
                    bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(com.tencent.mm.sdk.platformtools.x.e0(imagePath, 140, 140, is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a)), Exif.fromFile(imagePath).getOrientationInDegree() >= 0 ? r6 : 0);
                }
                SnsMethodCalculate.markEndTimeMs("getThumbBitmap", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                bitmap = bitmapS0;
            } else {
                SnsMethodCalculate.markStartTimeMs("getVideoThumb", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                kotlin.jvm.internal.o.g(imagePath, "imagePath");
                Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(imagePath);
                SnsMethodCalculate.markEndTimeMs("getVideoThumb", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
                bitmap = bitmapD0;
            }
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ma(l1Var.c(), str, bitmap, l1Var.c().getString(R.string.ya), z17 ? 3 : 2, new b1(this.f301693d, this.f301696g, str, this.f301694e, this.f301695f)).show();
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$addQuickShare$1");
        return f0Var2;
    }
}
