package r30;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import ct4.a0;
import ct4.r;
import ct4.v;
import ct4.z;
import d30.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @dt4.a
    public ft4.b handleConvertDataToBitmap(z state, f30.b action) {
        o.g(state, "state");
        o.g(action, "action");
        m(state, "handleConvertDataToBitmap");
        Bitmap bitmap = action.f225752c;
        if (bitmap == null) {
            return new v(null, 1, null);
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        mn0.h hVar = (mn0.h) c2.ya().f67012d;
        String str = action.f225751b;
        hVar.put(str, bitmap);
        return new f30.e(str, bitmap);
    }

    @dt4.a
    public ft4.b handleDataFromFile(z state, f30.d action) {
        o.g(state, "state");
        o.g(action, "action");
        m(state, "handleDataFromFile");
        String str = action.f225754b;
        byte[] bArr = action.f225756d;
        if (bArr != null) {
            return new f30.a(str, bArr, action.f225755c);
        }
        return !((((g73.e) state.i("key_msg_info")).k() & 1) > 0) ? new iu0.d(str) : new v(null, 1, null);
    }

    @dt4.a
    public ft4.b handleDataFromRemote(z state, iu0.e action) {
        o.g(state, "state");
        o.g(action, "action");
        m(state, "handleDataFromRemote");
        byte[] bArr = action.f272452c;
        return bArr != null ? new f30.a(action.f272451b, bArr, false) : new v(null, 1, null);
    }

    @dt4.a
    public ft4.b handleShowImageDone(z state, f30.f action) {
        o.g(state, "state");
        o.g(action, "action");
        m(state, "handleShowImageDone");
        return new a0(null, 1, null);
    }

    @Override // ct4.f
    public String i() {
        return h().k("Common_ImageKey");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct4.f
    public ft4.b l(z state) {
        ImageView imageView;
        ImageView imageView2;
        o.g(state, "state");
        String strK = h().k("Common_ImageKey");
        Boolean bool = (Boolean) h().d("Common_ForceRefresh");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        zs4.c cVar = (zs4.c) h().d("Common_ImageViewRef");
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        rj.j jVar = c2.ya().f67012d;
        if (zBooleanValue) {
            ((mn0.h) jVar).remove(strK);
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).i(strK);
        if (bitmap == null) {
            if (cVar != null && (imageView = (ImageView) cVar.get()) != null) {
                imageView.setImageDrawable(null);
                imageView.setBackgroundResource(R.drawable.lw);
            }
            m2.j("MicroMsg.ImgDownload.MsgImgImageLoaderFlowPPC", "onCreateAfter setImageBitmap From File " + strK + " forceRefresh:" + zBooleanValue, null);
            return new f30.c(strK);
        }
        if (cVar != null && (imageView2 = (ImageView) cVar.get()) != null) {
            imageView2.setImageBitmap(bitmap);
            imageView2.setBackgroundDrawable(null);
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            int i16 = layoutParams != null ? layoutParams.width : 0;
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            int i17 = layoutParams2 != null ? layoutParams2.height : 0;
            Object tag = imageView2.getTag(R.id.thl);
            if (tag != null) {
                View view = tag instanceof View ? (View) tag : null;
                if (view != null) {
                    view.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                }
            }
            Object tag2 = imageView2.getTag(R.id.thm);
            if (tag2 != null) {
                View view2 = tag2 instanceof View ? (View) tag2 : null;
                if (view2 != null) {
                    view2.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                }
            }
        }
        m2.j("MicroMsg.ImgDownload.MsgImgImageLoaderFlowPPC", "onCreateAfter setImageBitmap From Cache " + strK, null);
        return new a0(null, 1, null);
    }

    public final void m(z zVar, String str) {
        if (zVar.h("Common_StartTimestamp", 0L) > 0) {
            h().k("Common_ImageKey");
            SystemClock.elapsedRealtime();
        }
    }
}
