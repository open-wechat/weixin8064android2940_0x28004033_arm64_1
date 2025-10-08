package com.tencent.mm.plugin.scanner.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanDarkDetectEvent;
import com.tencent.mm.autogen.events.ScanFlashSwitchEvent;
import com.tencent.mm.plugin.licence.model.LibCardRecog;
import com.tencent.mm.plugin.scanner.ui.ScannerFlashSwitcher;
import com.tencent.mm.plugin.scanner.util.ScanCameraLightDetector;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class ScanCardRectView extends ScanView {

    /* renamed from: z */
    public static final /* synthetic */ int f150519z = 0;

    /* renamed from: o */
    public int f150520o;

    /* renamed from: p */
    public long f150521p;

    /* renamed from: q */
    public ScanRectDecorView f150522q;

    /* renamed from: r */
    public CardHighLightEdgeView f150523r;

    /* renamed from: s */
    public q f150524s;

    /* renamed from: t */
    public View f150525t;

    /* renamed from: u */
    public ScannerFlashSwitcher f150526u;

    /* renamed from: v */
    public final en3.a f150527v;

    /* renamed from: w */
    public final en3.e f150528w;

    /* renamed from: x */
    public final IListener f150529x;

    /* renamed from: y */
    public final IListener f150530y;

    /* renamed from: com.tencent.mm.plugin.scanner.view.ScanCardRectView$10 */
    public class AnonymousClass10 extends IListener<ScanFlashSwitchEvent> {
        public AnonymousClass10(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 208336003;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
            ScanCardRectView scanCardRectView = ScanCardRectView.this;
            if (i16 == 1) {
                int i17 = ScanCardRectView.f150519z;
                dn3.a aVar = (dn3.a) scanCardRectView.f201916e;
                if (!aVar.f422480j) {
                    aVar.t();
                }
            } else {
                int i18 = ScanCardRectView.f150519z;
                dn3.a aVar2 = (dn3.a) scanCardRectView.f201916e;
                if (aVar2.f422480j) {
                    aVar2.q();
                }
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.view.ScanCardRectView$9 */
    public class AnonymousClass9 extends IListener<ScanDarkDetectEvent> {
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -890853388;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            boolean z16 = ((ScanDarkDetectEvent) iEvent).f52075g.f214123a;
            ScanCardRectView scanCardRectView = ScanCardRectView.this;
            if (z16) {
                ScannerFlashSwitcher scannerFlashSwitcher = scanCardRectView.f150526u;
                if (scannerFlashSwitcher == null || scannerFlashSwitcher.isShown()) {
                    return false;
                }
                scanCardRectView.f150526u.d();
                return false;
            }
            ScannerFlashSwitcher scannerFlashSwitcher2 = scanCardRectView.f150526u;
            if (scannerFlashSwitcher2 == null || scannerFlashSwitcher2.f150135g) {
                return false;
            }
            scannerFlashSwitcher2.b();
            return false;
        }
    }

    public ScanCardRectView(Context context) {
        super(context);
        this.f150527v = new i(this);
        this.f150528w = new n(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f150529x = new IListener<ScanDarkDetectEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -890853388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((ScanDarkDetectEvent) iEvent).f52075g.f214123a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (z16) {
                    ScannerFlashSwitcher scannerFlashSwitcher = scanCardRectView.f150526u;
                    if (scannerFlashSwitcher == null || scannerFlashSwitcher.isShown()) {
                        return false;
                    }
                    scanCardRectView.f150526u.d();
                    return false;
                }
                ScannerFlashSwitcher scannerFlashSwitcher2 = scanCardRectView.f150526u;
                if (scannerFlashSwitcher2 == null || scannerFlashSwitcher2.f150135g) {
                    return false;
                }
                scannerFlashSwitcher2.b();
                return false;
            }
        };
        this.f150530y = new IListener<ScanFlashSwitchEvent>(b0Var2) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (i16 == 1) {
                    int i17 = ScanCardRectView.f150519z;
                    dn3.a aVar = (dn3.a) scanCardRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanCardRectView.f150519z;
                    dn3.a aVar2 = (dn3.a) scanCardRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void b() {
        this.f201916e = new dn3.a();
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void d() {
        super.d();
        CardHighLightEdgeView cardHighLightEdgeView = new CardHighLightEdgeView(getContext());
        this.f150523r = cardHighLightEdgeView;
        addView(cardHighLightEdgeView, new FrameLayout.LayoutParams(-1, -1));
        ScanRectDecorView scanRectDecorView = new ScanRectDecorView(getContext());
        this.f150522q = scanRectDecorView;
        addView(scanRectDecorView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void e() {
        super.e();
        p();
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void f() {
        super.f();
        if (!((xc5.c) this.f201916e).f422472b) {
            g(new e(this));
        } else if (((xc5.c) this.f201916e).f422473c) {
            k(0L);
        } else {
            i(new h(this));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f150521p = jCurrentTimeMillis;
        int i16 = this.f150520o;
        if (i16 == 7) {
            en3.c cVar = en3.c.f222224l;
            en3.a aVar = this.f150527v;
            synchronized (cVar.f222227b) {
                cVar.f222230e = jCurrentTimeMillis;
                cVar.f222236k = 0;
                cVar.f222231f = aVar;
            }
        } else if (i16 == 9 || i16 == 11 || i16 == 10) {
            if (i16 == 9 || i16 == 11) {
                en3.f fVar = en3.f.f222243m;
                en3.e eVar = this.f150528w;
                synchronized (fVar.f222245b) {
                    fVar.f222252i = 1;
                    fVar.f222248e = jCurrentTimeMillis;
                    fVar.f222253j = 0;
                    fVar.f222249f = eVar;
                }
            } else if (i16 == 10) {
                en3.f fVar2 = en3.f.f222243m;
                en3.e eVar2 = this.f150528w;
                synchronized (fVar2.f222245b) {
                    fVar2.f222252i = 2;
                    fVar2.f222248e = jCurrentTimeMillis;
                    fVar2.f222253j = 0;
                    fVar2.f222249f = eVar2;
                }
            }
        }
        ScanRectDecorView scanRectDecorView = this.f150522q;
        if (scanRectDecorView.f150542d.isStarted()) {
            return;
        }
        scanRectDecorView.f150543e.setVisibility(0);
        scanRectDecorView.f150542d.start();
    }

    public Rect getDecorRect() {
        return this.f150522q.getDecorRect();
    }

    public final void l() {
        ScannerFlashSwitcher scannerFlashSwitcher = (ScannerFlashSwitcher) this.f150525t.findViewById(R.id.mab);
        this.f150526u = scannerFlashSwitcher;
        if (scannerFlashSwitcher != null) {
            scannerFlashSwitcher.setOnClickListener(new o(this));
        }
        this.f150529x.alive();
        this.f150530y.alive();
        x3.i(new p(this), 300L);
    }

    public void m() {
        Log.i("ScanView", "onDestroy");
        this.f201915d.setSurfaceTextureListener(null);
        en3.c.f222224l.b();
        en3.f fVar = en3.f.f222243m;
        fVar.getClass();
        m2.j("MicroMsg.LicenseCardDecodeQueue", "release", null);
        synchronized (fVar.f222246c) {
            if (fVar.f222250g) {
                LibCardRecog.recognizeCardRelease();
            }
            fVar.f222250g = false;
        }
    }

    public void n() {
        Log.i("ScanView", "onStop");
        a();
        tn.n.f365950a.b();
        ScannerFlashSwitcher scannerFlashSwitcher = this.f150526u;
        if (scannerFlashSwitcher != null) {
            scannerFlashSwitcher.a();
        }
        ScanCameraLightDetector.f150460l.d();
        this.f150530y.dead();
        this.f150529x.dead();
    }

    public final boolean o() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_id_card_scan_v2, 0) == 1;
        m2.j("MicroMsg.ScanCardRectView", "id_card_scan_v2: %s", Boolean.valueOf(z16));
        return z16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Point point = new Point();
        getDisplay().getSize(point);
        m2.j("MicroMsg.ScanCardRectView", "screenSize %s", point);
        View view = this.f150525t;
        if (view != null) {
            removeView(view);
        }
        switch (this.f150520o) {
            case 7:
                this.f150525t = View.inflate(getContext(), R.layout.chp, null);
                String stringExtra = ((Activity) getContext()).getIntent().getStringExtra("bank_card_owner");
                boolean z16 = x8.f182599a;
                String str = stringExtra != null ? stringExtra : "";
                String str2 = String.format(getContext().getResources().getString(R.string.i8w), str);
                View viewFindViewById = this.f150525t.findViewById(R.id.ofg);
                if (x8.K0(str)) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/scanner/view/ScanCardRectView", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/scanner/view/ScanCardRectView", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ((TextView) this.f150525t.findViewById(R.id.ad8)).setText(str2);
                    this.f150525t.findViewById(R.id.ad6).setOnClickListener(new d(this));
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/view/ScanCardRectView", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/scanner/view/ScanCardRectView", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                addView(this.f150525t, new FrameLayout.LayoutParams(-1, -1));
                Rect rect = new Rect();
                rect.left = is4.a.b(getContext(), 40);
                rect.right = point.x - is4.a.b(getContext(), 40);
                int iWidth = (point.y - ((int) (rect.width() / 1.586f))) / 2;
                rect.top = iWidth;
                rect.bottom = iWidth + ((int) (rect.width() / 1.586f));
                m2.j("MicroMsg.ScanCardRectView", "scan bank card rect %s", rect);
                this.f150522q.c(rect.width(), rect.height());
                this.f150523r.setCardRect(rect);
                l();
                break;
            case 8:
            default:
                m2.e("MicroMsg.ScanCardRectView", "unknown mode!", null);
                break;
            case 9:
            case 11:
                Rect rect2 = new Rect();
                rect2.left = is4.a.b(getContext(), 40);
                rect2.right = point.x - is4.a.b(getContext(), 40);
                int iWidth2 = (point.y - ((int) (rect2.width() / 1.586f))) / 2;
                rect2.top = iWidth2;
                rect2.bottom = iWidth2 + ((int) (rect2.width() / 1.586f));
                m2.j("MicroMsg.ScanCardRectView", "scan id card rect %s", rect2);
                this.f150522q.c(rect2.width(), rect2.height());
                this.f150523r.setCardRect(rect2);
                View viewInflate = View.inflate(getContext(), R.layout.chv, null);
                this.f150525t = viewInflate;
                addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
                TextView textView = (TextView) this.f150525t.findViewById(R.id.avx);
                textView.setShadowLayer(3.0f, 0.0f, 0.0f, -16777216);
                textView.setText(getContext().getResources().getString(R.string.i9y));
                oj.o0(textView.getPaint(), 0.8f);
                l();
                break;
            case 10:
                Rect rect3 = new Rect();
                rect3.left = is4.a.b(getContext(), 40);
                rect3.right = point.x - is4.a.b(getContext(), 40);
                int iWidth3 = (point.y - ((int) (rect3.width() / 1.467f))) / 2;
                rect3.top = iWidth3;
                rect3.bottom = iWidth3 + ((int) (rect3.width() / 1.467f));
                m2.j("MicroMsg.ScanCardRectView", "scan driver card rect %s", rect3);
                this.f150522q.c(rect3.width(), rect3.height());
                this.f150523r.setCardRect(rect3);
                View viewInflate2 = View.inflate(getContext(), R.layout.chv, null);
                this.f150525t = viewInflate2;
                addView(viewInflate2, new FrameLayout.LayoutParams(-1, -1));
                ((TextView) this.f150525t.findViewById(R.id.avx)).setText("");
                l();
                break;
        }
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        m2.j("MicroMsg.ScanCardRectView", "onAutoFocus %s", Boolean.valueOf(z16));
        if (z16) {
            k(0L);
        }
        c(1000);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.f201919h = 0L;
        StringBuilder sb6 = new StringBuilder("onPreviewFrame null data:");
        sb6.append(bArr == null);
        m2.j("MicroMsg.ScanCardRectView", sb6.toString(), null);
        if (((xc5.c) this.f201916e).f422473c && ((dn3.a) this.f201916e).s()) {
            ScanCameraLightDetector scanCameraLightDetector = ScanCameraLightDetector.f150460l;
            Point point = ((dn3.a) this.f201916e).f422474d;
            scanCameraLightDetector.b(bArr, point.x, point.y);
        }
        int i16 = this.f150520o;
        if (i16 != 7) {
            if (i16 == 11) {
                Rect decorRect = getDecorRect();
                double d16 = o() ? 30.0d : 0.0d;
                double d17 = decorRect.bottom - decorRect.top;
                double d18 = decorRect.right - decorRect.left;
                double d19 = ((d17 / d18) * (d18 + d16)) - d17;
                int i17 = (int) (d16 * 0.5d);
                int i18 = (int) (d19 * 0.5d);
                Rect rectG = ((xc5.c) this.f201916e).g(new Rect(decorRect.left - i17, decorRect.top - i18, decorRect.right + i17, decorRect.bottom + i18));
                en3.f fVar = en3.f.f222243m;
                xc5.c cVar = (xc5.c) this.f201916e;
                fVar.b(bArr, cVar.f422474d, cVar.f422479i, rectG);
                if ("auto".equals(((xc5.c) this.f201916e).d(true)) || fVar.f222253j <= 10) {
                    return;
                }
                m2.j("MicroMsg.ScanCardRectView", "change to FOCUS_MODE_AUTO", null);
                ((xc5.c) this.f201916e).j("auto");
                c(100L);
                return;
            }
            return;
        }
        Rect rectG2 = ((xc5.c) this.f201916e).g(getDecorRect());
        en3.c cVar2 = en3.c.f222224l;
        xc5.c cVar3 = (xc5.c) this.f201916e;
        Point point2 = cVar3.f422474d;
        int i19 = cVar3.f422479i;
        synchronized (cVar2.f222227b) {
            if (rectG2.width() != cVar2.f222234i.width() || rectG2.height() != cVar2.f222234i.height()) {
                synchronized (cVar2.f222228c) {
                    try {
                        if (cVar2.f222232g) {
                            boolean z16 = lc5.h.f297479a;
                            com.tencent.wechat.aff.iam_scan.c.f202782b.e();
                        }
                    } finally {
                    }
                }
                cVar2.f222232g = false;
            }
        }
        m2.j("MicroMsg.BankCardDetectQueue", "resolution %s, rotation %d, rect %s", point2, Integer.valueOf(i19), rectG2);
        if (!cVar2.f222232g) {
            synchronized (cVar2.f222228c) {
                m2.j("MicroMsg.BankCardDetectQueue", "rect %s", rectG2);
                cVar2.f222234i = rectG2;
                float fWidth = rectG2.width();
                float f16 = en3.c.f222225m;
                int i26 = (int) (fWidth * f16);
                int iHeight = (int) (rectG2.height() * f16);
                cVar2.f222235j.left = rectG2.left - ((i26 - rectG2.width()) / 2);
                cVar2.f222235j.top = rectG2.top - ((iHeight - rectG2.height()) / 2);
                Rect rect = cVar2.f222235j;
                rect.right = rect.left + i26;
                rect.bottom = rect.top + iHeight;
                m2.j("MicroMsg.BankCardDetectQueue", "cropRect %s", rect);
                boolean z17 = lc5.h.f297479a;
                cVar2.f222232g = com.tencent.wechat.aff.iam_scan.c.f202782b.c(i26, iHeight, 8, false) == 0;
            }
        }
        if (cVar2.f222232g) {
            synchronized (cVar2.f222227b) {
                ((HashMap) cVar2.f222226a).clear();
                ((HashMap) cVar2.f222226a).put("param_preview_data", bArr);
                ((HashMap) cVar2.f222226a).put("param_camera_resolution", point2);
                ((HashMap) cVar2.f222226a).put("param_camera_rotation", Integer.valueOf(i19));
                if (!cVar2.f222233h) {
                    long j16 = cVar2.f222230e;
                    if (j16 != 0) {
                        m2.j("MicroMsg.BankCardDetectQueue", "%d submit decode bankcard", Long.valueOf(j16));
                        cVar2.f222229d.execute(new en3.b(cVar2, cVar2.f222230e));
                    }
                }
            }
        }
        if ("auto".equals(((xc5.c) this.f201916e).d(true)) || cVar2.f222236k <= 10) {
            return;
        }
        m2.j("MicroMsg.ScanCardRectView", "change to FOCUS_MODE_AUTO", null);
        ((xc5.c) this.f201916e).j("auto");
        c(100L);
    }

    public final void p() {
        en3.c.f222224l.b();
        en3.f.f222243m.d(this.f150521p);
        this.f150521p = 0L;
    }

    public void setDecorRect(Rect rect) {
        this.f150522q.setDecorRect(rect);
        this.f150523r.setCardRect(rect);
    }

    public void setMode(int i16) {
        this.f150520o = i16;
        this.f150521p = 0L;
    }

    public void setScanCallback(q qVar) {
        this.f150524s = qVar;
    }

    public ScanCardRectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150527v = new i(this);
        this.f150528w = new n(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f150529x = new IListener<ScanDarkDetectEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -890853388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((ScanDarkDetectEvent) iEvent).f52075g.f214123a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (z16) {
                    ScannerFlashSwitcher scannerFlashSwitcher = scanCardRectView.f150526u;
                    if (scannerFlashSwitcher == null || scannerFlashSwitcher.isShown()) {
                        return false;
                    }
                    scanCardRectView.f150526u.d();
                    return false;
                }
                ScannerFlashSwitcher scannerFlashSwitcher2 = scanCardRectView.f150526u;
                if (scannerFlashSwitcher2 == null || scannerFlashSwitcher2.f150135g) {
                    return false;
                }
                scannerFlashSwitcher2.b();
                return false;
            }
        };
        this.f150530y = new IListener<ScanFlashSwitchEvent>(b0Var2) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (i16 == 1) {
                    int i17 = ScanCardRectView.f150519z;
                    dn3.a aVar = (dn3.a) scanCardRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanCardRectView.f150519z;
                    dn3.a aVar2 = (dn3.a) scanCardRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
    }

    public ScanCardRectView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150527v = new i(this);
        this.f150528w = new n(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f150529x = new IListener<ScanDarkDetectEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -890853388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((ScanDarkDetectEvent) iEvent).f52075g.f214123a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (z16) {
                    ScannerFlashSwitcher scannerFlashSwitcher = scanCardRectView.f150526u;
                    if (scannerFlashSwitcher == null || scannerFlashSwitcher.isShown()) {
                        return false;
                    }
                    scanCardRectView.f150526u.d();
                    return false;
                }
                ScannerFlashSwitcher scannerFlashSwitcher2 = scanCardRectView.f150526u;
                if (scannerFlashSwitcher2 == null || scannerFlashSwitcher2.f150135g) {
                    return false;
                }
                scannerFlashSwitcher2.b();
                return false;
            }
        };
        this.f150530y = new IListener<ScanFlashSwitchEvent>(b0Var2) { // from class: com.tencent.mm.plugin.scanner.view.ScanCardRectView.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i162 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanCardRectView scanCardRectView = ScanCardRectView.this;
                if (i162 == 1) {
                    int i17 = ScanCardRectView.f150519z;
                    dn3.a aVar = (dn3.a) scanCardRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanCardRectView.f150519z;
                    dn3.a aVar2 = (dn3.a) scanCardRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
    }
}
