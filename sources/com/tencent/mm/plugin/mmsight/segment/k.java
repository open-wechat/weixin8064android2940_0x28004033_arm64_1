package com.tencent.mm.plugin.mmsight.segment;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.mmsight.ui.VideoSeekBarEditorView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import vn.v1;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f140245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMSightEditUI f140246e;

    public k(MMSightEditUI mMSightEditUI, long j16) {
        this.f140246e = mMSightEditUI;
        this.f140245d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.MMSightEditUI", "connect cost %sms", Long.valueOf(SystemClock.elapsedRealtime() - this.f140245d));
        if (CaptureMMProxy.getInstance() != null) {
            v1.a(CaptureMMProxy.getInstance().getDeviceInfoConfig());
        }
        int i16 = MMSightEditUI.f140054u;
        MMSightEditUI mMSightEditUI = this.f140246e;
        mMSightEditUI.getClass();
        if (nk.f(mMSightEditUI)) {
            mMSightEditUI.setSelfNavigationBarColor(-637534208);
            mMSightEditUI.setSelfNavigationBarVisible(0);
        }
        mMSightEditUI.f140055e = (ViewGroup) mMSightEditUI.findViewById(R.id.m7g);
        mMSightEditUI.f140056f = (VideoPlayerTextureView) mMSightEditUI.findViewById(R.id.ozt);
        mMSightEditUI.f140057g = (VideoSeekBarEditorView) mMSightEditUI.findViewById(R.id.p09);
        mMSightEditUI.f140057g.setTextColor(mMSightEditUI.getIntent().getStringExtra("key_text_color"));
        mMSightEditUI.f140058h = mMSightEditUI.getIntent().getStringExtra("key_video_path");
        mMSightEditUI.f140060m = (VideoTransPara) mMSightEditUI.getIntent().getParcelableExtra("key_video_para");
        mMSightEditUI.f140064q = mMSightEditUI.getIntent().getBooleanExtra("key_need_clip_video_first", false);
        mMSightEditUI.f140065r = mMSightEditUI.getIntent().getBooleanExtra("key_need_remux_video", true);
        int intExtra = mMSightEditUI.getIntent().getIntExtra("key_max_duration_seconds", 0);
        m2.j("MicroMsg.MMSightEditUI", "maxDurationSeconds: %s", Integer.valueOf(intExtra));
        if (!mMSightEditUI.f140065r) {
            mMSightEditUI.f140064q = true;
        }
        if (x8.K0(mMSightEditUI.f140058h)) {
            m2.e("MicroMsg.MMSightEditUI", "error!, videoPath is null!!", null);
            return;
        }
        if (mMSightEditUI.f140060m == null) {
            m2.e("MicroMsg.MMSightEditUI", "videoTransPara is null!, use SnsAlbumVideoTransPara", null);
            mMSightEditUI.f140060m = CaptureMMProxy.getInstance().getSnsAlbumVideoTransPara();
        }
        if (mMSightEditUI.f140060m == null) {
            m2.e("MicroMsg.MMSightEditUI", "videoTransPara still null!!!", null);
            mMSightEditUI.f140060m = new VideoTransPara();
        }
        if (intExtra > 0) {
            mMSightEditUI.f140060m.f66757h = intExtra;
        }
        m2.j("MicroMsg.MMSightEditUI", "videoTransPara: %s", mMSightEditUI.f140060m);
        mMSightEditUI.f140056f.setAlpha(0.0f);
        mMSightEditUI.f140056f.setVideoPath(mMSightEditUI.f140058h);
        mMSightEditUI.f140056f.setLoop(true);
        mMSightEditUI.f140056f.setForceScaleFullScreen(true);
        mMSightEditUI.f140056f.setVideoCallback(mMSightEditUI.f140067t);
        mMSightEditUI.f140062o = CaptureMMProxy.getInstance().getAccVideoPath() + "vsg_output_" + System.currentTimeMillis() + ".mp4";
        mMSightEditUI.f140063p = CaptureMMProxy.getInstance().getAccVideoPath() + "vsg_thumb_" + System.currentTimeMillis() + ResourcesUtils.JPG;
        if (nk.f(mMSightEditUI)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mMSightEditUI.f140057g.getLayoutParams();
            marginLayoutParams.bottomMargin += nk.c(mMSightEditUI);
            mMSightEditUI.f140057g.setLayoutParams(marginLayoutParams);
        }
    }
}
