package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class eu extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f111720d;

    /* renamed from: e */
    public int f111721e;

    /* renamed from: f */
    public final /* synthetic */ Intent f111722f;

    /* renamed from: g */
    public final /* synthetic */ ku f111723g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu(Intent intent, ku kuVar, Continuation continuation) {
        super(2, continuation);
        this.f111722f = intent;
        this.f111723g = kuVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new eu(this.f111722f, this.f111723g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((eu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111721e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = this.f111722f;
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
            StringBuilder sb6 = new StringBuilder("REQUEST_CODE_CROP_FIX_IMAGE model: ");
            sb6.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayGenWidget", sb6.toString(), null);
            if ((captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null) == null || !com.tencent.mm.vfs.w6.k(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                StringBuilder sb7 = new StringBuilder("ERROR! filePath=");
                sb7.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveReplayGenWidget", sb7.toString(), null);
                return oh5.f0.f319900a;
            }
            String str2 = captureDataManager$CaptureVideoNormalModel.f146448f + "_normal_live_cover";
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            du duVar = new du(captureDataManager$CaptureVideoNormalModel, str2, null);
            this.f111720d = str2;
            this.f111721e = 1;
            if (kotlinx.coroutines.l.g(o0Var, duVar, this) == aVar) {
                return aVar;
            }
            str = str2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f111720d;
            ResultKt.throwOnFailure(obj);
        }
        ku kuVar = this.f111723g;
        kuVar.B = str;
        ImageView imageView = kuVar.f112364t;
        if (imageView != null) {
            md2.k4.f304092a.Q(imageView, str, Math.min(imageView.getWidth(), 500), Math.min(imageView.getHeight(), 500));
        }
        return oh5.f0.f319900a;
    }
}
