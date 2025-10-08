package xq2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import gf5.v30;
import sf2.r1;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFeedInfo f427013d;

    /* renamed from: e */
    public final /* synthetic */ p f427014e;

    /* renamed from: f */
    public final /* synthetic */ long f427015f;

    /* renamed from: g */
    public final /* synthetic */ byte[] f427016g;

    /* renamed from: h */
    public final /* synthetic */ Activity f427017h;

    public m(MegaVideoFeedInfo megaVideoFeedInfo, p pVar, long j16, byte[] bArr, Activity activity) {
        this.f427013d = megaVideoFeedInfo;
        this.f427014e = pVar;
        this.f427015f = j16;
        this.f427016g = bArr;
        this.f427017h = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42.p pVarS3;
        h42.p pVarS32;
        h42.p pVarS33;
        r1 r1VarD = sq2.i.d(this.f427013d);
        if (r1VarD != null) {
            this.f427014e.b(r1VarD.getFeedObject(), (int) this.f427015f);
            byte[] bArr = this.f427016g;
            Activity context = this.f427017h;
            if (bArr != null) {
                v30 from = new v30().parseFrom(bArr);
                int i16 = from.f245224o;
                int i17 = from.f245221i;
                int videoDuration = r1VarD.getFeedObject().getVideoDuration() * 1000;
                if (videoDuration > 0) {
                    g42.f fVar = new g42.f(3);
                    fVar.f236021i = videoDuration;
                    float f16 = videoDuration;
                    fVar.f236020h = (int) ((i16 / 100.0f) * f16);
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    if (jzVar != null && (pVarS33 = jzVar.S3()) != null) {
                        pVarS33.a(fVar);
                    }
                    g42.f fVar2 = new g42.f(3);
                    fVar2.f236021i = videoDuration;
                    fVar2.f236020h = (int) ((i17 / 100.0f) * f16);
                    jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    if (jzVar2 != null && (pVarS32 = jzVar2.S3()) != null) {
                        pVarS32.a(fVar2);
                    }
                }
            }
            g42.f fVar3 = new g42.f(6);
            fVar3.f236022j = r1VarD.getItemId();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar3 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar3 == null || (pVarS3 = jzVar3.S3()) == null) {
                return;
            }
            pVarS3.a(fVar3);
        }
    }
}
