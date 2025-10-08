package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderExceptionDetectStruct;
import com.tencent.mm.particles.ConfettiSurfaceRenderView;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.q04;

/* loaded from: classes3.dex */
public final class av extends i {
    public int A;
    public final int B;
    public final int C;
    public final int D;
    public volatile boolean E;
    public volatile boolean F;
    public final long G;
    public final int H;
    public final int I;

    /* renamed from: J */
    public final int f106016J;
    public final long K;
    public final ArrayList L;
    public volatile long M;
    public final int[] N;
    public final int P;
    public int Q;
    public volatile boolean R;
    public volatile boolean S;
    public com.tencent.mm.sdk.platformtools.d4 T;
    public final oh5.g U;
    public final com.tencent.mm.sdk.platformtools.q3 V;

    /* renamed from: p */
    public final String f106017p;

    /* renamed from: q */
    public final float f106018q;

    /* renamed from: r */
    public final float f106019r;

    /* renamed from: s */
    public final oh5.g f106020s;

    /* renamed from: t */
    public final oh5.g f106021t;

    /* renamed from: u */
    public ConfettiSurfaceRenderView f106022u;

    /* renamed from: v */
    public final md2.a f106023v;

    /* renamed from: w */
    public final ArrayList f106024w;

    /* renamed from: x */
    public final ArrayList f106025x;

    /* renamed from: y */
    public ArrayList f106026y;

