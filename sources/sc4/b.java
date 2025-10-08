package sc4;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.p0;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nc4.r;
import oh5.l;
import t5.v;
import v55.c1;
import v55.y;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemuxBackgroundWork f354775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f354777f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f354778g;

    public b(RemuxBackgroundWork remuxBackgroundWork, String str, Continuation continuation, int i16) {
        this.f354775d = remuxBackgroundWork;
        this.f354776e = str;
        this.f354777f = continuation;
        this.f354778g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        RemuxBackgroundWork remuxBackgroundWork = this.f354775d;
        String str = remuxBackgroundWork.f166050o;
        StringBuilder sb6 = new StringBuilder("deal result in async thread >> ");
        String str2 = this.f354776e;
        sb6.append(str2);
        sb6.append(", ");
        sb6.append(Thread.currentThread().getName());
        m2.j(str, sb6.toString(), null);
        l lVarI = RemuxBackgroundWork.i(remuxBackgroundWork, str2);
        boolean zBooleanValue = ((Boolean) lVarI.f319907d).booleanValue();
        p0 p0Var = (p0) lVarI.f319908e;
        Continuation continuation = this.f354777f;
        if (!zBooleanValue) {
            m2.e(remuxBackgroundWork.f166050o, "work result is lose", null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new v()));
            a.f354773a.a(str2);
            return;
        }
        o.d(p0Var);
        remuxBackgroundWork.getClass();
        int i17 = p0Var.field_work_type;
        if (i17 == 4002 || i17 == 4004) {
            String str3 = p0Var.field_output_video_path;
            String str4 = p0Var.field_output_thumb_path;
            m2.j(remuxBackgroundWork.f166050o, "dealFileByLastWorkType >> " + i17 + "videoPath:  " + str3 + " thumbPath: " + str4 + " realVideoPath: " + w6.i(str3, false) + "realThumbPath: " + w6.i(str4, false), null);
            w6.h(str3);
            w6.h(str4);
        }
        a aVar = a.f354773a;
        boolean z16 = c1.f378898a.i(y.RepairerConfig_Media_SnsBackgroundRemuxError_Int, 0) == 1;
        m2.j("MicroMsg.RemuxBackgroundManager", "getSnsBackgroundRemuxError >> " + z16, null);
        if (z16) {
            m2.j(remuxBackgroundWork.f166050o, "hardcode error", null);
            i16 = 1013;
        } else {
            i16 = this.f354778g;
        }
        if (i16 != 0 || z16) {
            m2.e(remuxBackgroundWork.f166050o, "remux error " + i16 + ", " + z16, null);
            o.d(str2);
            RemuxBackgroundWork.j(remuxBackgroundWork, WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED, i16, str2, p0Var);
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new v()));
            return;
        }
        byte[] field_video_param = p0Var.field_video_param;
        o.f(field_video_param, "field_video_param");
        VideoTransPara videoTransParaK = RemuxBackgroundWork.k(remuxBackgroundWork, field_video_param);
        r rVar = r.f309981a;
        boolean z17 = p0Var.field_is_save_source_media;
        boolean z18 = p0Var.field_is_sava_to_sys_album_if_media_edited;
        String str5 = p0Var.field_output_video_path;
        String str6 = p0Var.field_source_video_path;
        boolean z19 = p0Var.field_is_change;
        String str7 = p0Var.field_output_thumb_path;
        int i18 = videoTransParaK.f66766t;
        boolean z26 = p0Var.field_is_capture_video;
        o.d(str7);
        o.d(str6);
        o.d(str5);
        r.b(rVar, z17, str7, i18, str6, str5, z18, z26, z19, null, true, 256, null);
        o.d(str2);
        RemuxBackgroundWork.j(remuxBackgroundWork, WearableStatusCodes.UNKNOWN_CAPABILITY, i16, str2, p0Var);
        Result.Companion companion3 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(t5.y.a()));
    }
}
