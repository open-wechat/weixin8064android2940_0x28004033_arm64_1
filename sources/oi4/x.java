package oi4;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.sdk.platformtools.y1;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f320079f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RectF f320080g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f320081h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f320082i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, String str, RectF rectF, String str2, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f320078e = mMFTSImageRecognitionUI;
        this.f320079f = str;
        this.f320080g = rectF;
        this.f320081h = str2;
        this.f320082i = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f320078e, this.f320079f, this.f320080g, this.f320081h, this.f320082i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f320077d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320078e;
            String str = mMFTSImageRecognitionUI.f171629n;
            if (str == null) {
                kotlin.jvm.internal.o.o("imgPath");
                throw null;
            }
            String strE = "";
            if (str.length() == 0) {
                Object obj2 = MMFTSImageRecognitionUI.M6(mMFTSImageRecognitionUI).get("base64ImageData");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.length() > 0) {
                    String strD = si4.b.f356657a.d(str2);
                    if (strD == null) {
                        strD = "";
                    }
                    mMFTSImageRecognitionUI.f171629n = strD;
                }
            }
            si4.b bVar = si4.b.f356657a;
            String str3 = mMFTSImageRecognitionUI.f171629n;
            if (str3 == null) {
                kotlin.jvm.internal.o.o("imgPath");
                throw null;
            }
            if (y1.c(str3)) {
                Bitmap bitmapC = com.tencent.mm.graphics.e.c(str3);
                if (bitmapC != null) {
                    strE = bVar.e(bitmapC, true);
                }
            } else {
                strE = str3;
            }
            mMFTSImageRecognitionUI.f171629n = strE;
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w wVar = new w(this.f320078e, this.f320079f, this.f320080g, this.f320081h, this.f320082i, null);
            this.f320077d = 1;
            if (kotlinx.coroutines.l.g(f3Var, wVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
