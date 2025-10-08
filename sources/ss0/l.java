package ss0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.maas.export.MJExportManager;
import com.tencent.maas.export.MJExportRequest;
import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import gl.ab;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import ls0.g5;
import oh5.f0;
import t5.c0;
import t5.d0;
import t5.t0;
import u5.w;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f358574d;

    /* renamed from: e, reason: collision with root package name */
    public int f358575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f358576f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f358577g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJExportSettings f358578h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f358579i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f358580m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f358581n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f358582o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f358583p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, String str, MJExportSettings mJExportSettings, MJTimeRange mJTimeRange, String str2, String str3, String str4, int i16, Continuation continuation) {
        super(2, continuation);
        this.f358576f = qVar;
        this.f358577g = str;
        this.f358578h = mJExportSettings;
        this.f358579i = mJTimeRange;
        this.f358580m = str2;
        this.f358581n = str3;
        this.f358582o = str4;
        this.f358583p = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f358576f, this.f358577g, this.f358578h, this.f358579i, this.f358580m, this.f358581n, this.f358582o, this.f358583p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objO;
        com.tencent.maas.export.c cVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f358575e;
        f0 f0Var = f0.f319900a;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g5 g5Var = g5.f299614a;
            this.f358575e = 1;
            objO = g5Var.o(this);
            if (objO == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (com.tencent.maas.export.c) this.f358574d;
                ResultKt.throwOnFailure(obj);
                m mVar = m.f358584a;
                String str = cVar.f29512a;
                o.f(str, "value(...)");
                m2.j("MicroMsg.TemplateBackgroundWorkManager", "enqueueWork >> workTagId: ".concat(str), null);
                c0 c0Var = new c0(TemplateBackgroundWork.class);
                HashMap map = new HashMap();
                map.put("KEY_EXPORT_BACKGROUND_WORK_TAG_ID", str);
                t5.m mVar2 = new t5.m(map);
                t5.m.d(mVar2);
                c0Var.f361519b.f19746e = mVar2;
                ((HashSet) c0Var.f361520c).add(str);
                t0 t0VarA = c0Var.a();
                o.f(t0VarA, "build(...)");
                w.c(a3.f181960a).a((d0) t0VarA);
                bv4.m mVarC = n0.c(gs4.a.class);
                o.f(mVarC, "getService(...)");
                String str2 = cVar.f29512a;
                o.f(str2, "value(...)");
                gs4.a.mh((gs4.a) mVarC, 34, 10, str2, 0, 0, 0, 0L, 0L, 0L, 0L, 0, null, null, null, null, 32760, null);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objO = obj;
        }
        MJExportManager mJExportManager = (MJExportManager) objO;
        q qVar = this.f358576f;
        if (mJExportManager != null) {
            m mVar3 = m.f358584a;
            try {
                w.c(a3.f181960a);
            } catch (IllegalStateException e16) {
                m2.e("MicroMsg.TemplateBackgroundWorkManager", "checkWorkManagerInit is error " + e16.getMessage(), null);
                z16 = false;
            }
            if (z16) {
                MJTimeRange mJTimeRange = MJTimeRange.ZeroTimeRange;
                String str3 = this.f358577g;
                if (TextUtils.isEmpty(str3)) {
                    throw new IllegalArgumentException("input clipbundle id should not be null");
                }
                MJExportSettings mJExportSettings = this.f358578h;
                if (mJExportSettings == null) {
                    throw new IllegalArgumentException("export settings should not be null");
                }
                com.tencent.maas.export.c cVarD = mJExportManager.d(new MJExportRequest(str3, this.f358579i, mJExportSettings));
                Result.Companion companion = Result.INSTANCE;
                String str4 = cVarD.f29512a;
                ((r) qVar).resumeWith(Result.m311constructorimpl(str4));
                ab abVar = new ab();
                abVar.field_work_id = str4;
                abVar.field_work_type = 4001;
                abVar.field_work_code = -1;
                abVar.field_output_video_path = this.f358580m;
                abVar.field_output_thumb_path = this.f358581n;
                abVar.field_clip_bundle_id = str3;
                abVar.field_clip_bundle_local_path = this.f358582o;
                abVar.field_confirm_remux_time_stamp = System.currentTimeMillis();
                abVar.field_is_killed_process_restart = 2;
                abVar.field_export_video_duration_ms = this.f358583p;
                this.f358574d = cVarD;
                this.f358575e = 2;
                Object objG = kotlinx.coroutines.l.g(p1.f293216c, new ts0.c(abVar, null), this);
                if (objG != uh5.a.f373049d) {
                    objG = f0Var;
                }
                if (objG == aVar) {
                    return aVar;
                }
                cVar = cVarD;
                m mVar4 = m.f358584a;
                String str5 = cVar.f29512a;
                o.f(str5, "value(...)");
                m2.j("MicroMsg.TemplateBackgroundWorkManager", "enqueueWork >> workTagId: ".concat(str5), null);
                c0 c0Var2 = new c0(TemplateBackgroundWork.class);
                HashMap map2 = new HashMap();
                map2.put("KEY_EXPORT_BACKGROUND_WORK_TAG_ID", str5);
                t5.m mVar22 = new t5.m(map2);
                t5.m.d(mVar22);
                c0Var2.f361519b.f19746e = mVar22;
                ((HashSet) c0Var2.f361520c).add(str5);
                t0 t0VarA2 = c0Var2.a();
                o.f(t0VarA2, "build(...)");
                w.c(a3.f181960a).a((d0) t0VarA2);
                bv4.m mVarC2 = n0.c(gs4.a.class);
                o.f(mVarC2, "getService(...)");
                String str22 = cVar.f29512a;
                o.f(str22, "value(...)");
                gs4.a.mh((gs4.a) mVarC2, 34, 10, str22, 0, 0, 0, 0L, 0L, 0L, 0L, 0, null, null, null, null, 32760, null);
                return f0Var;
            }
        }
        m mVar5 = m.f358584a;
        m2.j("MicroMsg.TemplateBackgroundWorkManager", "dealBackgroundWork: init failed", null);
        ((r) qVar).resumeWith(Result.m311constructorimpl(null));
        return f0Var;
    }
}
