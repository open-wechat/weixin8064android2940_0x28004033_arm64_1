package oq3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.pluginsdk.ui.tools.VideoSurfaceView;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dl.jz;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class n extends h2 implements nt0.g {

    /* renamed from: d, reason: collision with root package name */
    public w3 f321431d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f321432e;

    /* renamed from: f, reason: collision with root package name */
    public String f321433f;

    /* renamed from: g, reason: collision with root package name */
    public String f321434g;

    /* renamed from: h, reason: collision with root package name */
    public int f321435h;

    /* renamed from: i, reason: collision with root package name */
    public int f321436i;

    /* renamed from: m, reason: collision with root package name */
    public int f321437m;

    /* renamed from: n, reason: collision with root package name */
    public final nt0.i f321438n;

    public n(Context context) {
        super(context, R.style.x_);
        this.f321431d = null;
        this.f321432e = null;
        this.f321435h = 0;
        this.f321436i = 0;
        this.f321437m = 0;
        this.f321438n = new nt0.i();
    }

    @Override // nt0.g
    public void M5() {
    }

    @Override // nt0.g
    public void P0() {
    }

    @Override // nt0.g
    public void W3() {
    }

    @Override // nt0.g
    public void c3() {
    }

    public final void d() {
        if (this.f321431d.isPlaying()) {
            this.f321431d.pause();
            this.f321438n.a();
        }
        new q3().post(new m(this));
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (com.tencent.mm.booter.b.d() != null) {
            com.tencent.mm.booter.b.d().b();
        }
        w3 w3Var = this.f321431d;
        if (w3Var != null) {
            w3Var.setVideoCallback(null);
            this.f321431d.stop();
            this.f321431d.onDetach();
            findViewById(R.id.oy7).setOnClickListener(null);
        }
        if (isShowing()) {
            UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
            jz jzVar = uIStatusChangedEvent.f52246g;
            jzVar.f213363a = 0;
            jzVar.f213364b = this.f321436i;
            jzVar.f213365c = this.f321437m;
            jzVar.f213366d = this.f321435h;
            uIStatusChangedEvent.e();
        }
        super.dismiss();
        this.f321438n.b(true);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        System.currentTimeMillis();
        super.onCreate(bundle);
        getWindow().setFlags(TPMediaCodecProfileLevel.HEVCMainTierLevel62, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        setContentView(R.layout.cn8);
        if (com.tencent.mm.booter.b.d() != null) {
            com.tencent.mm.booter.b.d().a();
        }
        eo.k.b();
        this.f321432e = (TextView) findViewById(R.id.f43513ob5);
        View viewFindViewById = findViewById(R.id.mva);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oy7);
        viewGroup.setBackgroundResource(R.color.f35550f3);
        m2.j("MicroMsg.VideoPopupHelper", "getVideoView, is normal video", null);
        if (eo.h.c(14)) {
            this.f321431d = new VideoTextureView(getContext(), null);
        } else {
            this.f321431d = new VideoSurfaceView(getContext(), null);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        viewGroup.addView((View) this.f321431d, layoutParams);
        this.f321431d.setVideoCallback(new j(this));
        findViewById(R.id.oy7).setOnClickListener(new k(this));
        ((View) this.f321431d).setOnClickListener(new l(this));
        if (this.f321433f != null) {
            this.f321431d.stop();
            this.f321431d.setVideoPath(this.f321433f);
        }
        System.currentTimeMillis();
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 1;
        uIStatusChangedEvent.e();
    }
}
