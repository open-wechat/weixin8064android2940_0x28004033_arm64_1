package b25;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p53.r1;

/* loaded from: classes3.dex */
public final class h0 extends t43.i {

    /* renamed from: g */
    public final Map f11402g;

    /* renamed from: h */
    public final Map f11403h;

    /* renamed from: i */
    public final Map f11404i;

    /* renamed from: m */
    public final oh5.g f11405m;

    /* renamed from: n */
    public final oh5.g f11406n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11402g = new LinkedHashMap();
        this.f11403h = new LinkedHashMap();
        this.f11404i = new LinkedHashMap();
        this.f11405m = oh5.h.a(b0.f11357d);
        this.f11406n = oh5.h.a(a0.f11354d);
    }

    public static final void O3(h0 h0Var, l43.k kVar, String str) {
        h0Var.getClass();
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarA = com.tencent.mm.plugin.sight.base.f.f152658a.a(str);
        if (bVarA == null) {
            m2.e("MediaGallery.ChatLiveStateManager", "checkVideoInfo failed, mediaId: " + kVar.getId() + " , mediaLevel: " + kVar.getLevel().name() + " , videoPath: " + str, null);
            return;
        }
        q43.f fVarE = kVar.e();
        String strC = fVarE != null ? fVarE.c() : null;
        MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
        ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(strC, mMBitmapFactory$Options);
        if (bitmapD != null) {
            m2.j("MediaGallery.ChatLiveStateManager", "bitmap recycled %s", bitmapD);
            bitmapD.recycle();
        }
        int i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
        int i17 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
        boolean z16 = t2.c(i16, i17) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
        boolean z17 = t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
        if (z16 || z17) {
            i17 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
            i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(strC);
        if (iA == 90 || iA == 270) {
            int i18 = i17;
            i17 = i16;
            i16 = i18;
        }
        t43.d dVar = new t43.d(bVarA.f152649t, bVarA.f152648s, ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).fa(str), i16, i17);
        t43.b bVarR3 = h0Var.R3((w) kVar);
        StringBuilder sb6 = new StringBuilder("parserLiveInfo MMBitmapFactory.decodeFile , mediaId: ");
        sb6.append(kVar.getId());
        sb6.append(" , imageWidth: ");
        sb6.append(i16);
        sb6.append(" , imageHeight: ");
        sb6.append(i17);
        sb6.append(" isHorizontalLong: ");
        sb6.append(z16);
        sb6.append(" isVerticalLong: ");
        sb6.append(z17);
        sb6.append(" imageHDFileLen: ");
        sb6.append(bVarR3 != null ? Long.valueOf(bVarR3.f361408b) : null);
        sb6.append(" videoHDFileLen: ");
        sb6.append(bVarR3 != null ? Long.valueOf(bVarR3.f361410d) : null);
        sb6.append(" videoInfo:");
        sb6.append(bVarA);
        m2.j("MediaGallery.ChatLiveStateManager", sb6.toString(), null);
        h0Var.f11403h.put(h0Var.L3(kVar), dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(b25.h0 r18, b25.w r19, e30.d r20, java.lang.String r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b25.h0.P3(b25.h0, b25.w, e30.d, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // t43.i
    public void K3() {
        us4.i.d(this.f361443f, null, new y(this, null), 1, null);
    }

    public final HashSet Q3() {
        return (HashSet) ((oh5.n) this.f11406n).getValue();
    }

    public t43.b R3(l43.k mediaInfo) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        w wVar = (w) mediaInfo;
        Map map = this.f11404i;
        if (((LinkedHashMap) map).get(mediaInfo.getId()) == null) {
            on4.d dVar = new on4.d();
            String strJ = wVar.f11436a.j();
            kotlin.jvm.internal.o.f(strJ, "getContent(...)");
            dVar.fromXml(strJ);
            long length = dVar.o().getLength();
            long jW = dVar.o().w();
            on4.c cVarY = dVar.o().y();
            long jS = cVarY != null ? cVarY.s() : 0L;
            on4.c cVarY2 = dVar.o().y();
            long jR = cVarY2 != null ? cVarY2.r() : 0L;
            on4.c cVarY3 = dVar.o().y();
            long jT = cVarY3 != null ? cVarY3.t() : 0L;
            e eVar = e.f11383a;
            i8 msg = wVar.f11436a;
            kotlin.jvm.internal.o.g(msg, "msg");
            map.put(mediaInfo.getId(), new t43.b(length, jW, jS, jR, jT, ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).ya(msg) <= 0));
        }
        return (t43.b) ((LinkedHashMap) map).get(mediaInfo.getId());
    }

    public final HashSet S3() {
        return (HashSet) ((oh5.n) this.f11405m).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object T3(b25.w r23, e30.d r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b25.h0.T3(b25.w, e30.d, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void U3(l43.k mediaInfo, t43.g listener) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f361441d.put(mediaInfo.getId(), new WeakReference(listener));
        w wVar = mediaInfo instanceof w ? (w) mediaInfo : null;
        if (wVar == null) {
            return;
        }
        if (r1.a(((w) mediaInfo).f11436a)) {
            m2.e("MediaGallery.ChatLiveStateManager", "updateState SEC_INVALID, isSecExpired. mediaId: " + mediaInfo.getId(), null);
            t43.i.N3(this, mediaInfo, t43.e.f361428p, null, null, null, 14, null);
            return;
        }
        mediaInfo.getId();
        e30.d dVarH = wVar.h();
        if (dVarH == null) {
            m2.e("MediaGallery.ChatLiveStateManager", "updateState INVALID, videoDownloadParam null. mediaId: " + mediaInfo.getId(), null);
            t43.i.N3(this, mediaInfo, t43.e.f361427o, null, null, null, 14, null);
            return;
        }
        e30.d dVarG = wVar.g();
        if (dVarG == null) {
            m2.e("MediaGallery.ChatLiveStateManager", "updateState INVALID, imageDownloadParam null. mediaId: " + mediaInfo.getId(), null);
            t43.i.N3(this, mediaInfo, t43.e.f361427o, null, null, null, 14, null);
            return;
        }
        String id6 = mediaInfo.getId();
        x xVar = new x(wVar, new f0(this, mediaInfo));
        this.f11402g.put(id6, xVar);
        dVarG.f218119n = new WeakReference(xVar);
        dVarH.f218119n = new WeakReference(xVar);
        us4.i.d(this.f361443f, null, new e0(dVarH, dVarG, mediaInfo, this, wVar, null), 1, null);
    }
}
