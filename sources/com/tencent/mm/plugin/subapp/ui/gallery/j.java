package com.tencent.mm.plugin.subapp.ui.gallery;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bo3.p;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.network.s0;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.plugin.scanner.y;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import dl.bt;
import gl.s9;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import qn3.l;
import rg0.j1;
import tw4.e1;
import v80.u1;
import w80.z1;
import xm3.o;

/* loaded from: classes3.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public io3.g f162482a;

    /* renamed from: b, reason: collision with root package name */
    public io3.h f162483b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f162484c;

    /* renamed from: d, reason: collision with root package name */
    public int f162485d = 0;

    /* renamed from: e, reason: collision with root package name */
    public i f162486e;

    /* renamed from: f, reason: collision with root package name */
    public MMActivity f162487f;

    /* renamed from: g, reason: collision with root package name */
    public h f162488g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f162489h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f162490i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f162491j;

    /* renamed from: k, reason: collision with root package name */
    public ValueAnimator f162492k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f162493l;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f162494m;

    /* renamed from: n, reason: collision with root package name */
    public final s0 f162495n;

    /* renamed from: o, reason: collision with root package name */
    public ym3.c f162496o;

    /* renamed from: p, reason: collision with root package name */
    public long f162497p;

    /* renamed from: q, reason: collision with root package name */
    public final ym3.e f162498q;

    public j(GestureGalleryUI gestureGalleryUI, i iVar, io3.g gVar, h hVar, boolean z16) {
        GestureGalleryTransAndOcrLogic$1 gestureGalleryTransAndOcrLogic$1 = new GestureGalleryTransAndOcrLogic$1(this, b0.f50648d);
        this.f162494m = gestureGalleryTransAndOcrLogic$1;
        this.f162495n = new c(this);
        this.f162496o = null;
        this.f162497p = 0L;
        this.f162498q = new g(this);
        this.f162482a = gVar;
        this.f162487f = gestureGalleryUI;
        this.f162486e = iVar;
        this.f162493l = z16;
        this.f162488g = hVar;
        this.f162490i = (ImageView) gestureGalleryUI.findViewById(R.id.ma9);
        this.f162491j = (ImageView) this.f162487f.findViewById(R.id.ma7);
        this.f162489h = (ImageView) this.f162487f.findViewById(R.id.ma_);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f162491j.getLayoutParams();
        layoutParams.bottomMargin += oj.j(this.f162487f);
        this.f162491j.setLayoutParams(layoutParams);
        this.f162491j.setOnClickListener(new d(this));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f162492k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(5000L);
        this.f162492k.addListener(new e(this));
        this.f162492k.addUpdateListener(new f(this, this.f162487f.getWindowManager().getDefaultDisplay().getHeight()));
        gestureGalleryTransAndOcrLogic$1.alive();
    }

    public boolean a() {
        ym3.c cVar = this.f162496o;
        if (cVar == null || ((l) cVar).c()) {
            return false;
        }
        h hVar = this.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).n7();
        }
        ym3.c cVar2 = this.f162496o;
        if (cVar2 == null) {
            return false;
        }
        if (!((l) cVar2).b(this.f162497p)) {
            return false;
        }
        this.f162497p = 0L;
        return true;
    }

    public void b(View view, View view2, String str) {
        if (this.f162496o == null) {
            ym3.c cVarAa = ((p) ((xm3.j) n0.c(xm3.j.class))).aa(this.f162487f, 1);
            this.f162496o = cVarAa;
            ((l) cVarAa).f338239e = view;
        }
        o oVar = new o();
        oVar.f425346g = 12;
        oVar.f425340a = System.currentTimeMillis();
        oVar.f425341b = 3;
        oVar.f425351l = false;
        oVar.f425352m = true;
        oVar.f425353n = 204;
        oVar.f425344e = str;
        this.f162489h.setVisibility(0);
        this.f162490i.setVisibility(0);
        this.f162491j.setVisibility(0);
        this.f162492k.setRepeatMode(1);
        this.f162492k.setRepeatCount(-1);
        this.f162492k.start();
        ((l) this.f162496o).a(view2);
        xm3.l lVar = new xm3.l();
        lVar.f425338b = true;
        this.f162497p = ((l) this.f162496o).i(oVar, lVar, this.f162498q);
    }

    public void c() {
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55480d = this.f162485d == 2 ? 1L : 0L;
        galleryTranslateReportStruct.f55481e = 2L;
        galleryTranslateReportStruct.f55482f = this.f162493l ? 6L : 5L;
        galleryTranslateReportStruct.k();
    }

    public void d() {
        String str = ((GestureGalleryUI) this.f162486e).f162291h;
        int i16 = this.f162485d;
        if ((i16 == 0 || i16 == 2) && !x8.K0(str)) {
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55480d = this.f162485d == 2 ? 1L : 0L;
            galleryTranslateReportStruct.f55481e = 3L;
            galleryTranslateReportStruct.f55482f = this.f162493l ? 6L : 5L;
            galleryTranslateReportStruct.k();
            this.f162484c = (int) (w1.s().hashCode() + System.currentTimeMillis());
            s9 s9VarIa = ((p0) ((y) n0.c(y.class))).Ia(str);
            if (s9VarIa != null && w6.k(s9VarIa.field_resultFile)) {
                Intent intent = new Intent();
                intent.putExtra("original_file_path", str);
                intent.putExtra("translate_source", this.f162493l ? 6 : 5);
                intent.setClassName(this.f162487f, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                MMActivity mMActivity = this.f162487f;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMActivity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(mMActivity, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic", "doTransPhoto", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                this.f162487f.finish();
                this.f162487f.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
                return;
            }
            if (j1.d().o() == 6 || j1.d().o() == 4) {
                this.f162485d = 1;
                this.f162489h.setVisibility(0);
                this.f162490i.setVisibility(0);
                this.f162491j.setVisibility(0);
                this.f162492k.setRepeatMode(1);
                this.f162492k.setRepeatCount(-1);
                this.f162492k.start();
            } else {
                MMActivity mMActivity2 = this.f162487f;
                e1.r(mMActivity2, mMActivity2.getString(R.string.f46471wu), "");
                e();
            }
            m2.j("MicroMsg.GestureGalleryTransLogic", "try to translate img %s, sessionId %d", str, Integer.valueOf(this.f162484c));
            ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
            bt btVar = scanTranslationEvent.f52084g;
            btVar.f212438a = this.f162493l ? 6 : 5;
            btVar.f212440c = str;
            btVar.f212439b = this.f162484c;
            scanTranslationEvent.e();
        }
    }

    public void e() {
        this.f162485d = 0;
        this.f162489h.setVisibility(8);
        this.f162490i.setVisibility(8);
        this.f162491j.setVisibility(8);
        g();
    }

    public void f(String str) {
        MMActivity mMActivity = this.f162487f;
        if (mMActivity == null || mMActivity.isFinishing()) {
            return;
        }
        if (this.f162483b == null) {
            z1 z1Var = (z1) n0.c(z1.class);
            MMActivity mMActivity2 = this.f162487f;
            ((u1) z1Var).getClass();
            this.f162483b = new ImageWordScanDetailEngine(mMActivity2);
        }
        ((ImageWordScanDetailEngine) this.f162483b).b(str, this.f162482a);
    }

    public void g() {
        this.f162492k.setRepeatMode(1);
        this.f162492k.setRepeatCount(0);
        this.f162492k.end();
    }
}
