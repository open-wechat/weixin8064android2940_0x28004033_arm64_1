package com.tencent.mm.ui.chatting.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import com.tencent.mm.ui.chatting.gallery.o3;
import dl.d4;
import dl.ie;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.km0;

/* loaded from: classes7.dex */
public class u1 implements ox4.c, o3, d30.a0, hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public ox4.d f190015d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f190016e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f190017f;

    /* renamed from: g, reason: collision with root package name */
    public String f190018g;

    /* renamed from: h, reason: collision with root package name */
    public long f190019h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.chatting.adapter.a0 f190020i;

    /* renamed from: m, reason: collision with root package name */
    public GridLayoutManager f190021m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f190022n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f190023o;

    /* renamed from: p, reason: collision with root package name */
    public int f190024p;

    /* renamed from: q, reason: collision with root package name */
    public final q3 f190025q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f190026r;

    /* renamed from: s, reason: collision with root package name */
    public int f190027s;

    /* renamed from: t, reason: collision with root package name */
    public int f190028t;

    public u1(Context context) {
        this.f190016e = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f190022n = new IListener<GalleryPhotoInfoEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.presenter.MediaHistoryGalleryPresenter$3
            {
                this.__eventId = 1036677180;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
                long j16 = galleryPhotoInfoEvent.f51700g.f213028c;
                u1 u1Var = this.f189852d;
                Iterator it = u1Var.f190020i.f186742f.iterator();
                int i16 = -1;
                int i17 = -1;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    i17++;
                    i8 i8Var = ((com.tencent.mm.ui.chatting.adapter.w) it.next()).f186811b;
                    if (i8Var != null && i8Var.getMsgId() == j16) {
                        i16 = i17;
                        break;
                    }
                }
                GridLayoutManager gridLayoutManager = (GridLayoutManager) u1Var.d(u1Var.f190017f);
                int iW = gridLayoutManager.w();
                int iY = gridLayoutManager.y();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[getPhotoInfo] msgId:%s pos:%s [%s:%s]", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(iW), Integer.valueOf(iY));
                if (i16 >= iW && i16 <= iY) {
                    View childAt = ((MediaHistoryGalleryUI) u1Var.f190015d).f188760g.getChildAt(i16 - iW);
                    if (childAt != null) {
                        int[] iArr = new int[2];
                        childAt.getLocationInWindow(iArr);
                        int i18 = iArr[0];
                        ie ieVar = galleryPhotoInfoEvent.f51701h;
                        ieVar.f213147a = i18;
                        ieVar.f213148b = iArr[1];
                        ieVar.f213149c = childAt.getWidth();
                        ieVar.f213150d = childAt.getHeight();
                    }
                }
                return false;
            }
        };
        this.f190023o = false;
        this.f190024p = 0;
        this.f190025q = new q3(Looper.getMainLooper());
        this.f190026r = false;
        this.f190027s = 0;
        this.f190028t = 0;
        this.f190017f = context;
        this.f190016e = new ArrayList();
    }

    public final void c(DoFavoriteEvent doFavoriteEvent) {
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212569m = 45;
        d4Var.f212565i = (Activity) this.f190017f;
        doFavoriteEvent.e();
        int i16 = doFavoriteEvent.f51438h.f212683a;
        if (i16 == -2 || i16 > 0 || i16 > 0) {
            return;
        }
        d4 d4Var2 = doFavoriteEvent.f51437g;
        if (14 != d4Var2.f212559c) {
            return;
        }
        km0 km0Var = d4Var2.f212558b;
        if (km0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaHistoryGalleryPresenter", "want to report record fav, but type count is null", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11142, Integer.valueOf(km0Var.f403240d), Integer.valueOf(d4Var2.f212558b.f403241e), Integer.valueOf(d4Var2.f212558b.f403242f), Integer.valueOf(d4Var2.f212558b.f403243g), Integer.valueOf(d4Var2.f212558b.f403244h), Integer.valueOf(d4Var2.f212558b.f403245i), Integer.valueOf(d4Var2.f212558b.f403246m), Integer.valueOf(d4Var2.f212558b.f403247n), Integer.valueOf(d4Var2.f212558b.f403248o), Integer.valueOf(d4Var2.f212558b.f403249p), Integer.valueOf(d4Var2.f212558b.f403250q), Integer.valueOf(d4Var2.f212558b.f403251r), Integer.valueOf(d4Var2.f212558b.f403252s), Integer.valueOf(d4Var2.f212558b.f403253t), Integer.valueOf(d4Var2.f212558b.f403254u));
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.o3
    public void clear() {
    }

    public RecyclerView.LayoutManager d(Context context) {
        if (this.f190021m == null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
            this.f190021m = gridLayoutManager;
            gridLayoutManager.B = new l1(this);
        }
        return this.f190021m;
    }

    public final boolean e() {
        return this.f190024p == 0;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[onImgTaskEnd] mNeedDownloadCount:%s imgLocalId:%s msgLocalId:%s err[%s:%s:%s]", Integer.valueOf(this.f190024p), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i18), Integer.valueOf(i19), str2);
        if (((MediaHistoryGalleryUI) this.f190015d).f188768r) {
            this.f190024p--;
            if (!com.tencent.mm.ui.chatting.gallery.n0.j(this.f190017f, sn0.g0.ch(this.f190018g, j17), false)) {
                this.f190026r = true;
            }
            if (e()) {
                boolean z16 = this.f190026r;
                q3 q3Var = this.f190025q;
                if (z16) {
                    q3Var.post(new p1(this));
                } else {
                    q3Var.post(new o1(this));
                }
            }
        }
    }

    public void i(boolean z16, int i16) {
        if (!z16 && this.f190028t + this.f190027s == this.f190016e.size()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] that's all msg :%s offset:%s", Integer.valueOf(this.f190028t), Integer.valueOf(i16));
            return;
        }
        this.f190020i.f186748o = true;
        MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) this.f190015d;
        if (z16) {
            mediaHistoryGalleryUI.N6(true, null);
        } else {
            mediaHistoryGalleryUI.f188775y = ((GridLayoutManager) mediaHistoryGalleryUI.f188760g.getLayoutManager()).y();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryUI", "onDataLoading mLastVisibleItemPosition:%s", Integer.valueOf(mediaHistoryGalleryUI.f188775y));
        rg0.j1.i();
        rg0.j1.e().j(new k1(this, z16, i16));
    }

    public void j() {
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.c2.ga().d(this);
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().y(this);
        MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) this.f190015d;
        mediaHistoryGalleryUI.O6();
        mediaHistoryGalleryUI.f188768r = false;
        mediaHistoryGalleryUI.N6(false, "");
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        ox4.d dVar = this.f190015d;
        if (dVar == null || !((MediaHistoryGalleryUI) dVar).f188768r) {
            return;
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String str = p0Var.f260401a;
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaHistoryGalleryPresenter", "[notifyChanged] videoInfo is null!", null);
            j();
            ((MediaHistoryGalleryUI) this.f190015d).L6(0);
        } else if (t2VarG.i()) {
            this.f190024p--;
            i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
            if (i8VarCh != null) {
                com.tencent.mm.ui.chatting.gallery.n0.l(this.f190017f, i8VarCh, false);
            }
        }
        if (e()) {
            boolean z16 = this.f190026r;
            q3 q3Var = this.f190025q;
            if (z16) {
                q3Var.post(new q1(this));
            } else {
                q3Var.post(new r1(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.o3
    public void o0(i8 i8Var, boolean z16) {
        this.f190023o = true;
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
