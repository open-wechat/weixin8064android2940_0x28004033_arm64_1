package oi4;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;
import java.io.UnsupportedEncodingException;

/* loaded from: classes9.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMFTSImageRecognitionUI f320064d;

    /* renamed from: e */
    public final /* synthetic */ String f320065e;

    /* renamed from: f */
    public final /* synthetic */ RectF f320066f;

    /* renamed from: g */
    public final /* synthetic */ String f320067g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f320068h;

    public v(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, String str, RectF rectF, String str2, kotlin.jvm.internal.h0 h0Var) {
        this.f320064d = mMFTSImageRecognitionUI;
        this.f320065e = str;
        this.f320066f = rectF;
        this.f320067g = str2;
        this.f320068h = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320064d;
        String str = mMFTSImageRecognitionUI.f171629n;
        if (str == null) {
            kotlin.jvm.internal.o.o("imgPath");
            throw null;
        }
        mMFTSImageRecognitionUI.getClass();
        si4.b bVar = si4.b.f356657a;
        Bitmap bitmapC = com.tencent.mm.graphics.e.c(bVar.c(str));
        String strB = bitmapC != null ? bVar.b(bitmapC, TAVExporter.VIDEO_EXPORT_WIDTH, true) : null;
        if (strB != null) {
            mMFTSImageRecognitionUI.f171629n = strB;
        }
        String str2 = this.f320065e;
        boolean z16 = str2.length() > 0;
        String str3 = this.f320067g;
        RectF rectF = this.f320066f;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("skip upload with preRequestKey key=");
            sb6.append(str2);
            sb6.append(" rect=");
            sb6.append(rectF != null ? rectF.toString() : null);
            m2.j("MicroMsg.MMFTSImageRecognitionUI", sb6.toString(), null);
            String str4 = mMFTSImageRecognitionUI.f171629n;
            if (str4 == null) {
                kotlin.jvm.internal.o.o("imgPath");
                throw null;
            }
            if (rectF == null) {
                rectF = new RectF();
            }
            MMFTSImageRecognitionUI.N6(mMFTSImageRecognitionUI, new b(str2, str4, rectF, str3).toString());
            return;
        }
        if (mMFTSImageRecognitionUI.Q6() != 13) {
            kotlinx.coroutines.l.d(mMFTSImageRecognitionUI.getLifecycleAsyncScope(), null, null, new u(mMFTSImageRecognitionUI, null), 3, null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("skip upload with scanQuery=");
        kotlin.jvm.internal.h0 h0Var = this.f320068h;
        sb7.append((String) h0Var.f292782d);
        sb7.append(" rect=");
        sb7.append(rectF != null ? rectF.toString() : null);
        m2.j("MicroMsg.MMFTSImageRecognitionUI", sb7.toString(), null);
        String str5 = (String) h0Var.f292782d;
        String str6 = mMFTSImageRecognitionUI.f171629n;
        if (str6 == null) {
            kotlin.jvm.internal.o.o("imgPath");
            throw null;
        }
        if (rectF == null) {
            rectF = new RectF();
        }
        MMFTSImageRecognitionUI.N6(mMFTSImageRecognitionUI, new a(str5, str6, rectF, str3).toString());
    }
}
