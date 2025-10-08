package nc4;

import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import t5.c0;
import t5.d0;
import t5.t0;
import wq4.c40;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f309915d;

    /* renamed from: e */
    public int f309916e;

    /* renamed from: f */
    public final /* synthetic */ String f309917f;

    /* renamed from: g */
    public final /* synthetic */ RecordConfigProvider f309918g;

    /* renamed from: h */
    public final /* synthetic */ int f309919h;

    /* renamed from: i */
    public final /* synthetic */ int f309920i;

    /* renamed from: m */
    public final /* synthetic */ String f309921m;

    /* renamed from: n */
    public final /* synthetic */ j f309922n;

    /* renamed from: o */
    public final /* synthetic */ ei3.r f309923o;

    /* renamed from: p */
    public final /* synthetic */ h0 f309924p;

    /* renamed from: q */
    public final /* synthetic */ h0 f309925q;

    /* renamed from: r */
    public final /* synthetic */ c40 f309926r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, RecordConfigProvider recordConfigProvider, int i16, int i17, String str2, j jVar, ei3.r rVar, h0 h0Var, h0 h0Var2, c40 c40Var, Continuation continuation) {
        super(2, continuation);
        this.f309917f = str;
        this.f309918g = recordConfigProvider;
        this.f309919h = i16;
        this.f309920i = i17;
        this.f309921m = str2;
        this.f309922n = jVar;
        this.f309923o = rVar;
        this.f309924p = h0Var;
        this.f309925q = h0Var2;
        this.f309926r = c40Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f309917f, this.f309918g, this.f309919h, this.f309920i, this.f309921m, this.f309922n, this.f309923o, this.f309924p, this.f309925q, this.f309926r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f309916e;
        f0 f0Var = f0.f319900a;
        int i18 = this.f309919h;
        String workTagId = this.f309917f;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.VideoBackgroundRemuxChain", "dealBackgroundWork >> workTagId: " + workTagId + ", confirmEditTimeStamp: " + jCurrentTimeMillis, null);
            RecordConfigProvider recordConfigProvider = this.f309918g;
            Bundle bundle = recordConfigProvider.M;
            int i19 = bundle != null ? bundle.getInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 0) : 0;
            p0 p0Var = new p0();
            p0Var.field_work_id = workTagId;
            p0Var.field_work_type = 4001;
            p0Var.field_work_code = -1;
            p0Var.field_source_video_path = recordConfigProvider.A;
            p0Var.field_output_video_path = recordConfigProvider.B;
            p0Var.field_output_thumb_path = recordConfigProvider.C;
            String str = this.f309921m;
            if (str == null) {
                str = "";
            }
            p0Var.field_music_path = str;
            fn0.b bVar = this.f309922n.f309950c;
            p0Var.field_is_capture_video = bVar != null ? bVar.f231925c : false;
            ei3.r rVar = this.f309923o;
            p0Var.field_is_change = rVar.f221673j;
            p0Var.field_is_save_source_media = recordConfigProvider.f146473y;
            p0Var.field_is_sava_to_sys_album_if_media_edited = recordConfigProvider.f146474z;
            p0Var.field_aba_target_bitrate = i18;
            p0Var.field_source_video_rotate = rVar.f221669f;
            p0Var.field_encode_target_height = rVar.f221665b;
            p0Var.field_encode_target_width = rVar.f221664a;
            p0Var.field_encode_video_bitrate = rVar.f221666c;
            p0Var.field_encode_frame_rate = rVar.f221668e;
            p0Var.field_encode_qp_switch = rVar.f221676m;
            VideoTransPara videoTransPara = recordConfigProvider.f146462n;
            p0Var.field_video_param_preset_index = videoTransPara.f66764r;
            p0Var.field_video_param_profile_index = videoTransPara.f66763q;
            p0Var.field_composition_info = (byte[]) this.f309924p.f292782d;
            p0Var.field_video_param = (byte[]) this.f309925q.f292782d;
            p0Var.field_confirm_remux_time_stamp = jCurrentTimeMillis;
            p0Var.field_is_killed_process_restart = 2;
            p0Var.field_tec_enter_scene = i19;
            p0Var.field_export_video_duration_ms = (int) this.f309926r.f396128f;
            this.f309915d = i19;
            this.f309916e = 1;
            Object objG = kotlinx.coroutines.l.g(p1.f293216c, new rc4.d(p0Var, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
            i16 = i19;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f309915d;
            ResultKt.throwOnFailure(obj);
        }
        sc4.a aVar2 = sc4.a.f354773a;
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        m2.j("MicroMsg.RemuxBackgroundManager", "enqueueWork >> workTagId: ".concat(workTagId), null);
        c0 c0Var = new c0(RemuxBackgroundWork.class);
        HashMap map = new HashMap();
        map.put("KEY_EXPORT_TARGET_VIDEO_BITRATE", Integer.valueOf(i18));
        map.put("KEY_EXPORT_BACKGROUND_WORK_TAG_ID", workTagId);
        map.put("KEY_EXPORT_ABA_FLAG", Integer.valueOf(this.f309920i));
        map.put("KEY_EXPORT_TEC_SCENE", Integer.valueOf(i16));
        t5.m mVar = new t5.m(map);
        t5.m.d(mVar);
        c0Var.f361519b.f19746e = mVar;
        ((HashSet) c0Var.f361520c).add(workTagId);
        t0 t0VarA = c0Var.a();
        kotlin.jvm.internal.o.f(t0VarA, "build(...)");
        u5.w.c(a3.f181960a).a((d0) t0VarA);
        m2.j("MicroMsg.FakeVideoTecReporter", "reportWorkEnqueue >> workTagId: ".concat(workTagId), null);
        SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
        snsFakeVideoLogStruct.f57633d = 10;
        snsFakeVideoLogStruct.f57634e = snsFakeVideoLogStruct.b("WorkId", workTagId, true);
        snsFakeVideoLogStruct.k();
        return f0Var;
    }
}
