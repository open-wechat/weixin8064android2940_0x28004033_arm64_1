package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f111517d;

    /* renamed from: e */
    public Object f111518e;

    /* renamed from: f */
    public Object f111519f;

    /* renamed from: g */
    public int f111520g;

    /* renamed from: h */
    public final /* synthetic */ Intent f111521h;

    /* renamed from: i */
    public final /* synthetic */ i1 f111522i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Intent intent, i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f111521h = intent;
        this.f111522i = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f111521h, this.f111522i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String str;
        i1 i1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111520g;
        i1 i1Var2 = this.f111522i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = this.f111521h;
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
            StringBuilder sb6 = new StringBuilder("REQUEST_CODE_CROP_FIX_IMAGE model: ");
            sb6.append(captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", sb6.toString(), null);
            if (captureDataManager$CaptureVideoNormalModel != null) {
                Boolean bool = captureDataManager$CaptureVideoNormalModel.f146450h;
                kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
                if (!bool.booleanValue() || com.tencent.mm.sdk.platformtools.x8.K0(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                    tw4.u7.makeText(i1Var2.f112032d, R.string.cih, 0).show();
                } else {
                    String str2 = captureDataManager$CaptureVideoNormalModel.f146448f + "_game_live_cover_" + i1Var2.f112041p;
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
                    c1 c1Var = new c1(captureDataManager$CaptureVideoNormalModel, str2, null);
                    this.f111517d = captureDataManager$CaptureVideoNormalModel;
                    this.f111518e = i1Var2;
                    this.f111519f = str2;
                    this.f111520g = 1;
                    if (kotlinx.coroutines.l.g(o0Var, c1Var, this) == aVar) {
                        return aVar;
                    }
                    str = str2;
                    i1Var = i1Var2;
                }
            }
            i1Var2.f112035g.onChange();
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) this.f111519f;
        i1Var = (i1) this.f111518e;
        ResultKt.throwOnFailure(obj);
        md2.k4 k4Var = md2.k4.f304092a;
        ImageView imageView = i1Var.f112033e;
        k4Var.Q(imageView, str, Math.min(imageView.getWidth(), 500), Math.min(i1Var.f112033e.getHeight(), 500));
        i1Var.f112037i = str;
        i1Var.f112038m = "";
        i1Var.f112039n = null;
        xd2.g.f422657a.f(i1Var.f112037i, i1Var.f112041p);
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
        i1Var.a(i18);
        i1Var2.f112035g.onChange();
        return oh5.f0.f319900a;
    }
}
