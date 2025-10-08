package xq0;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class s3 {

    /* renamed from: a */
    public final x3 f426697a;

    /* renamed from: b */
    public volatile po0.c0 f426698b;

    /* renamed from: c */
    public volatile boolean f426699c;

    /* renamed from: d */
    public AudioCacheInfo f426700d;

    /* renamed from: e */
    public int f426701e;

    /* renamed from: f */
    public di5.l f426702f;

    /* renamed from: g */
    public di5.l f426703g;

    /* renamed from: h */
    public di5.l f426704h;

    /* renamed from: i */
    public di5.p f426705i;

    /* renamed from: j */
    public final oh5.g f426706j;

    public s3(RecordConfigProvider recordConfigProvider, Context context, di5.l ignoreBackgroundTouchEvent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ignoreBackgroundTouchEvent, "ignoreBackgroundTouchEvent");
        x3 x3Var = new x3(context, ignoreBackgroundTouchEvent);
        this.f426697a = x3Var;
        this.f426698b = new po0.c0();
        this.f426706j = oh5.h.a(o3.f426602d);
        if (recordConfigProvider != null) {
            a().putString("KEY_EDIT_ID", recordConfigProvider.M.getString("KEY_EDIT_ID"));
            VideoCaptureReportInfo videoCaptureReportInfo = recordConfigProvider.I;
            if (videoCaptureReportInfo != null) {
                a().putString("FINDER_CONTEXT_ID", videoCaptureReportInfo.f146482m);
                a().putString("key_click_tab_context_id", videoCaptureReportInfo.f146483n);
                a().putInt("key_from_comment_scene", videoCaptureReportInfo.f146479g);
                a().putLong("key_ref_feed_id", videoCaptureReportInfo.f146480h);
                a().putInt("key_ref_comment_scene", videoCaptureReportInfo.f146485p);
                a().putInt("key_ref_enter_scene", videoCaptureReportInfo.f146481i);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingMusicPicker", "initLogic: finderContextId=" + videoCaptureReportInfo.f146482m + ", finderTabContextId=" + videoCaptureReportInfo.f146483n + ", commentScene=" + videoCaptureReportInfo.f146479g + " feedId:" + videoCaptureReportInfo.f146480h + " enterScene:" + videoCaptureReportInfo.f146481i, null);
            }
        }
        x3Var.f311875i = new l3(this);
        x3Var.setCallback(new n3(this, a(), com.tencent.mm.plugin.vlog.model.i0.f165542e));
    }

    public final Bundle a() {
        return (Bundle) this.f426706j.getValue();
    }
}
