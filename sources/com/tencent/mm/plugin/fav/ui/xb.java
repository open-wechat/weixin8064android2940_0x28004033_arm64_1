package com.tencent.mm.plugin.fav.ui;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import dl.bt;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class xb {

    /* renamed from: a */
    public io3.g f95918a;

    /* renamed from: b */
    public io3.h f95919b;

    /* renamed from: c */
    public volatile int f95920c;

    /* renamed from: d */
    public int f95921d = 0;

    /* renamed from: e */
    public vz1.f4 f95922e;

    /* renamed from: f */
    public MMActivity f95923f;

    /* renamed from: g */
    public ImageView f95924g;

    /* renamed from: h */
    public ImageView f95925h;

    /* renamed from: i */
    public ImageView f95926i;

    /* renamed from: j */
    public ValueAnimator f95927j;

    /* renamed from: k */
    public final IListener f95928k;

    /* renamed from: l */
    public final com.tencent.mm.network.s0 f95929l;

    public xb(MMActivity mMActivity, vz1.f4 f4Var, io3.g gVar) {
        PhotoTransControl$1 photoTransControl$1 = new PhotoTransControl$1(this, com.tencent.mm.app.b0.f50648d);
        this.f95928k = photoTransControl$1;
        this.f95929l = new tb(this);
        this.f95918a = gVar;
        this.f95923f = mMActivity;
        this.f95922e = f4Var;
        this.f95925h = (ImageView) mMActivity.findViewById(R.id.ma9);
        this.f95926i = (ImageView) this.f95923f.findViewById(R.id.ma7);
        this.f95924g = (ImageView) this.f95923f.findViewById(R.id.ma_);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f95926i.getLayoutParams();
        layoutParams.bottomMargin += oj.j(this.f95923f);
        this.f95926i.setLayoutParams(layoutParams);
        this.f95926i.setOnClickListener(new ub(this));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f95927j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(5000L);
        this.f95927j.addListener(new vb(this));
        this.f95927j.addUpdateListener(new wb(this, this.f95923f.getWindowManager().getDefaultDisplay().getHeight()));
        photoTransControl$1.alive();
    }

    public void a() {
        String strO2 = this.f95922e.o2();
        int i16 = this.f95921d;
        if ((i16 == 0 || i16 == 2) && !com.tencent.mm.sdk.platformtools.x8.K0(strO2)) {
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55482f = 5L;
            galleryTranslateReportStruct.f55480d = this.f95921d == 2 ? 1L : 0L;
            galleryTranslateReportStruct.f55481e = 3L;
            galleryTranslateReportStruct.q(this.f95922e.u3());
            galleryTranslateReportStruct.p(this.f95922e.getAesKey());
            galleryTranslateReportStruct.k();
            this.f95920c = (int) (nt0.w1.s().hashCode() + System.currentTimeMillis());
            gl.s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(strO2);
            if (s9VarIa != null && com.tencent.mm.vfs.w6.k(s9VarIa.field_resultFile)) {
                Intent intent = new Intent();
                intent.putExtra("original_file_path", strO2);
                intent.putExtra("translate_source", 5);
                intent.setClassName(this.f95923f, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                intent.putExtra("fileid", this.f95922e.u3());
                intent.putExtra("aeskey", this.f95922e.getAesKey());
                MMActivity mMActivity = this.f95923f;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/PhotoTransControl", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMActivity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(mMActivity, "com/tencent/mm/plugin/fav/ui/PhotoTransControl", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                this.f95923f.finish();
                this.f95923f.overridePendingTransition(R.anim.p, R.anim.p);
                return;
            }
            if (rg0.j1.d().o() == 6 || rg0.j1.d().o() == 4) {
                this.f95921d = 1;
                this.f95924g.setVisibility(0);
                this.f95925h.setVisibility(0);
                this.f95926i.setVisibility(0);
                this.f95922e.L0();
                this.f95927j.setRepeatMode(1);
                this.f95927j.setRepeatCount(-1);
                this.f95927j.start();
            } else {
                MMActivity mMActivity2 = this.f95923f;
                tw4.e1.r(mMActivity2, mMActivity2.getString(R.string.wu), "");
                b();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhotoTransControl", "try to translate img %s, sessionId %d", strO2, Integer.valueOf(this.f95920c));
            ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
            bt btVar = scanTranslationEvent.f52084g;
            btVar.f212438a = 2;
            btVar.f212440c = strO2;
            btVar.f212439b = this.f95920c;
            scanTranslationEvent.e();
        }
    }

    public void b() {
        this.f95921d = 0;
        this.f95924g.setVisibility(8);
        this.f95925h.setVisibility(8);
        this.f95926i.setVisibility(8);
        this.f95922e.e5();
        this.f95927j.setRepeatMode(1);
        this.f95927j.setRepeatCount(0);
        this.f95927j.end();
    }

    public void c() {
        this.f95927j.setRepeatMode(1);
        this.f95927j.setRepeatCount(0);
        this.f95927j.end();
        this.f95927j.removeAllUpdateListeners();
        this.f95928k.dead();
        rg0.j1.n().d(this.f95929l);
        this.f95918a = null;
        this.f95923f = null;
        this.f95922e = null;
    }

    public void d(String str) {
        MMActivity mMActivity = this.f95923f;
        if (mMActivity == null || mMActivity.isFinishing()) {
            return;
        }
        if (this.f95919b == null) {
            w80.z1 z1Var = (w80.z1) bv4.n0.c(w80.z1.class);
            MMActivity mMActivity2 = this.f95923f;
            ((v80.u1) z1Var).getClass();
            this.f95919b = new ImageWordScanDetailEngine(mMActivity2);
        }
        ((ImageWordScanDetailEngine) this.f95919b).b(str, this.f95918a);
    }
}
