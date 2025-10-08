package po0;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a */
    public final q f329146a;

    /* renamed from: b */
    public volatile c0 f329147b;

    /* renamed from: c */
    public volatile boolean f329148c;

    /* renamed from: d */
    public AudioCacheInfo f329149d;

    /* renamed from: e */
    public boolean f329150e;

    /* renamed from: f */
    public int f329151f;

    /* renamed from: g */
    public di5.q f329152g;

    /* renamed from: h */
    public di5.l f329153h;

    /* renamed from: i */
    public di5.l f329154i;

    /* renamed from: j */
    public di5.p f329155j;

    /* renamed from: k */
    public final oh5.g f329156k;

    public l(RecordConfigProvider recordConfigProvider, Context context, di5.l ignoreBackgroundTouchEvent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ignoreBackgroundTouchEvent, "ignoreBackgroundTouchEvent");
        q qVar = new q(context, ignoreBackgroundTouchEvent);
        this.f329146a = qVar;
        this.f329147b = new c0();
        this.f329156k = oh5.h.a(h.f329132d);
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
                m2.j("MicroMsg.MovieComposingMusicPicker", "initLogic: finderContextId=" + videoCaptureReportInfo.f146482m + ", finderTabContextId=" + videoCaptureReportInfo.f146483n + ", commentScene=" + videoCaptureReportInfo.f146479g + " feedId:" + videoCaptureReportInfo.f146480h + " enterScene:" + videoCaptureReportInfo.f146481i, null);
            }
        }
        qVar.f311875i = new d(this);
        qVar.setCallback(new f(this, a(), com.tencent.mm.plugin.vlog.model.i0.f165543f));
    }

    public final Bundle a() {
        return (Bundle) this.f329156k.getValue();
    }
}
