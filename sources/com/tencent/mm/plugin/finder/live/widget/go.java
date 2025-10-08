package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class go extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f111914d;

    /* renamed from: e */
    public int f111915e;

    /* renamed from: f */
    public final /* synthetic */ Intent f111916f;

    /* renamed from: g */
    public final /* synthetic */ so f111917g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(Intent intent, so soVar, Continuation continuation) {
        super(2, continuation);
        this.f111916f = intent;
        this.f111917g = soVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new go(this.f111916f, this.f111917g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((go) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111915e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        so soVar = this.f111917g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = this.f111916f;
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
            StringBuilder sb6 = new StringBuilder("REQUEST_CODE_CROP_FIX_IMAGE model: ");
            sb6.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", sb6.toString(), null);
            if ((captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null) == null || !com.tencent.mm.vfs.w6.k(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
                StringBuilder sb7 = new StringBuilder("ERROR! filePath=");
                sb7.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLivePostCoverWidget", sb7.toString(), null);
                return f0Var;
            }
            String str2 = captureDataManager$CaptureVideoNormalModel.f146448f + "_normal_live_cover_" + System.currentTimeMillis();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            fo foVar = new fo(soVar, captureDataManager$CaptureVideoNormalModel, str2, null);
            this.f111914d = str2;
            this.f111915e = 1;
            if (kotlinx.coroutines.l.g(o0Var, foVar, this) == aVar) {
                return aVar;
            }
            str = str2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f111914d;
            ResultKt.throwOnFailure(obj);
        }
        ImageView imageView = soVar.f113144m;
        if (imageView != null) {
            md2.k4.f304092a.Q(imageView, str, Math.min(imageView.getWidth(), 500), Math.min(imageView.getHeight(), 500));
        }
        so.O3(soVar, str);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        int i17 = yc2.h0.f433913i.P;
        yc2.o1 o1Var = yc2.o1.f434185e;
        int i18 = 6;
        if (i17 != 6) {
            yc2.o1 o1Var2 = yc2.o1.f434185e;
            i18 = 7;
            if (i17 != 7) {
                i18 = 8;
            }
        }
        soVar.Q3(i18);
        return f0Var;
    }
}
