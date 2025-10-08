package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ZoomControls;
import com.tencent.mapsdk.internal.eu;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.sj;
import com.tencent.mapsdk.internal.sj.AnonymousClass5;
import com.tencent.mapsdk.internal.sl.AnonymousClass4;
import com.tencent.mapsdk.internal.tk.AnonymousClass154;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class bk implements ak, bc, fh, fn, fr {

    /* renamed from: a */
    public static final String f30414a = "key_change_style";

    /* renamed from: b */
    public tr f30415b;

    /* renamed from: c */
    public sl f30416c;

    /* renamed from: d */
    public sj f30417d;

    /* renamed from: e */
    pz f30418e;

    /* renamed from: f */
    qa.a f30419f;

    /* renamed from: g */
    Bundle f30420g;

    /* renamed from: m */
    private qs f30423m;

    /* renamed from: n */
    private int f30424n;

    /* renamed from: h */
    List<eu> f30421h = new CopyOnWriteArrayList();

    /* renamed from: o */
    private boolean f30425o = false;

    /* renamed from: i */
    public Handler f30422i = new Handler(ko.a("gesture")) { // from class: com.tencent.mapsdk.internal.bk.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            ViewGroup viewGroupAc;
            String str;
            if (message == null || (obj = message.obj) == null) {
                return;
            }
            ga gaVar = (ga) obj;
            int i16 = gaVar.f30991f;
            if (i16 == 0) {
                sl slVar = bk.this.f30416c;
                if (slVar != null) {
                    boolean z16 = gaVar.f30992g;
                    boolean z17 = gaVar.f30993h;
                    if (slVar.f32874b != null) {
                        ko.a(slVar.new AnonymousClass4(z16, z17));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 != 1) {
                if (i16 == 3 && hn.f31248i == 1) {
                    if (TextUtils.equals(tf.f33002c, "wechat") || (viewGroupAc = bk.this.f30415b.ac()) == null) {
                        return;
                    }
                    bk bkVar = bk.this;
                    if (bkVar.f30418e == null) {
                        bkVar.f30418e = new pz(viewGroupAc.getContext().getApplicationContext(), bk.this.f30415b.d_);
                        bk bkVar2 = bk.this;
                        bkVar2.f30418e.f32281b = bkVar2.f30419f;
                    }
                    bk.this.f30418e.a(viewGroupAc, null);
                    return;
                }
                if (i16 == 2 && bk.this.f30415b.O) {
                    boolean zB = v.b(gaVar.f30997l);
                    VectorMap vectorMap = (VectorMap) bk.this.f30415b.e_;
                    String str2 = zB ? om.f32032b : om.f32031a;
                    tk tkVar = vectorMap.f33928o.f31947i;
                    if (tkVar == null || 0 == tkVar.f33082e) {
                        return;
                    }
                    tkVar.a(tkVar.new AnonymousClass154(str2));
                    return;
                }
                return;
            }
            sj sjVar = bk.this.f30417d;
            if (sjVar != null) {
                int i17 = gaVar.f30994i;
                double d16 = gaVar.f30995j;
                sjVar.f32831k = i17;
                sjVar.f32832l = d16;
                int width = sjVar.f32814a.getWidth();
                if (width <= 0) {
                    width = 1000;
                }
                int iCeil = (int) Math.ceil(width / 4.0f);
                int iCeil2 = (int) (Math.ceil((sjVar.f32825d * 3.0f) / 8.0f) - (sjVar.f32830j * 6.0f));
                float[] fArr = sj.f32812f;
                int length = fArr.length;
                int i18 = sjVar.f32831k - sjVar.f32836p;
                if (i18 < 0) {
                    i18 = 0;
                }
                if (i18 >= length) {
                    i18 = length - 1;
                }
                float f16 = fArr[i18];
                if (sjVar.f32827g != f16) {
                    sjVar.f32827g = f16;
                    ko.a(sjVar.new AnonymousClass5());
                }
                float f17 = iCeil;
                double d17 = sjVar.f32832l;
                if (d17 != 0.0d) {
                    f17 = (float) (f16 / d17);
                }
                int iRound = Math.round(f17);
                sjVar.f32829i = iRound;
                if (iRound > iCeil2) {
                    sjVar.f32829i = iCeil2;
                } else if (iRound < iCeil) {
                    sjVar.f32829i = iCeil;
                }
                if (f16 >= 1000.0f) {
                    f16 /= 1000.0f;
                    str = "\u516c\u91cc";
                } else {
                    str = "\u7c73";
                }
                sjVar.f32828h = ((int) f16) + str;
                sjVar.f();
            }
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.bk$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            ViewGroup viewGroupAc;
            String str;
            if (message == null || (obj = message.obj) == null) {
                return;
            }
            ga gaVar = (ga) obj;
            int i16 = gaVar.f30991f;
            if (i16 == 0) {
                sl slVar = bk.this.f30416c;
                if (slVar != null) {
                    boolean z16 = gaVar.f30992g;
                    boolean z17 = gaVar.f30993h;
                    if (slVar.f32874b != null) {
                        ko.a(slVar.new AnonymousClass4(z16, z17));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i16 != 1) {
                if (i16 == 3 && hn.f31248i == 1) {
                    if (TextUtils.equals(tf.f33002c, "wechat") || (viewGroupAc = bk.this.f30415b.ac()) == null) {
                        return;
                    }
                    bk bkVar = bk.this;
                    if (bkVar.f30418e == null) {
                        bkVar.f30418e = new pz(viewGroupAc.getContext().getApplicationContext(), bk.this.f30415b.d_);
                        bk bkVar2 = bk.this;
                        bkVar2.f30418e.f32281b = bkVar2.f30419f;
                    }
                    bk.this.f30418e.a(viewGroupAc, null);
                    return;
                }
                if (i16 == 2 && bk.this.f30415b.O) {
                    boolean zB = v.b(gaVar.f30997l);
                    VectorMap vectorMap = (VectorMap) bk.this.f30415b.e_;
                    String str2 = zB ? om.f32032b : om.f32031a;
                    tk tkVar = vectorMap.f33928o.f31947i;
                    if (tkVar == null || 0 == tkVar.f33082e) {
                        return;
                    }
                    tkVar.a(tkVar.new AnonymousClass154(str2));
                    return;
                }
                return;
            }
            sj sjVar = bk.this.f30417d;
            if (sjVar != null) {
                int i17 = gaVar.f30994i;
                double d16 = gaVar.f30995j;
                sjVar.f32831k = i17;
                sjVar.f32832l = d16;
                int width = sjVar.f32814a.getWidth();
                if (width <= 0) {
                    width = 1000;
                }
                int iCeil = (int) Math.ceil(width / 4.0f);
                int iCeil2 = (int) (Math.ceil((sjVar.f32825d * 3.0f) / 8.0f) - (sjVar.f32830j * 6.0f));
                float[] fArr = sj.f32812f;
                int length = fArr.length;
                int i18 = sjVar.f32831k - sjVar.f32836p;
                if (i18 < 0) {
                    i18 = 0;
                }
                if (i18 >= length) {
                    i18 = length - 1;
                }
                float f16 = fArr[i18];
                if (sjVar.f32827g != f16) {
                    sjVar.f32827g = f16;
                    ko.a(sjVar.new AnonymousClass5());
                }
                float f17 = iCeil;
                double d17 = sjVar.f32832l;
                if (d17 != 0.0d) {
                    f17 = (float) (f16 / d17);
                }
                int iRound = Math.round(f17);
                sjVar.f32829i = iRound;
                if (iRound > iCeil2) {
                    sjVar.f32829i = iCeil2;
                } else if (iRound < iCeil) {
                    sjVar.f32829i = iCeil;
                }
                if (f16 >= 1000.0f) {
                    f16 /= 1000.0f;
                    str = "\u516c\u91cc";
                } else {
                    str = "\u7c73";
                }
                sjVar.f32828h = ((int) f16) + str;
                sjVar.f();
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bk$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            bk bkVar = bk.this;
            Bundle bundle = bkVar.f30420g;
            ViewGroup viewGroupAc = bkVar.f30415b.ac();
            Iterator<eu> it = bkVar.f30421h.iterator();
            while (it.hasNext()) {
                it.next().a(viewGroupAc, bundle);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bk$3 */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a */
        static final /* synthetic */ int[] f30428a;

        static {
            int[] iArr = new int[eu.b.values().length];
            f30428a = iArr;
            try {
                iArr[eu.b.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30428a[eu.b.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30428a[eu.b.RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30428a[eu.b.RIGHT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface a {
        void a();
    }

    public bk(bd bdVar, ViewGroup viewGroup, WeakReference<bu> weakReference) {
        if (weakReference == null || viewGroup == null) {
            return;
        }
        tr trVar = (tr) bdVar.d();
        this.f30415b = trVar;
        ((VectorMap) trVar.e_).a(this);
        Object obj = (bu) weakReference.get();
        if (obj instanceof View) {
            View view = (View) obj;
            if (viewGroup.indexOfChild(view) < 0) {
                viewGroup.addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
                viewGroup.requestLayout();
            }
        }
        sj sjVar = new sj(bdVar.getContext(), this.f30415b, ((VectorMap) this.f30415b.e_).p());
        this.f30417d = sjVar;
        this.f30415b.f33613l = sjVar;
        qs qsVar = new qs(bdVar);
        this.f30423m = qsVar;
        this.f30417d.f32841u = qsVar;
        this.f30415b.f33614m = qsVar;
        this.f30416c = new sl(bdVar.getContext(), this.f30415b);
        this.f30421h.add(this.f30417d);
        this.f30421h.add(this.f30416c);
        this.f30421h.add(this.f30423m);
        this.f30415b.a((fh) this);
        tr trVar2 = this.f30415b;
        trVar2.f33604ai.remove(this);
        trVar2.f33604ai.add(this);
        this.f30415b.a((fn) this);
    }

    private void k() {
        tr trVar = this.f30415b;
        if (trVar == null) {
            return;
        }
        Handler handler = this.f30422i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ((VectorMap) trVar.e_).f33928o.f31949k.b(this);
        trVar.f33604ai.remove(this);
        trVar.b((fh) this);
        ViewGroup viewGroupAc = trVar.ac();
        if (viewGroupAc != null) {
            viewGroupAc.removeAllViews();
        }
        Iterator<eu> it = this.f30421h.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        this.f30421h.clear();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void g(boolean z16) {
        this.f30415b.e(z16);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void h(boolean z16) {
        this.f30415b.f(z16);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void i(boolean z16) {
        this.f30415b.f33682al = z16;
        d(z16);
        f(z16);
        g(z16);
        h(z16);
    }

    public final void j() {
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.bk.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                bk bkVar = bk.this;
                Bundle bundle = bkVar.f30420g;
                ViewGroup viewGroupAc = bkVar.f30415b.ac();
                Iterator<eu> it = bkVar.f30421h.iterator();
                while (it.hasNext()) {
                    it.next().a(viewGroupAc, bundle);
                }
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void l(boolean z16) {
        M m16;
        ne neVar;
        ad adVar;
        tr trVar = this.f30415b;
        if (trVar == null || (m16 = trVar.e_) == 0 || (neVar = ((VectorMap) m16).f33928o) == null || (adVar = neVar.f31949k) == null) {
            return;
        }
        adVar.L = z16;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void m(boolean z16) {
        M m16;
        ne neVar;
        ad adVar;
        tr trVar = this.f30415b;
        if (trVar == null || (m16 = trVar.e_) == 0 || (neVar = ((VectorMap) m16).f33928o) == null || (adVar = neVar.f31949k) == null) {
            return;
        }
        adVar.M = z16;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void n(boolean z16) {
        ac acVar;
        qs qsVar = this.f30423m;
        tr trVar = qsVar.f32484e;
        if (trVar != null) {
            if (z16) {
                qsVar.f32481b = true;
            } else {
                qsVar.f32481b = false;
            }
            boolean z17 = qsVar.f32481b;
            if (trVar != null) {
                if (qsVar.f32480a == null) {
                    if (!z17) {
                        return;
                    } else {
                        qsVar.e();
                    }
                }
                VectorMap vectorMap = (VectorMap) qsVar.f32484e.e_;
                if (qsVar.f32481b && z17 && (acVar = qsVar.f32483d) != null && acVar.f30216f) {
                    qsVar.a(vectorMap.f33930q.u());
                    return;
                }
                qsVar.a((IndoorBuilding) null);
                if (qsVar.f32480a.getVisibility() != 8) {
                    qsVar.f32480a.setVisibility(8);
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void o(boolean z16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.f32834n = !z16;
            sjVar.e();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void b(boolean z16) {
        tr trVar = this.f30415b;
        if (trVar.O != z16) {
            ga gaVar = new ga();
            gaVar.f30991f = 2;
            Iterator<fh> it = trVar.f33617p.iterator();
            while (it.hasNext()) {
                it.next().a(gaVar);
            }
        }
        trVar.O = z16;
        ad adVar = ((VectorMap) trVar.e_).f33928o.f31949k;
        adVar.G = z16;
        adVar.f30267z.i().b(adVar.G);
        ((VectorMap) trVar.e_).f33928o.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void c(boolean z16) {
        this.f30425o = z16;
        sl slVar = this.f30416c;
        slVar.f32878f = z16;
        if (z16 && slVar.f32875c == null) {
            slVar.b(slVar.f32873a);
        }
        sk skVar = slVar.f32875c;
        if (skVar != null) {
            skVar.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void d(boolean z16) {
        this.f30415b.b(z16);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void e(boolean z16) {
        this.f30415b.c(z16);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void f(boolean z16) {
        this.f30415b.d(z16);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean g() {
        return this.f30415b.k();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean h() {
        qs qsVar = this.f30423m;
        if (qsVar != null) {
            return qsVar.f32481b;
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void j(boolean z16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            if (sjVar.f32833m != z16) {
                sjVar.f32833m = z16;
                List<sj.c> list = sjVar.f32838r;
                if (list != null) {
                    Iterator<sj.c> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().b(sjVar.f32835o, new Rect(sjVar.f32839s, sjVar.f32840t, 0, 0), sjVar.f32833m);
                    }
                }
            }
            sjVar.e();
        }
    }

    private void a(a aVar) {
        sl slVar = this.f30416c;
        if (slVar != null) {
            slVar.f32876d = aVar;
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean d() {
        return this.f30415b.h();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean e() {
        return this.f30415b.i();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean f() {
        return this.f30415b.j();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void g(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.f32826e = i16;
            sjVar.f32837q = Float.MIN_VALUE;
            sjVar.h();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void d(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.a(eu.a.BOTTOM, i16);
            this.f30417d.h();
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void e(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.b(eu.b.a(i16));
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void f(int i16) {
        tr trVar = this.f30415b;
        if (trVar != null) {
            trVar.a(i16);
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void h(int i16) {
        sl slVar = this.f30416c;
        if (slVar != null) {
            slVar.a(eu.b.a(i16));
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(boolean z16) {
        sl slVar = this.f30416c;
        slVar.f32879g = z16;
        if (z16 && slVar.f32874b == null) {
            slVar.a(slVar.f32873a);
        }
        ZoomControls zoomControls = slVar.f32874b;
        if (zoomControls != null) {
            zoomControls.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // com.tencent.mapsdk.internal.fr
    public final void i(int i16) {
        if (this.f30420g == null) {
            this.f30420g = new Bundle();
        }
        this.f30420g.putInt(f30414a, i16);
        j();
        ga gaVar = new ga();
        gaVar.f30991f = 2;
        gaVar.f30997l = i16;
        a(gaVar);
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean c() {
        return this.f30425o;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void c(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.a(eu.a.LEFT, i16);
            this.f30417d.h();
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean a() {
        ZoomControls zoomControls = this.f30416c.f32874b;
        return zoomControls != null && zoomControls.getVisibility() == 0;
    }

    private void a(Bundle bundle) {
        ViewGroup viewGroupAc = this.f30415b.ac();
        Iterator<eu> it = this.f30421h.iterator();
        while (it.hasNext()) {
            it.next().a(viewGroupAc, bundle);
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean i() {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            return sjVar.f32833m;
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void k(boolean z16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.f32823b = z16;
            ImageView imageView = sjVar.f32814a;
            if (imageView != null) {
                imageView.setVisibility(z16 ? 0 : 4);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(int i16, float f16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            eu.a aVarA = eu.a.a(i16);
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            sjVar.f32824c[aVarA.f30851e] = f16;
            sjVar.h();
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final boolean b() {
        return this.f30415b.O;
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
        this.f30424n = i17;
        Iterator<eu> it = this.f30421h.iterator();
        while (it.hasNext()) {
            it.next().b(i16, i17);
        }
        j();
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final float a(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar == null) {
            return 0.0f;
        }
        return sjVar.f32824c[eu.a.a(i16).f30851e];
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(int i16, int i17, int i18, int i19, int i26) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.a(eu.b.a(i16));
            this.f30417d.a(eu.a.TOP, i17);
            this.f30417d.a(eu.a.BOTTOM, i18);
            this.f30417d.a(eu.a.LEFT, i19);
            this.f30417d.a(eu.a.RIGHT, i26);
            this.f30417d.h();
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void b(int i16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.a(eu.b.a(i16));
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void b(int i16, int i17, int i18, int i19, int i26) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            sjVar.b(eu.b.a(i16));
            this.f30417d.b(eu.a.TOP, i17);
            this.f30417d.b(eu.a.BOTTOM, i18);
            this.f30417d.b(eu.a.LEFT, i19);
            this.f30417d.b(eu.a.RIGHT, i26);
            this.f30417d.i();
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(int i16, int[] iArr) {
        if (this.f30417d != null) {
            eu.b bVarA = eu.b.a(i16);
            this.f30417d.a(bVarA);
            int i17 = AnonymousClass3.f30428a[bVarA.ordinal()];
            if (i17 == 1) {
                this.f30417d.a(eu.a.TOP, iArr[0]);
                this.f30417d.a(eu.a.LEFT, iArr[1]);
            } else if (i17 == 2) {
                this.f30417d.a(eu.a.BOTTOM, iArr[0]);
                this.f30417d.a(eu.a.LEFT, iArr[1]);
            } else if (i17 == 3) {
                this.f30417d.a(eu.a.BOTTOM, iArr[0]);
                this.f30417d.a(eu.a.RIGHT, iArr[1]);
            } else if (i17 == 4) {
                this.f30417d.a(eu.a.TOP, iArr[0]);
                this.f30417d.a(eu.a.RIGHT, iArr[1]);
            }
            this.f30417d.h();
            j();
        }
    }

    private void b(boolean z16, List<ss> list) {
        tr trVar;
        sj sjVar = this.f30417d;
        if (sjVar == null || (trVar = this.f30415b) == null || trVar.e_ == 0) {
            return;
        }
        sjVar.a(list);
        if (z16) {
            this.f30417d.g();
        }
        this.f30417d.a(this.f30415b.af(), ((ne) this.f30415b.d_).o());
    }

    @Override // com.tencent.mapsdk.internal.fh
    public final void a(ga gaVar) {
        int i16 = gaVar.f30991f;
        if (i16 != -1) {
            this.f30422i.sendMessage(this.f30422i.obtainMessage(i16, gaVar));
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(int i16, int i17) {
        tr trVar = this.f30415b;
        if (trVar != null) {
            trVar.a(i16, i17);
        }
    }

    @Override // com.tencent.mapsdk.internal.ak
    public final void a(float f16) {
        sj sjVar = this.f30417d;
        if (sjVar != null) {
            if (f16 > 1.3f) {
                f16 = 1.3f;
            }
            if (f16 < 0.7f) {
                f16 = 0.7f;
            }
            sjVar.f32826e = 0;
            sjVar.f32837q = f16;
            sjVar.h();
        }
    }

    private void a(sj.c cVar, TencentMapOptions tencentMapOptions) {
        sj sjVar;
        if (tencentMapOptions == null || tencentMapOptions.getExtSurface() == null || (sjVar = this.f30417d) == null) {
            return;
        }
        List<sj.c> list = sjVar.f32838r;
        if (list != null && cVar != null) {
            list.add(cVar);
        }
        int extSurfaceWidth = tencentMapOptions.getExtSurfaceWidth();
        int extSurfaceHeight = tencentMapOptions.getExtSurfaceHeight();
        ViewGroup viewGroupAc = this.f30415b.ac();
        if (viewGroupAc != null) {
            viewGroupAc.measure(View.MeasureSpec.makeMeasureSpec(extSurfaceWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(extSurfaceHeight, 1073741824));
        }
        b(extSurfaceWidth, extSurfaceHeight);
    }

    public final void a(qa.a aVar, TencentMapOptions tencentMapOptions) {
        if (tencentMapOptions == null || tencentMapOptions.getExtSurface() == null) {
            return;
        }
        this.f30419f = aVar;
        int extSurfaceWidth = tencentMapOptions.getExtSurfaceWidth();
        int extSurfaceHeight = tencentMapOptions.getExtSurfaceHeight();
        ViewGroup viewGroupAc = this.f30415b.ac();
        if (viewGroupAc != null) {
            viewGroupAc.measure(View.MeasureSpec.makeMeasureSpec(extSurfaceWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(extSurfaceHeight, 1073741824));
        }
        b(extSurfaceWidth, extSurfaceHeight);
    }

    @Override // com.tencent.mapsdk.internal.bc
    public final void a(boolean z16, List<ss> list) {
        tr trVar;
        sj sjVar = this.f30417d;
        if (sjVar == null || (trVar = this.f30415b) == null || trVar.e_ == 0) {
            return;
        }
        sjVar.a(list);
        if (z16) {
            this.f30417d.g();
        }
        this.f30417d.a(this.f30415b.af(), ((ne) this.f30415b.d_).o());
    }

    private static /* synthetic */ void a(bk bkVar, Bundle bundle) {
        ViewGroup viewGroupAc = bkVar.f30415b.ac();
        Iterator<eu> it = bkVar.f30421h.iterator();
        while (it.hasNext()) {
            it.next().a(viewGroupAc, bundle);
        }
    }
}
