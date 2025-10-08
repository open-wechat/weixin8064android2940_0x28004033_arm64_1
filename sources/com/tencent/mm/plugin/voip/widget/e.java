package com.tencent.mm.plugin.voip.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.plugin.voip.ui.f1;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import rd5.t0;
import rt.z;

/* loaded from: classes13.dex */
public class e extends BaseSmallView {
    public Bitmap A;
    public Bitmap B;
    public Bitmap C;
    public Bitmap D;
    public final Runnable E;
    public final IListener F;
    public final k0 G;
    public final k0 H;
    public boolean I;

    /* renamed from: h, reason: collision with root package name */
    public final VoIPRenderTextureView f167094h;

    /* renamed from: i, reason: collision with root package name */
    public final VoIPRenderTextureView f167095i;

    /* renamed from: m, reason: collision with root package name */
    public final MMRoundCornerImageView f167096m;

    /* renamed from: n, reason: collision with root package name */
    public final MMRoundCornerImageView f167097n;

    /* renamed from: o, reason: collision with root package name */
    public final View f167098o;

    /* renamed from: p, reason: collision with root package name */
    public final MMRoundCornerImageView f167099p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f167100q;

    /* renamed from: r, reason: collision with root package name */
    public int f167101r;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f167102s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f167103t;

    /* renamed from: u, reason: collision with root package name */
    public final RelativeLayout f167104u;

    /* renamed from: v, reason: collision with root package name */
    public final ImageView f167105v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f167106w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f167107x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f167108y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f167109z;

