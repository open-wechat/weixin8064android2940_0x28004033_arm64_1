package com.tencent.mm.plugin.mmsight.segment;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.mmsight.ui.VideoSeekBarEditorView;
import com.tencent.mm.plugin.mmsight.ui.a2;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import vj.q9;

@tw4.a(3)
/* loaded from: classes13.dex */
public class MMSightEditUI extends MMActivity {

    /* renamed from: u */
    public static final /* synthetic */ int f140054u = 0;

    /* renamed from: e */
    public ViewGroup f140055e;

    /* renamed from: f */
    public VideoPlayerTextureView f140056f;

    /* renamed from: g */
    public VideoSeekBarEditorView f140057g;

    /* renamed from: h */
    public String f140058h;

    /* renamed from: i */
    public a2 f140059i;

    /* renamed from: m */
    public VideoTransPara f140060m;

    /* renamed from: o */
    public String f140062o;

    /* renamed from: p */
    public String f140063p;

    /* renamed from: n */
    public final or4.k f140061n = new or4.k(a3.f181960a);

    /* renamed from: q */
    public boolean f140064q = false;

    /* renamed from: r */
    public boolean f140065r = true;

    /* renamed from: s */
    public boolean f140066s = false;

    /* renamed from: t */
    public final r3 f140067t = new o(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1x;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        a2 a2Var = this.f140059i;
        if (a2Var != null) {
            boolean zE = false;
            if (a2Var.C) {
                if (a2Var.f140489v) {
                    a2Var.c();
                    zE = true;
                } else {
                    q9 q9Var = a2Var.f140478k;
                    if (q9Var != null) {
                        zE = q9Var.e();
                    }
                }
            }
            if (zE) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().addFlags(2097280);
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
            s63.d.f352260a = true;
        } else {
            getWindow().setFlags(1024, 1024);
            s63.d.f352260a = false;
        }
        or4.k kVar = this.f140061n;
        CaptureMMProxy.createProxy(new CaptureMMProxy(kVar));
        kVar.a(new k(this, SystemClock.elapsedRealtime()));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        VideoPlayerTextureView videoPlayerTextureView = this.f140056f;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.stop();
        }
        a2 a2Var = this.f140059i;
        if (a2Var != null) {
            if (this.f140066s) {
                y63.c.a(new y63.a(a2Var.f140492y));
            }
            this.f140059i.e();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        VideoPlayerTextureView videoPlayerTextureView = this.f140056f;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.pause();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        VideoPlayerTextureView videoPlayerTextureView = this.f140056f;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.start();
        }
    }
}