    /* renamed from: z */
    public ArrayList f106027z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(ViewGroup root, aj0.c statusMonitor, je2.a aVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106017p = "Finder.FinderLiveLikeConfettiPlugin";
        this.f106018q = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        this.f106019r = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        this.f106020s = oh5.h.a(new iu(root));
        this.f106021t = oh5.h.a(new lu(root));
        this.f106023v = new md2.a();
        this.f106024w = (aVar == null || (arrayList2 = aVar.f279573a) == null) ? new ArrayList() : arrayList2;
        this.f106025x = (aVar == null || (arrayList = aVar.f279574b) == null) ? new ArrayList() : arrayList;
        this.f106026y = new ArrayList();
        this.f106027z = new ArrayList();
        this.A = 100;
        this.B = 1;
        this.C = 2;
        this.D = 4;
        this.G = 200L;
        this.H = com.tencent.mm.ui.lk.a(root.getContext(), 40);
        this.I = com.tencent.mm.ui.lk.a(root.getContext(), 40);
        this.f106016J = (com.tencent.mm.ui.nk.b(root.getContext()).y / 2) - com.tencent.mm.ui.lk.a(root.getContext(), 24);
        com.tencent.mm.ui.lk.a(root.getContext(), 60);
        this.K = 2500L;
        this.L = new ArrayList();
        this.N = new int[]{0, 0};
        this.P = 8;
        this.T = new hu(this);
        this.U = oh5.h.a(new yu(this));
        if (!v52.r2.f378625m) {
            root.post(new fu(this));
        }
        this.V = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new ku(this));
    }

    public static final void s1(av avVar) {
        int i16;
        int[] iArr = avVar.N;
        int i17 = iArr[0];
        if (i17 <= 0 || (i16 = iArr[1]) <= 0 || i17 >= avVar.f106019r || i16 >= avVar.f106018q) {
            com.tencent.mm.sdk.platformtools.m2.j(avVar.f106017p, "[checkXyArray] likeXyArray:" + iArr[0] + ',' + iArr[1], null);
            avVar.x1();
        }
    }

    public final Bitmap A1() {
        Bitmap bitmap;
        int i16 = 0;
        int i17 = 100;
        if (this.S) {
            bitmap = z1(100) < 25 ? (Bitmap) this.f106025x.get(0) : (Bitmap) this.f106025x.get(1);
        } else {
            ArrayList arrayList = this.f106024w;
            bitmap = (Bitmap) arrayList.get(z1(arrayList.size()));
        }
        kotlin.jvm.internal.o.d(bitmap);
        if (this.f106026y.size() > 0 && this.A > 0) {
            synchronized (this.f106026y) {
                Iterator it = this.f106027z.iterator();
                if (!it.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it.next();
                while (it.hasNext()) {
                    next = Integer.valueOf(((Number) next).intValue() + ((Number) it.next()).intValue());
                }
                int iIntValue = ((Number) next).intValue();
                if (iIntValue >= 100) {
                    i17 = iIntValue;
                }
                int iZ1 = z1(i17);
                if (iZ1 > iIntValue) {
                    return bitmap;
                }
                for (Object obj : this.f106027z) {
                    int i18 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    int iIntValue2 = ((Number) obj).intValue();
                    if (iZ1 <= iIntValue2) {
                        Bitmap bitmap2 = (Bitmap) ph5.n0.Y(this.f106026y, i16);
                        if (bitmap2 != null) {
                            bitmap = bitmap2;
                        }
                        return bitmap;
                    }
                    iZ1 -= iIntValue2;
                    i16 = i18;
                }
            }
        }
        return bitmap;
    }

    public final void B1() {
        ArrayList arrayList = this.f106024w;
        int size = arrayList.size();
        Integer numValueOf = Integer.valueOf(R.drawable.br7);
        ViewGroup viewGroup = this.f3734d;
        if (size == 0) {
            Resources resources = viewGroup.getContext().getResources();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(R.drawable.br3));
            arrayList2.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            int i16 = xi0.i.f423960a;
            int i17 = xi0.i.f423960a;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            Resources resources2 = viewGroup.getContext().getResources();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(R.drawable.br4));
            arrayList3.add(resources2);
            Object obj2 = new Object();
            Collections.reverse(arrayList3);
            ie0.a.d(obj2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
            ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeResource2, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
            Resources resources3 = viewGroup.getContext().getResources();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(R.drawable.br5));
            arrayList4.add(resources3);
            Object obj3 = new Object();
            Collections.reverse(arrayList4);
            ie0.a.d(obj3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource((Resources) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue());
            ie0.a.e(obj3, bitmapDecodeResource3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap3 = Bitmap.createScaledBitmap(bitmapDecodeResource3, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap3, "createScaledBitmap(...)");
            Resources resources4 = viewGroup.getContext().getResources();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Integer.valueOf(R.drawable.br6));
            arrayList5.add(resources4);
            Object obj4 = new Object();
            Collections.reverse(arrayList5);
            ie0.a.d(obj4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource((Resources) arrayList5.get(0), ((Integer) arrayList5.get(1)).intValue());
            ie0.a.e(obj4, bitmapDecodeResource4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap4 = Bitmap.createScaledBitmap(bitmapDecodeResource4, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap4, "createScaledBitmap(...)");
            Resources resources5 = viewGroup.getContext().getResources();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(numValueOf);
            arrayList6.add(resources5);
            Object obj5 = new Object();
            Collections.reverse(arrayList6);
            ie0.a.d(obj5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource5 = BitmapFactory.decodeResource((Resources) arrayList6.get(0), ((Integer) arrayList6.get(1)).intValue());
            ie0.a.e(obj5, bitmapDecodeResource5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap5 = Bitmap.createScaledBitmap(bitmapDecodeResource5, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap5, "createScaledBitmap(...)");
            Resources resources6 = viewGroup.getContext().getResources();
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(Integer.valueOf(R.drawable.br8));
            arrayList7.add(resources6);
            Object obj6 = new Object();
            Collections.reverse(arrayList7);
            ie0.a.d(obj6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource6 = BitmapFactory.decodeResource((Resources) arrayList7.get(0), ((Integer) arrayList7.get(1)).intValue());
            ie0.a.e(obj6, bitmapDecodeResource6, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap6 = Bitmap.createScaledBitmap(bitmapDecodeResource6, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap6, "createScaledBitmap(...)");
            arrayList.add(bitmapCreateScaledBitmap);
            arrayList.add(bitmapCreateScaledBitmap2);
            arrayList.add(bitmapCreateScaledBitmap3);
            arrayList.add(bitmapCreateScaledBitmap4);
            arrayList.add(bitmapCreateScaledBitmap5);
            arrayList.add(bitmapCreateScaledBitmap6);
        }
        ArrayList arrayList8 = this.f106025x;
        if (arrayList8.size() == 0) {
            Resources resources7 = viewGroup.getContext().getResources();
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList9.add(numValueOf);
            arrayList9.add(resources7);
            Object obj7 = new Object();
            Collections.reverse(arrayList9);
            ie0.a.d(obj7, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource7 = BitmapFactory.decodeResource((Resources) arrayList9.get(0), ((Integer) arrayList9.get(1)).intValue());
            ie0.a.e(obj7, bitmapDecodeResource7, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            int i18 = xi0.i.f423960a;
            int i19 = xi0.i.f423960a;
            Bitmap bitmapCreateScaledBitmap7 = Bitmap.createScaledBitmap(bitmapDecodeResource7, i19, i19, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap7, "createScaledBitmap(...)");
            Resources resources8 = viewGroup.getContext().getResources();
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(Integer.valueOf(R.drawable.br9));
            arrayList10.add(resources8);
            Object obj8 = new Object();
            Collections.reverse(arrayList10);
            ie0.a.d(obj8, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource8 = BitmapFactory.decodeResource((Resources) arrayList10.get(0), ((Integer) arrayList10.get(1)).intValue());
            ie0.a.e(obj8, bitmapDecodeResource8, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "setupConfig", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap8 = Bitmap.createScaledBitmap(bitmapDecodeResource8, i19, i19, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap8, "createScaledBitmap(...)");
            arrayList8.add(bitmapCreateScaledBitmap7);
            arrayList8.add(bitmapCreateScaledBitmap8);
        }
    }

    public final void C1(List cheerIconInfo) {
        kotlin.jvm.internal.o.g(cheerIconInfo, "cheerIconInfo");
        this.f106026y = new ArrayList();
        this.f106027z = new ArrayList();
        this.A = 0;
        LinkedList<wq4.k00> linkedList = new LinkedList();
        linkedList.addAll(cheerIconInfo);
        for (wq4.k00 k00Var : linkedList) {
            this.A += k00Var.getInteger(1);
            String string = k00Var.getString(0);
            int integer = k00Var.getInteger(1);
            q04 q04Var = new q04();
            q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.a(string));
            q04Var.set(0, string);
            q04Var.set(1, string);
            String strK = j42.k.k(string);
            q04Var.set(46, strK);
            q04Var.set(47, strK);
            oe2.l1 l1Var = new oe2.l1(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119622f, null, null, 12, null);
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarA = p1Var.e().a(l1Var);
            cVarA.h(p1Var.h(oe2.o1.f319025d));
            cVarA.f247285d = new xu(this, integer);
            cVarA.a();
        }
    }

    public final void D1() {
        if (((zd2.v0) P0(zd2.v0.class)).f444223t3.f443947a) {
            if (((zd2.v0) P0(zd2.v0.class)).f444223t3.f443950d != 0) {
                C1(((zd2.v0) P0(zd2.v0.class)).f444223t3.f443948b);
                return;
            }
            this.f106026y.clear();
            this.f106027z.clear();
            this.A = 0;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) x52.nl.R4).getValue()).p()).booleanValue()) {
            i16 = 8;
        }
        super.K0(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [android.view.View] */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 8) {
            this.V.removeMessages(this.C);
            this.V.removeMessages(this.B);
            ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.U).getValue()).d();
            this.T = null;
            this.M = 0L;
            this.F = false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f106017p, "CLOSE_LIVE " + this + " ,postLikeWork:" + this.F, null);
            return;
        }
        if (iOrdinal == 32) {
            u1(bundle != null ? bundle.getInt("PARAM_LIVE_LIKE_CONFETTI_X") : 100, bundle != null ? bundle.getInt("PARAM_LIVE_LIKE_CONFETTI_Y") : 100, bundle != null ? bundle.getBoolean("PARAM_LIVE_LIKE_CONFETTI_FROM_SCREEN") : false);
            this.E = true;
            if (this.S) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                p0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trigger", 1);
                yc2.p0.Ma(p0Var, yc2.q3.f434353g, null, 0L, jSONObject.toString(), null, null, null, null, 244, null);
                p0Var.f434227v++;
            }
            this.V.removeMessages(this.B);
            this.V.sendEmptyMessageDelayed(this.B, 1000L);
            return;
        }
        if (iOrdinal == 123) {
            if (!((zd2.v0) P0(zd2.v0.class)).C || ah0.v.y(((zd2.v0) P0(zd2.v0.class)).f444195p, 512)) {
                K0(8);
                return;
            }
            K0(0);
            long j16 = ((zd2.v0) S0().a(zd2.v0.class)).f444253y1;
            if (j16 <= 0 || this.E) {
                return;
            }
            this.V.sendMessageDelayed(this.V.obtainMessage(this.C, Long.valueOf(j16)), 300L);
            return;
        }
        if (iOrdinal == 130) {
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR") : false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f106017p, "FINDER_LIVE_CLEAR_SCREEN isClear=" + z16, null);
            ConfettiSurfaceRenderView confettiSurfaceRenderView = this.f106022u;
            if (confettiSurfaceRenderView != null) {
                Boolean boolValueOf = Boolean.valueOf(z16);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(confettiSurfaceRenderView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(confettiSurfaceRenderView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                confettiSurfaceRenderView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(confettiSurfaceRenderView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(confettiSurfaceRenderView, "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ?? r16 = (View) ah0.v.D(boolValueOf, confettiSurfaceRenderView);
                if (r16 == 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(confettiSurfaceRenderView, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(Integer.valueOf(iIntValue2));
                    Collections.reverse(arrayList4);
                    ie0.a.d(confettiSurfaceRenderView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    confettiSurfaceRenderView.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(confettiSurfaceRenderView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveLikeConfettiPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ie0.a.f(confettiSurfaceRenderView, "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    confettiSurfaceRenderView = r16;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 151) {
            this.S = true;
            this.V.removeMessages(this.D);
            this.V.sendEmptyMessageDelayed(this.D, 10000L);
            return;
        }
        if (iOrdinal == 154) {
            if (bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_HEAD_URL")) == null) {
                string = "";
            }
            int i16 = bundle != null ? bundle.getInt("PARAM_LIVE_LIKE_CONFETTI_X") : 100;
            int i17 = bundle != null ? bundle.getInt("PARAM_LIVE_LIKE_CONFETTI_Y") : 100;
            this.L.add(0, string);
            t1(i16, i17);
            return;
        }
        if (iOrdinal == 179) {
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (v0Var != null && v0Var.V()) {
                z = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f106017p, "FINDER_LIVE_JOIN_LIVE_SUCCESS inLinkMic=" + z, null);
            w1(z);
            return;
        }
        if (iOrdinal == 183) {
            boolean zY = ah0.v.y(((zd2.v0) P0(zd2.v0.class)).W1, 524288);
            boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f106017p, "FINDER_LIVE_MODE_SWITCH isLivePaused=" + zY + " isAudioMode=" + z17, null);
            w1(zY || z17);
            return;
        }
        if (iOrdinal == 198) {
            if ((bundle == null || bundle.getBoolean("PARAM_FINDER_LIVE_LIKE_ENABLE", true)) ? false : true) {
                K0(8);
                return;
            } else {
                K0(0);
                return;
            }
        }
        if (iOrdinal == 191) {
            w1(true);
        } else {
            if (iOrdinal != 192) {
                return;
            }
            w1(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f106026y.clear();
        this.f106027z.clear();
        this.A = 0;
        this.R = true;
        ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.U).getValue()).d();
        this.T = null;
        this.M = 0L;
        this.F = false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f106017p, "unMount " + this + " ,postLikeWork:" + this.F, null);
        this.V.removeMessages(this.C);
        this.V.removeMessages(this.B);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void b1(boolean z16) {
        if (z16) {
            return;
        }
        this.f3734d.post(new wu(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return v0() ? !((zd2.g0) P0(zd2.g0.class)).G3() : ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1(int i16, int i17) {
        ArrayList arrayList = this.L;
        arrayList.size();
        if (!arrayList.isEmpty()) {
            Object objRemove = arrayList.remove(0);
            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
            String str = (String) objRemove;
            if (str.length() > 0) {
                boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(str, nt0.w1.s());
                int i18 = this.H;
                ViewGroup viewGroup = this.f3734d;
                int i19 = this.f106016J;
                if (zD0) {
                    float f16 = i16;
                    PointF pointF = new PointF(f16, i17);
                    PointF pointF2 = new PointF(f16, i19);
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, str);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i18, i18);
                    marginLayoutParams.setMarginStart(i16);
                    marginLayoutParams.topMargin = i17;
                    imageView.setLayoutParams(marginLayoutParams);
                    v1().addView(imageView);
                    imageView.setAlpha(0.0f);
                    imageView.post(new uu(imageView, this, pointF, pointF2));
                    return;
                }
                float f17 = i16;
                float f18 = i17;
                PointF pointF3 = new PointF(f17, f18);
                float f19 = i19;
                PointF pointF4 = new PointF(f17, f19);
                PointF pointF5 = new PointF(f17, f18 - ((f18 - f19) * 0.3f));
                PointF pointF6 = new PointF(i16 - z1(this.I), f19);
                float f26 = pointF5.x;
                float f27 = pointF5.y - pointF6.y;
                if (f27 < 1.0f) {
                    f27 = 1.0f;
                }
                int iZ1 = z1((int) (f27 / 2));
                float f28 = pointF6.y;
                float f29 = f28 + ((pointF5.y - f28) * 0.25f) + iZ1;
                float f36 = com.tencent.mm.ui.nk.b(viewGroup.getContext()).x - i18;
                if (f26 > f36) {
                    f26 = f36;
                }
                PointF pointF7 = new PointF(f26, f29);
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.a().b(new oe2.w(str, null, 2, null), p1Var.h(oe2.o1.f319029h));
                ru ruVar = new ru(this, str, i16, i17, pointF3, pointF4, pointF5, pointF7, pointF6);
                cVarB.getClass();
                cVarB.f247285d = ruVar;
                cVarB.f();
            }
        }
    }

    public final void u1(int i16, int i17, boolean z16) {
        hy0.a bVar;
        boolean zY = ah0.v.y(((zd2.v0) P0(zd2.v0.class)).W1, 524288);
        ei0.v0 v0Var = qb2.nc.f334685c;
        boolean z17 = false;
        boolean z18 = (zY || (v0Var != null && v0Var.V()) || ((zd2.v0) P0(zd2.v0.class)).Y3()) ? false : true;
        if (this.f106022u != null && z18) {
            z17 = true;
        }
        if (((FrameLayout) ((oh5.n) this.f106020s).getValue()) == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f106017p, "emitLikeConfetti confettiRoot is null", null);
            return;
        }
        fy0.k kVar = new fy0.k(i16, i17);
        ju juVar = new ju(A1(), z16);
        md2.a aVar = this.f106023v;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (z17) {
            FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f106020s).getValue();
            kotlin.jvm.internal.o.f(frameLayout, "<get-confettiRoot>(...)");
            bVar = new hy0.c(frameLayout);
        } else {
            bVar = new hy0.b((FrameLayout) ((oh5.n) this.f106020s).getValue());
        }
        fy0.j jVarA = aVar.a(context, juVar, kVar, bVar);
        jVarA.d();
        if (!z17) {
            jVarA.f();
            return;
        }
        ConfettiSurfaceRenderView confettiSurfaceRenderView = this.f106022u;
        if (confettiSurfaceRenderView == null || !confettiSurfaceRenderView.f68179d) {
            return;
        }
        if (confettiSurfaceRenderView.getVisibility() != 0) {
            fy0.e eVar = confettiSurfaceRenderView.f68182g;
            if (eVar != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 3;
                eVar.sendMessage(messageObtain);
                return;
            }
            return;
        }
        fy0.e eVar2 = confettiSurfaceRenderView.f68182g;
        if (eVar2 != null) {
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 2;
            messageObtain2.obj = jVarA;
            eVar2.sendMessage(messageObtain2);
        }
    }

    public final RelativeLayout v1() {
        return (RelativeLayout) ((oh5.n) this.f106021t).getValue();
    }

    public final void w1(boolean z16) {
        if (com.tencent.mm.plugin.appbrand.utils.s4.a()) {
            y1(z16);
        } else {
            ah0.v.V(new mu(this, z16));
        }
    }

    public final void x1() {
        int i16;
        int iA;
        ViewGroup viewGroup = this.f3734d;
        try {
            int[] iArr = {0, 0};
            Object parent = viewGroup.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            View viewFindViewById = ((View) parent).findViewById(R.id.fpi);
            if (viewFindViewById == null || ((zd2.v0) P0(zd2.v0.class)).Q) {
                Object parent2 = viewGroup.getParent();
                kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.View");
                viewFindViewById = ((View) parent2).findViewById(R.id.ejv);
            }
            if (viewFindViewById != null) {
                if (!(viewFindViewById.getWidth() > 0)) {
                    viewFindViewById = null;
                }
                if (viewFindViewById != null) {
                    viewFindViewById.getLocationOnScreen(iArr);
                    int width = (iArr[0] + ((int) ((viewFindViewById.getWidth() * viewFindViewById.getScaleX()) / 2))) - (xi0.i.f423960a / 2);
                    if (md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q) {
                        i16 = iArr[1];
                        iA = com.tencent.mm.ui.lk.a(viewGroup.getContext(), 64);
                    } else {
                        i16 = iArr[1];
                        iA = com.tencent.mm.ui.lk.a(viewGroup.getContext(), 40);
                    }
                    int i17 = i16 - iA;
                    int[] iArr2 = this.N;
                    iArr2[0] = width;
                    iArr2[1] = i17;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f106017p, e16, "FinderLiveLikeConfettiPlugin LIKE_FROM_OTHER", new Object[0]);
            FinderExceptionDetectStruct finderExceptionDetectStruct = new FinderExceptionDetectStruct();
            finderExceptionDetectStruct.f53885d = finderExceptionDetectStruct.b("InnerVersion", "2", true);
            finderExceptionDetectStruct.f53886e = 10004L;
            finderExceptionDetectStruct.k();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.R = false;
        LiveMutableData liveMutableData = ((h62.h) P0(h62.h.class)).f259271f;
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new vu(this));
    }

    public final void y1(boolean z16) {
        ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).getClass();
        boolean z17 = false;
        boolean z18 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420489k6).getValue()).p()).intValue() == 1;
        boolean zQ9 = ((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).q9();
        boolean zA1 = md2.k4.f304092a.A1();
        boolean zP3 = ((zd2.x0) P0(zd2.x0.class)).P3();
        ei0.v0 v0Var = qb2.nc.f334685c;
        boolean z19 = v0Var != null && v0Var.V();
        String str = this.f106017p;
        ViewGroup viewGroup = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "enableSurfaceMode abTestEnable=" + z18 + " isAnchorLive=" + zA1 + " isDeviceSupport=" + zQ9 + " isVideoRoomLive=" + zP3 + " inLinkMic=" + z19, null);
        if (z18 && zQ9 && !zA1 && zP3 && !z19) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "initRenderViewInner surfaceMode=" + z17 + " specialScene=" + z16, null);
        if (!z17 || z16) {
            ConfettiSurfaceRenderView confettiSurfaceRenderView = this.f106022u;
            if (confettiSurfaceRenderView != null) {
                com.tencent.mm.ui.wj.c(confettiSurfaceRenderView);
            }
            this.f106022u = null;
            return;
        }
        if (this.f106022u != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "confettiSurfaceRenderRoot already init", null);
            return;
        }
        View viewFindViewById = R0().findViewById(R.id.rev);
        if (viewFindViewById == null) {
            try {
                View viewInflate = ((ViewStub) R0().findViewById(R.id.reu)).inflate();
                if (viewInflate instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewInflate;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "inflateStubAndFindView fail " + e16, null);
            }
            viewFindViewById = viewGroup;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            ConfettiSurfaceRenderView confettiSurfaceRenderView2 = new ConfettiSurfaceRenderView(((FrameLayout) ((oh5.n) this.f106020s).getValue()).getContext());
            viewGroup2.addView(confettiSurfaceRenderView2, layoutParams);
            this.f106022u = confettiSurfaceRenderView2;
        }
    }

    public final int z1(int i16) {
        if (i16 > 0) {
            return hi5.e.f262034d.e(0, i16);
        }
        String str = this.f106017p;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[nextInt] param:" + i16 + " is not positive,stack:", null);
        com.tencent.mm.sdk.platformtools.m2.o(str, "nextInt", new Object[0]);
        return 0;
    }
}
