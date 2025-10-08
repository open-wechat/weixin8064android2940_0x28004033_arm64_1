package a14;

import android.content.Context;
import br.q;
import bv4.n0;
import com.tencent.mm.autogen.events.SnsLivePhotoMenuEvent;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import nt1.z;
import oh5.f0;
import qt1.u;
import tz3.e0;
import vh5.l;
import vj.u7;
import wq4.q84;

/* loaded from: classes4.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsLivePhotoMenuEvent f564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q84 f566g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SnsLivePhotoMenuEvent snsLivePhotoMenuEvent, b bVar, q84 q84Var, Continuation continuation) {
        super(2, continuation);
        this.f564e = snsLivePhotoMenuEvent;
        this.f565f = bVar;
        this.f566g = q84Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        a aVar = new a(this.f564e, this.f565f, this.f566g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        Object objInvokeSuspend = ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Object objC;
        int i16;
        String string;
        vq.b bVarAa;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f563d;
        f0 f0Var = f0.f319900a;
        q84 q84Var = this.f566g;
        b bVar = this.f565f;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f564e.f52162g.f212518a == 3) {
                SnsMethodCalculate.markStartTimeMs("access$getShareHelper$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                e0 e0Var = bVar.f568b;
                SnsMethodCalculate.markEndTimeMs("access$getShareHelper$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                this.f563d = 1;
                objC = e0Var.c(34, q84Var, this);
                if (objC == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
                    return aVar;
                }
            }
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
            return f0Var;
        }
        if (i17 != 1) {
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
            throw illegalStateException;
        }
        ResultKt.throwOnFailure(obj);
        objC = obj;
        String videoPath = (String) objC;
        if (videoPath == null || videoPath.length() == 0) {
            m2.e("MicroMsg.SnsLivePhotoShareHelper", "videoPath is error", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
            return f0Var;
        }
        String strR = i1.r(q84Var);
        m2.j("MicroMsg.SnsLivePhotoShareHelper", "videoDownloadFinish videoPath: " + videoPath + " imgPath: " + strR, null);
        SnsMethodCalculate.markStartTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        nz3.p pVar = bVar.f573g;
        SnsMethodCalculate.markEndTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        String strF1 = pVar != null ? pVar.f1() : "";
        int i18 = q84Var.Y;
        int i19 = (int) (q84Var.R * 1000);
        SnsMethodCalculate.markStartTimeMs("getReportScene", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        SnsMethodCalculate.markEndTimeMs("getReportScene", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        int i26 = bVar.f567a;
        SnsMethodCalculate.markStartTimeMs("access$getContext$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        Context context = bVar.f569c;
        SnsMethodCalculate.markEndTimeMs("access$getContext$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
        if (context == null) {
            o.o("context");
            throw null;
        }
        o.d(strR);
        long j16 = q84Var.Z;
        SnsMethodCalculate.markStartTimeMs("exportLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper");
        o.g(videoPath, "videoPath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.SnsLivePhotoExportHelper", "exportLivePhoto >> snsId: " + strF1 + ", mediaIndex: " + i18 + ", videoPath: " + videoPath + ", coverPath: " + strR + ", coverTimeStampMs: " + j16, null);
        if (pw3.x0.D(strR) == 4) {
            StringBuilder sb6 = new StringBuilder();
            i16 = i19;
            sb6.append(w6.i(strR, false));
            sb6.append("_tmp");
            string = sb6.toString();
            w6.v(w6.s(strR));
            ((z) ((u) n0.c(u.class))).Ca(w6.i(strR, false), string, 2);
        } else {
            i16 = i19;
            string = strR;
        }
        vq.b bVarAa2 = ((q) ((u7) n0.c(u7.class))).aa("check_file");
        if (bVarAa2 == null || (bVarAa = ((q) ((u7) n0.c(u7.class))).aa("check_permission")) == null) {
            SnsMethodCalculate.markEndTimeMs("exportLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper");
        } else {
            String strA = mt4.c.a("jpg");
            m2.j("MicroMsg.SnsLivePhotoExportHelper", "exportPath: " + strA + " destCoverPath: " + string, null);
            kotlinx.coroutines.l.d(y0.a(p1.f293216c.plus(r3.a(null, 1, null))), null, null, new b14.b(bVarAa, bVarAa2, videoPath, string, strA, j16, jCurrentTimeMillis, context, strF1, i18, i26, i16, null), 3, null);
            SnsMethodCalculate.markEndTimeMs("exportLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1$callback$1");
        return f0Var;
    }
}
