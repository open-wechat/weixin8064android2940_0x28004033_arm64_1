package com.tencent.mm.plugin.mmsight.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tavkit.component.TAVExporter;

/* loaded from: classes8.dex */
public class MMSightRecordViewTestUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public MMSightRecordView f140411e;

    /* renamed from: f, reason: collision with root package name */
    public final int f140412f = TAVExporter.VIDEO_EXPORT_WIDTH;

    /* renamed from: g, reason: collision with root package name */
    public final float f140413g = 0.67f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1v;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new k0(this));
        MMSightRecordView mMSightRecordView = (MMSightRecordView) findViewById(R.id.lpz);
        this.f140411e = mMSightRecordView;
        mMSightRecordView.setDisplayRatio(this.f140413g);
        this.f140411e.setPreviewSizeLimit(this.f140412f);
        this.f140411e.d(100000, 4800000, 30, 64000, 44100);
        this.f140411e.setVideoFilePath(vj0.b.D() + "mmsighttest.mp4");
        this.f140411e.setClipPictureSize(true);
        this.f140411e.setClipVideoSize(true);
        ((wh3.n) this.f140411e.f140029d).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppRecordViewImpl", "setHalfPreviewVideoSize", null);
        this.f140411e.setFlashMode(3);
        this.f140411e.setFrameDataCallback(new l0(this));
        this.f140411e.f();
        this.f140411e.f140029d.getClass();
        findViewById(R.id.nxn).setOnClickListener(new n0(this));
        findViewById(R.id.ngv).setOnClickListener(new q0(this));
        x3.i(new r0(this, (TextView) findViewById(R.id.f40654cr4)), 1000L);
        findViewById(R.id.ntq).setOnClickListener(new s0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        wh3.n nVar = (wh3.n) this.f140411e.f140029d;
        wh3.l lVar = nVar.f392116d;
        if (lVar != null) {
            lVar.release();
        }
        nVar.f392125p = null;
    }
}