    public e(Context context) {
        super(context, null);
        float fB = is4.a.b(a3.f181960a, 4);
        this.f167101r = -1;
        this.f167102s = new q3(Looper.getMainLooper());
        this.f167107x = false;
        this.f167108y = false;
        this.f167109z = false;
        this.E = new f(this);
        NewVideoTalkingSmallView$2 newVideoTalkingSmallView$2 = new NewVideoTalkingSmallView$2(this, b0.f50648d);
        this.F = newVideoTalkingSmallView$2;
        h hVar = new h(this);
        this.G = hVar;
        i iVar = new i(this);
        this.H = iVar;
        this.I = false;
        LayoutInflater.from(context).inflate(R.layout.d4v, this);
        this.f167103t = (TextView) findViewById(R.id.o_q);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.p7z);
        this.f167104u = relativeLayout;
        relativeLayout.setVisibility(4);
        this.f167105v = (ImageView) findViewById(R.id.p7x);
        this.f167106w = (TextView) findViewById(R.id.p7y);
        this.f167094h = (VoIPRenderTextureView) findViewById(R.id.khr);
        this.f167103t = (TextView) findViewById(R.id.o_q);
        VoIPRenderTextureView voIPRenderTextureView = (VoIPRenderTextureView) findViewById(R.id.khq);
        this.f167095i = voIPRenderTextureView;
        voIPRenderTextureView.setClipToOutline(true);
        voIPRenderTextureView.setOutlineProvider(new f1(fB));
        this.f167096m = (MMRoundCornerImageView) findViewById(R.id.imt);
        this.f167097n = (MMRoundCornerImageView) findViewById(R.id.lxd);
        this.f167098o = findViewById(R.id.lxc);
        this.f167099p = (MMRoundCornerImageView) findViewById(R.id.lxe);
        this.f167100q = false;
        newVideoTalkingSmallView$2.alive();
        if (yc4.v.fa() != null && yc4.v.fa().f166575b != null) {
            ((t0) t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.voip.widget.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    final e eVar = this.f167110d;
                    eVar.getClass();
                    yc4.a aVar = yc4.v.fa().f166575b;
                    String strS = w1.s();
                    ((w) ((z) n0.c(z.class))).getClass();
                    Bitmap bitmapLoadBitmap = com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(strS);
                    eVar.A = bitmapLoadBitmap;
                    if (bitmapLoadBitmap == null) {
                        ((w) ((z) n0.c(z.class))).getClass();
                        eVar.A = com.tencent.mm.pluginsdk.ui.u.c().A6();
                    }
                    if (aVar != null) {
                        String str = ((d0) aVar).f166331p;
                        ((w) ((z) n0.c(z.class))).getClass();
                        eVar.B = com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(str);
                    }
                    if (eVar.B == null) {
                        ((w) ((z) n0.c(z.class))).getClass();
                        eVar.B = com.tencent.mm.pluginsdk.ui.u.c().A6();
                    }
                    Bitmap bitmap = eVar.A;
                    if (bitmap != null) {
                        eVar.C = x.S(bitmap, 30);
                    }
                    Bitmap bitmap2 = eVar.B;
                    if (bitmap2 != null) {
                        eVar.D = x.S(bitmap2, 30);
                    }
                    ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.widget.e$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.m();
                        }
                    });
                }
            });
            boolean z16 = yc4.v.aa().f269430j;
            if (this.f167101r == -1 || z16 != this.f167108y) {
                this.f167108y = z16;
                m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "showLocalCaptureState: " + z16, null);
                n();
            }
            i(yc4.v.fa().w());
        }
        yc4.v.aa().f269422b.observeForever(hVar);
        yc4.v.aa().f269427g.observeForever(iVar);
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void c(boolean z16) {
        if (!z16) {
            super.c(false);
            return;
        }
        TextView textView = this.f167103t;
        textView.setVisibility(0);
        textView.setText(R.string.kcl);
        setContentDescription(getResources().getString(R.string.jps));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public boolean d() throws Resources.NotFoundException {
        super.d();
        this.f167103t.setVisibility(8);
        this.f167104u.setVisibility(0);
        this.f167105v.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_call_end, Color.parseColor("#FFFFFF")));
        TextView textView = this.f167106w;
        textView.setVisibility(0);
        textView.setText(R.string.kc_);
        textView.requestLayout();
        setContentDescription("");
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void e(int i16) {
        id4.b bVarAa = yc4.v.aa();
        if (i16 > 0) {
            bVarAa.f269428h = i16;
        } else {
            bVarAa.getClass();
        }
        o();
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void f() {
        this.f167103t.setVisibility(8);
        this.f167104u.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void g() throws Resources.NotFoundException {
        this.f167103t.setVisibility(8);
        this.f167104u.setVisibility(0);
        this.f167105v.setImageDrawable(gk.e(getContext(), R.raw.icon_filled_mike_off, Color.parseColor("#FFFFFF")));
        TextView textView = this.f167106w;
        textView.setText(R.string.kdc);
        textView.requestLayout();
        super.g();
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void h(int i16, int i17) {
        int i18 = this.f167101r;
        VoIPRenderTextureView voIPRenderTextureView = this.f167095i;
        if (i18 == 2 || i18 == 0 || i18 == 256 || this.f167107x) {
            voIPRenderTextureView.a(false);
        } else {
            this.f167100q = true;
            m();
            m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "onRemoteReady", null);
            n();
            o();
            voIPRenderTextureView.b();
            this.f167094h.a(false);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams.width = -1;
        layoutParams.height = -1;
        setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void i(boolean z16) {
        if (this.f167101r == -1 || z16 != this.f167109z) {
            this.f167109z = z16;
            m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "showRemoteCaptureState: " + z16, null);
            n();
        }
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void j() {
        ((com.tencent.mm.plugin.voip.ui.g) this.f167048f.get()).g(this.f167095i);
        ((com.tencent.mm.plugin.voip.ui.g) this.f167048f.get()).g(this.f167094h);
        this.f167046d = null;
        this.F.dead();
        setVisibility(4);
        yc4.v.aa().f269422b.removeObserver(this.G);
        yc4.v.aa().f269427g.removeObserver(this.H);
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void k(String str) {
        TextView textView = this.f167103t;
        textView.setTextSize(1, 12.0f);
        textView.setText(str);
        setContentDescription(getResources().getString(R.string.jpu));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void l(String str) {
        setContentDescription(getResources().getString(R.string.jpt));
    }

    public final void m() {
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "refreshAvatar: " + this.f167100q, null);
        this.f167096m.setImageBitmap(this.A);
        this.f167099p.setImageBitmap(this.f167100q ? this.B : this.A);
        this.f167097n.setImageBitmap(this.f167100q ? this.D : this.C);
    }

    public final void n() {
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "refreshCoverAndCaptureStatus, mIsRemoteReady:" + this.f167100q + ", isLocalPause:" + this.f167108y + ", isRemotePause::" + this.f167109z, null);
        boolean z16 = this.f167100q;
        MMRoundCornerImageView mMRoundCornerImageView = this.f167099p;
        VoIPRenderTextureView voIPRenderTextureView = this.f167095i;
        VoIPRenderTextureView voIPRenderTextureView2 = this.f167094h;
        MMRoundCornerImageView mMRoundCornerImageView2 = this.f167096m;
        if (z16) {
            mMRoundCornerImageView2.setVisibility(this.f167108y ? 0 : 8);
            voIPRenderTextureView.setVisibility(this.f167108y ? 8 : 0);
            mMRoundCornerImageView.setVisibility(this.f167109z ? 0 : 8);
            View view = this.f167098o;
            int i16 = this.f167109z ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/widget/NewVideoTalkingSmallView", "refreshCoverAndCaptureStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/voip/widget/NewVideoTalkingSmallView", "refreshCoverAndCaptureStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            voIPRenderTextureView2.setVisibility(this.f167109z ? 8 : 0);
            return;
        }
        mMRoundCornerImageView2.setVisibility(8);
        voIPRenderTextureView2.setVisibility(8);
        voIPRenderTextureView.setVisibility(this.f167108y ? 8 : 0);
        mMRoundCornerImageView.setVisibility(!this.f167108y ? 8 : 0);
        View view2 = this.f167098o;
        int i17 = this.f167108y ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voip/widget/NewVideoTalkingSmallView", "refreshCoverAndCaptureStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/voip/widget/NewVideoTalkingSmallView", "refreshCoverAndCaptureStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.widget.e.o():void");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.f167048f == null) {
            this.I = true;
            return;
        }
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "view added", null);
        com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
        VoIPRenderTextureView voIPRenderTextureView = this.f167095i;
        gVar.k(voIPRenderTextureView, 0);
        com.tencent.mm.plugin.voip.ui.g gVar2 = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
        int i16 = this.f167101r;
        gVar2.m(false, (260 == i16 || 6 == i16) ? false : true);
        com.tencent.mm.plugin.voip.ui.g gVar3 = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
        VoIPRenderTextureView voIPRenderTextureView2 = this.f167094h;
        gVar3.k(voIPRenderTextureView2, 1);
        voIPRenderTextureView2.getClass();
        voIPRenderTextureView.getClass();
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setConnectSec(long j16) {
        super.setConnectSec(j16);
        if (j16 != -1) {
            this.f167102s.post(this.E);
        }
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setStatus(int i16) {
        this.f167101r = i16;
        if (i16 == 2 || i16 == 256 || i16 == 0) {
            this.f167107x = true;
            this.f167094h.a(true);
            VoIPRenderTextureView voIPRenderTextureView = this.f167095i;
            voIPRenderTextureView.setVisibility(0);
            voIPRenderTextureView.a(false);
            this.f167103t.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        o();
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setVoicePlayDevice(int i16) {
        if (this.f167047e != i16) {
            TextView textView = this.f167103t;
            textView.setVisibility(8);
            this.f167047e = i16;
            this.f167104u.setVisibility(0);
            ImageView imageView = this.f167105v;
            TextView textView2 = this.f167106w;
            if (i16 == 1) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_volume_up, Color.parseColor("#FFFFFF")));
                textView2.setText(R.string.kc9);
            } else if (i16 == 2) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_ear, Color.parseColor("#FFFFFF")));
                textView2.setText(R.string.kc7);
            } else if (i16 == 3) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_headset, Color.parseColor("#FFFFFF")));
                textView2.setText(R.string.kc8);
            } else if (i16 == 4) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_bluetooth, Color.parseColor("#FFFFFF")));
                textView2.setText(R.string.kc6);
            }
            textView.setVisibility(8);
            textView2.requestLayout();
            super.setVoicePlayDevice(i16);
        }
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setVoipUIListener(com.tencent.mm.plugin.voip.ui.g gVar) {
        super.setVoipUIListener(gVar);
        if (this.I) {
            com.tencent.mm.plugin.voip.ui.g gVar2 = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
            VoIPRenderTextureView voIPRenderTextureView = this.f167095i;
            gVar2.k(voIPRenderTextureView, 0);
            com.tencent.mm.plugin.voip.ui.g gVar3 = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
            int i16 = this.f167101r;
            gVar3.m(false, (260 == i16 || 6 == i16) ? false : true);
            com.tencent.mm.plugin.voip.ui.g gVar4 = (com.tencent.mm.plugin.voip.ui.g) this.f167048f.get();
            VoIPRenderTextureView voIPRenderTextureView2 = this.f167094h;
            gVar4.k(voIPRenderTextureView2, 1);
            this.I = false;
            voIPRenderTextureView2.getClass();
            voIPRenderTextureView.getClass();
        }
    }
}
