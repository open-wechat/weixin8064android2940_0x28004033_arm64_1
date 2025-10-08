package com.tencent.mm.plugin.music.ui;

import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da3.h1;
import da3.j2;
import da3.o2;

/* loaded from: classes9.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public ia3.a f141973a;

    /* renamed from: b, reason: collision with root package name */
    public MusicItemLayout f141974b;

    /* renamed from: c, reason: collision with root package name */
    public View f141975c;

    /* renamed from: d, reason: collision with root package name */
    public View f141976d;

    /* renamed from: e, reason: collision with root package name */
    public View f141977e;

    /* renamed from: f, reason: collision with root package name */
    public CdnImageView f141978f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f141979g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f141980h;

    /* renamed from: i, reason: collision with root package name */
    public LyricView f141981i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f141983k;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w f141985m;

    /* renamed from: j, reason: collision with root package name */
    public int f141982j = 1;

    /* renamed from: l, reason: collision with root package name */
    public final Animation.AnimationListener f141984l = new t(this);

    public v(w wVar) {
        this.f141985m = wVar;
    }

    public void a() {
        if (this.f141983k || this.f141982j == 2) {
            return;
        }
        w wVar = this.f141985m;
        ha3.c.b(2, wVar.f142037p);
        if (wVar.f142036o == 0) {
            wVar.f142036o = this.f141975c.getMeasuredHeight();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, wVar.f142036o);
            layoutParams.weight = 0.0f;
            this.f141975c.setLayoutParams(layoutParams);
        }
        ha3.c.f260256b = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(285L, 4L, 1L, false);
        this.f141982j = 2;
        this.f141983k = true;
        u uVar = new u(this, this.f141981i, wVar.f142032h);
        uVar.setDuration(500L);
        uVar.setAnimationListener(this.f141984l);
        this.f141981i.startAnimation(uVar);
    }

    public void b() {
        if (this.f141983k || this.f141982j == 1) {
            return;
        }
        w wVar = this.f141985m;
        ha3.c.b(3, wVar.f142037p);
        if (wVar.f142036o == 0) {
            wVar.f142036o = this.f141975c.getMeasuredHeight();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, wVar.f142036o);
            layoutParams.weight = 0.0f;
            this.f141975c.setLayoutParams(layoutParams);
        }
        ha3.c.f260256b = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(285L, 4L, 1L, false);
        this.f141982j = 1;
        this.f141983k = true;
        u uVar = new u(this, this.f141981i, wVar.f142031g);
        uVar.setDuration(500L);
        uVar.setAnimationListener(this.f141984l);
        this.f141981i.startAnimation(uVar);
    }

    public void c(ia3.a aVar, boolean z16) {
        if (aVar != null) {
            m2.j("MicroMsg.Music.MusicMainAdapter", "updateView %s", aVar.field_songName);
            this.f141973a = aVar;
            boolean zK0 = x8.K0(aVar.field_songHAlbumUrl);
            w wVar = this.f141985m;
            if (zK0) {
                ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).E(aVar, wVar.f142038q, true);
            }
            this.f141974b.setTag(this);
            if ((!j2.h(aVar) || wVar.f142037p == 3) && !x8.K0(aVar.field_songSinger)) {
                this.f141980h.setText(aVar.field_songSinger);
                this.f141980h.setVisibility(0);
            } else {
                this.f141980h.setVisibility(8);
            }
            this.f141979g.setText(aVar.field_songName);
            this.f141979g.setTag(aVar.field_songName);
            LyricView lyricView = this.f141981i;
            ia3.b bVarDa = o2.da();
            boolean z17 = wVar.f142038q;
            on0.f fVar = (on0.f) bVarDa.f268929f;
            lyricView.setLyricObj(fVar.get(aVar.field_musicId) != null ? (h1) fVar.get(aVar.field_musicId) : bVarDa.G0(aVar, z17, true));
            if (!j2.h(aVar) || wVar.f142038q) {
                this.f141981i.setCurrentTime(1L);
            }
            b();
            wVar.f142035n.a(aVar, this.f141978f, wVar.f367644d, z16, wVar.f142038q);
        }
    }
}
