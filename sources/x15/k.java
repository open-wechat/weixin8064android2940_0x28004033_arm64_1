package x15;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ l f419452d;

    /* renamed from: e */
    public final /* synthetic */ q43.f f419453e;

    /* renamed from: f */
    public final /* synthetic */ q43.i f419454f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, q43.f fVar, q43.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f419452d = lVar;
        this.f419453e = fVar;
        this.f419454f = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f419452d, this.f419453e, this.f419454f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmapE;
        int i16;
        int i17;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l lVar = this.f419452d;
        lVar.getClass();
        q43.f loadParam = this.f419453e;
        o.g(loadParam, "loadParam");
        if (eo.i.b()) {
            System.currentTimeMillis();
            String strC = loadParam.c();
            if (x8.K0(strC) || !w6.k(strC)) {
                bitmapE = null;
            } else {
                q43.b bVar = lVar.f419456b;
                Bitmap bitmapB = bVar.b(loadParam);
                if (bitmapB == null) {
                    MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
                    ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
                    Bitmap bitmapD = com.tencent.mm.graphics.e.d(strC, mMBitmapFactory$Options);
                    if (bitmapD != null) {
                        m2.j("MediaGallery.DiskImageLoader", "bitmap recycled %s", bitmapD);
                        bitmapD.recycle();
                    }
                    this.f419454f.b(loadParam, mMBitmapFactory$Options);
                    boolean z16 = t2.c(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
                    boolean z17 = t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
                    if (z16 || z17) {
                        i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
                        i17 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
                    } else {
                        i17 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
                        i16 = 960;
                    }
                    int iA = com.tencent.mm.sdk.platformtools.l.a(strC);
                    if (iA != 90 && iA != 270) {
                        int i18 = i16;
                        i16 = i17;
                        i17 = i18;
                    }
                    Bitmap bitmapO = x.O(strC, i17, i16, false);
                    if (bitmapO == null) {
                        m2.e("MediaGallery.DiskImageLoader", "extractThumbNail fail, temBmp is null, filePath = " + strC, null);
                        bitmapE = null;
                    } else {
                        bitmapB = x.s0(bitmapO, iA);
                        bVar.a(loadParam, bitmapB);
                        System.currentTimeMillis();
                        w6.l(strC);
                    }
                }
                bitmapE = bitmapB;
            }
        } else {
            bitmapE = com.tencent.mm.graphics.e.e(a3.f181960a.getResources(), R.drawable.bkr);
        }
        q43.f fVar = this.f419453e;
        us4.i.c(lVar.f419458d, null, new j(bitmapE != null, fVar, this.f419454f, new q43.h(bitmapE, null, fVar, 2, null), null), 1, null);
        return f0.f319900a;
    }
}
