package pe0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public class l extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @dt4.a
    public ft4.b handleConvertDataToBitmap(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleConvertDataToBitmap");
        zs4.c cVar = (zs4.c) state.i("Common_ImageViewRef");
        Bitmap bitmap = action.f326702c;
        if (bitmap == null) {
            return new ct4.v(null, 1, null);
        }
        vu0.a aVarB = vu0.a.b();
        String str = action.f326701b;
        aVarB.o(str, bitmap);
        return new s(str, bitmap, cVar);
    }

    @dt4.a
    public ft4.b handleDataFromFile(ct4.z state, q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleDataFromFile");
        k kVar = (k) state.i("Common_BitmapOptions");
        String str = action.f326729b;
        byte[] bArr = action.f326731d;
        return bArr != null ? new d(str, bArr, kVar) : new iu0.b(str, action.f326730c);
    }

    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleDataFromRemote");
        k kVar = (k) state.i("Common_BitmapOptions");
        byte[] bArr = action.f272449d;
        return bArr != null ? new d(action.f272447b, bArr, kVar) : new ct4.v(null, 1, null);
    }

    @dt4.a
    public ft4.b handleShowImageDone(ct4.z state, t action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleShowImageDone");
        return new ct4.a0(null, 1, null);
    }

    @Override // ct4.f
    public String i() {
        return h().k("Common_ImageKey");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct4.f
    public ft4.b l(ct4.z state) {
        ImageView imageView;
        kotlin.jvm.internal.o.g(state, "state");
        r6 r6Var = (r6) h().i("Common_TempFolder");
        String strK = h().k("Common_ImageKey");
        k kVar = (k) h().i("Common_BitmapOptions");
        zs4.c cVar = (zs4.c) h().i("Common_ImageViewRef");
        Boolean bool = (Boolean) h().d("Common_ForceRefresh");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String strO = new r6(r6Var, strK).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (zBooleanValue) {
            vu0.a.b().p(strK);
        }
        Bitmap bitmapE = vu0.a.b().e(strK);
        if (bitmapE != null) {
            ImageView imageView2 = (ImageView) cVar.get();
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmapE);
            }
            m2.j("MicroMsg.ImageLoader.CommonImageLoaderFlowPPC", "onCreateAfter setImageBitmap From Cache ".concat(strK), null);
            return new ct4.a0(null, 1, null);
        }
        ImageView imageView3 = (ImageView) cVar.get();
        if (imageView3 != null) {
            imageView3.setTag(R.id.h9z, strK);
        }
        if (kVar.f326715e != 0) {
            ImageView imageView4 = (ImageView) cVar.get();
            if (imageView4 != null) {
                imageView4.setImageResource(kVar.f326715e);
            }
        } else if (kVar.f326716f != null) {
            ImageView imageView5 = (ImageView) cVar.get();
            if (imageView5 != null) {
                imageView5.setImageBitmap(kVar.f326716f);
            }
        } else if (kVar.f326717g != null && (imageView = (ImageView) cVar.get()) != null) {
            imageView.setImageDrawable(kVar.f326717g);
        }
        return new p(strK, strO);
    }

    public final void m(ct4.z state, String prefix) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        if (state.h("Common_StartTimestamp", 0L) > 0) {
            h().k("Common_ImageKey");
            SystemClock.elapsedRealtime();
        }
    }
}
