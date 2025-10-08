package sc4;

import android.content.ContentValues;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import ei3.r;
import gl.p0;
import ht4.i0;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import lt4.c1;
import lt4.h0;
import oh5.f0;
import t5.v;
import th5.n;
import uh5.f;
import vh5.l;
import wq4.c40;

/* loaded from: classes4.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f354782d;

    /* renamed from: e, reason: collision with root package name */
    public Object f354783e;

    /* renamed from: f, reason: collision with root package name */
    public Object f354784f;

    /* renamed from: g, reason: collision with root package name */
    public int f354785g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RemuxBackgroundWork f354786h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RemuxBackgroundWork remuxBackgroundWork, Continuation continuation) {
        super(2, continuation);
        this.f354786h = remuxBackgroundWork;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f354786h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean zContains;
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f354785g;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        m2.j(this.f354786h.f166050o, "deWork start: " + Thread.currentThread().getName(), null);
        String strC = this.f354786h.f8141e.f8148b.c("KEY_EXPORT_BACKGROUND_WORK_TAG_ID");
        d dVar = new d(strC);
        RemuxBackgroundWork remuxBackgroundWork = this.f354786h;
        this.f354782d = strC;
        this.f354783e = dVar;
        this.f354784f = remuxBackgroundWork;
        this.f354785g = 1;
        n nVar = new n(f.b(this));
        c cVar = new c(remuxBackgroundWork, nVar);
        m2.j(remuxBackgroundWork.f166050o, "suspend " + Thread.currentThread().getName() + "\uff0c workTagId: " + strC, null);
        a aVar2 = a.f354773a;
        synchronized (aVar2) {
            m2.j("MicroMsg.RemuxBackgroundManager", "isWorkInRunningList >> " + strC, null);
            zContains = strC == null ? false : a.f354774b.contains(strC);
        }
        if (zContains) {
            m2.j(remuxBackgroundWork.f166050o, "work is repeat no to do", null);
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(new v()));
        } else {
            oh5.l lVarI = RemuxBackgroundWork.i(remuxBackgroundWork, strC);
            boolean zBooleanValue = ((Boolean) lVarI.f319907d).booleanValue();
            p0 p0Var = (p0) lVarI.f319908e;
            if (zBooleanValue) {
                o.d(strC);
                o.d(p0Var);
                int i17 = p0Var.field_work_type;
                m2.j(remuxBackgroundWork.f166050o, "checkWorkIsFinish >> workType: " + i17 + ", workTagId: " + strC, null);
                if (i17 == 4007 || i17 == 4008) {
                    Result.Companion companion2 = Result.INSTANCE;
                    nVar.resumeWith(Result.m311constructorimpl(new v()));
                } else {
                    synchronized (aVar2) {
                        m2.j("MicroMsg.RemuxBackgroundManager", "addRunningWorkToList >> ".concat(strC), null);
                        a.f354774b.add(strC);
                    }
                    int i18 = p0Var.field_work_type;
                    String field_output_video_path = p0Var.field_output_video_path;
                    o.f(field_output_video_path, "field_output_video_path");
                    long j16 = p0Var.field_start_remux_time_stamp;
                    String str = remuxBackgroundWork.f166050o;
                    m2.j(str, "dealIsReStartWork >> workTagId: " + strC + ", workType: " + i18 + ", startWorkTime: " + j16, null);
                    if (j16 == 0 || i18 == 4007) {
                        z16 = false;
                    } else {
                        m2.j(str, "is go to restart work", null);
                        w6.h(field_output_video_path);
                        z16 = true;
                    }
                    rc4.e eVar = rc4.e.f344350a;
                    long j17 = p0Var.field_start_remux_time_stamp;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    i0 i0VarA = eVar.a();
                    lt4.i0 i0Var = p0.R;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_killed_process_restart", Integer.valueOf(z16 ? 1 : 2));
                    contentValues.put("start_remux_time_stamp", Long.valueOf(z16 ? j17 : jCurrentTimeMillis));
                    h0 h0VarJ = p0.S.j(strC);
                    c1 c1VarJ = p0.R.j(contentValues);
                    c1VarJ.b(h0VarJ);
                    m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "updateIsKilledProcessRestart >> workTagId: " + strC + ", isKill: " + z16 + ", result: " + c1VarJ.a().f(i0VarA) + ", startMuxTimeStamp: " + j17 + ", startMuxTimeStampCurrent: " + jCurrentTimeMillis, null);
                    c40 c40Var = new c40();
                    try {
                        c40Var.parseFrom(p0Var.field_composition_info);
                        byte[] field_video_param = p0Var.field_video_param;
                        o.f(field_video_param, "field_video_param");
                        VideoTransPara videoTransParaK = RemuxBackgroundWork.k(remuxBackgroundWork, field_video_param);
                        int iB = remuxBackgroundWork.f8141e.f8148b.b("KEY_EXPORT_ABA_FLAG", 0);
                        int iB2 = remuxBackgroundWork.f8141e.f8148b.b("KEY_EXPORT_TARGET_VIDEO_BITRATE", 0);
                        int iB3 = remuxBackgroundWork.f8141e.f8148b.b("KEY_EXPORT_TEC_SCENE", 0);
                        m2.j(remuxBackgroundWork.f166050o, "getEncodeFromDB", null);
                        r rVar = new r(p0Var.field_encode_target_width, p0Var.field_encode_target_height, p0Var.field_encode_video_bitrate, 0, p0Var.field_encode_frame_rate, p0Var.field_source_video_rotate, 0, 0, false, false, 0, 0, p0Var.field_encode_qp_switch, 0, 12232, null);
                        String str2 = p0Var.field_output_video_path;
                        RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
                        recordConfigProvider.f146462n = videoTransParaK;
                        recordConfigProvider.B = str2;
                        recordConfigProvider.F = 2;
                        nc4.r.f309981a.c(c40Var, recordConfigProvider, iB3, rVar, iB, iB2, cVar, strC, dVar);
                    } catch (IOException unused) {
                        m2.e(remuxBackgroundWork.f166050o, "parse byte error", null);
                        Result.Companion companion3 = Result.INSTANCE;
                        nVar.resumeWith(Result.m311constructorimpl(new v()));
                    }
                }
            } else {
                m2.e(remuxBackgroundWork.f166050o, "checkDataBeforeRemux is false", null);
                Result.Companion companion4 = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(new v()));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar3 = uh5.a.f373049d;
        return objA == aVar ? aVar : objA;
    }
}
