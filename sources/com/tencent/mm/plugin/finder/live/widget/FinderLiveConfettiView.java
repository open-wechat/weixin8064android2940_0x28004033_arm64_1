package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B!\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u0017\u0010\u001bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0001H\u0016R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveConfettiView;", "Landroid/widget/FrameLayout;", "Lpp2/z6;", "", "alpha", "Loh5/f0;", "setIconAlpha", "scale", "setScale", "", "ms", "setInterval", "getView", "Lcom/tencent/mm/sdk/platformtools/e4;", "u", "Loh5/g;", "getTimeHandler", "()Lcom/tencent/mm/sdk/platformtools/e4;", "timeHandler", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveConfettiView extends FrameLayout implements pp2.z6 {

    /* renamed from: d, reason: collision with root package name */
    public final String f111109d;

    /* renamed from: e, reason: collision with root package name */
    public final List f111110e;

    /* renamed from: f, reason: collision with root package name */
    public final List f111111f;

    /* renamed from: g, reason: collision with root package name */
    public final List f111112g;

    /* renamed from: h, reason: collision with root package name */
    public final md2.a f111113h;

    /* renamed from: i, reason: collision with root package name */
    public int f111114i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f111115m;

    /* renamed from: n, reason: collision with root package name */
    public long f111116n;

    /* renamed from: o, reason: collision with root package name */
    public long f111117o;

    /* renamed from: p, reason: collision with root package name */
    public int f111118p;

    /* renamed from: q, reason: collision with root package name */
    public int f111119q;

    /* renamed from: r, reason: collision with root package name */
    public float f111120r;

    /* renamed from: s, reason: collision with root package name */
    public float f111121s;

    /* renamed from: t, reason: collision with root package name */
    public long f111122t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final oh5.g timeHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveConfettiView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111109d = "FinderLiveConfettiView";
        this.f111110e = Collections.synchronizedList(new ArrayList());
        this.f111111f = Collections.synchronizedList(new ArrayList());
        this.f111112g = Collections.synchronizedList(new ArrayList());
        this.f111113h = new md2.a();
        this.f111115m = true;
        md2.k4 k4Var = md2.k4.f304092a;
        this.f111117o = 500L;
        this.f111120r = 1.0f;
        this.f111121s = 1.0f;
        this.timeHandler = oh5.h.a(new lc(this));
    }

    public static final void a(FinderLiveConfettiView finderLiveConfettiView) {
        Bitmap bitmap;
        fy0.k kVar = new fy0.k(finderLiveConfettiView.f111118p, finderLiveConfettiView.f111119q);
        int i16 = 0;
        try {
            List confettiBitmaps = finderLiveConfettiView.f111110e;
            kotlin.jvm.internal.o.f(confettiBitmaps, "confettiBitmaps");
            int size = finderLiveConfettiView.f111110e.size();
            bitmap = (Bitmap) ph5.n0.Y(confettiBitmaps, size <= 0 ? 0 : hi5.e.f262034d.e(0, size));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveConfettiView.f111109d, "[rollNextBitmap] e: " + e16.getMessage(), null);
            bitmap = null;
        }
        if (finderLiveConfettiView.f111111f.size() > 0 && finderLiveConfettiView.f111114i > 0) {
            List customConfettiBitmaps = finderLiveConfettiView.f111111f;
            kotlin.jvm.internal.o.f(customConfettiBitmaps, "customConfettiBitmaps");
            synchronized (customConfettiBitmaps) {
                List customConfettiRate = finderLiveConfettiView.f111112g;
                kotlin.jvm.internal.o.f(customConfettiRate, "customConfettiRate");
                Iterator it = customConfettiRate.iterator();
                if (!it.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it.next();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    int iIntValue = ((Integer) next).intValue();
                    kotlin.jvm.internal.o.d(num);
                    next = Integer.valueOf(iIntValue + num.intValue());
                }
                Integer num2 = (Integer) next;
                kotlin.jvm.internal.o.d(num2);
                int iIntValue2 = (num2.intValue() < 100 ? 100 : num2).intValue();
                int iE = iIntValue2 <= 0 ? 0 : hi5.e.f262034d.e(0, iIntValue2);
                if (iE <= num2.intValue()) {
                    List customConfettiRate2 = finderLiveConfettiView.f111112g;
                    kotlin.jvm.internal.o.f(customConfettiRate2, "customConfettiRate");
                    Iterator it5 = customConfettiRate2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next2 = it5.next();
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        Integer num3 = (Integer) next2;
                        kotlin.jvm.internal.o.d(num3);
                        if (iE <= num3.intValue()) {
                            List customConfettiBitmaps2 = finderLiveConfettiView.f111111f;
                            kotlin.jvm.internal.o.f(customConfettiBitmaps2, "customConfettiBitmaps");
                            Bitmap bitmap2 = (Bitmap) ph5.n0.Y(customConfettiBitmaps2, i16);
                            if (bitmap2 != null) {
                                bitmap = bitmap2;
                            }
                        } else {
                            iE -= num3.intValue();
                            i16 = i17;
                        }
                    }
                }
            }
        }
        if (bitmap != null) {
            jc jcVar = new jc(bitmap, finderLiveConfettiView);
            md2.a aVar = finderLiveConfettiView.f111113h;
            Context context = finderLiveConfettiView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fy0.j jVarA = aVar.a(context, jcVar, kVar, new hy0.b(finderLiveConfettiView));
            jVarA.d();
            jVarA.f();
        }
    }

    private final com.tencent.mm.sdk.platformtools.e4 getTimeHandler() {
        return (com.tencent.mm.sdk.platformtools.e4) this.timeHandler.getValue();
    }

    public void b(ArrayList bitmaps, ArrayList rates) {
        kotlin.jvm.internal.o.g(bitmaps, "bitmaps");
        kotlin.jvm.internal.o.g(rates, "rates");
        this.f111111f.addAll(bitmaps);
        this.f111112g.addAll(rates);
        Iterator it = rates.iterator();
        while (it.hasNext()) {
            this.f111114i += ((Number) it.next()).intValue();
        }
    }

    public void c(ArrayList bitmaps) {
        kotlin.jvm.internal.o.g(bitmaps, "bitmaps");
        List list = this.f111110e;
        list.clear();
        Iterator it = bitmaps.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int i16 = xi0.i.f423960a;
            int i17 = (int) (xi0.i.f423960a * this.f111120r);
            Resources resources = getContext().getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveConfettiView", "addDefaultBitmap", "(Ljava/util/ArrayList;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/widget/FinderLiveConfettiView", "addDefaultBitmap", "(Ljava/util/ArrayList;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            list.add(Bitmap.createScaledBitmap(bitmapDecodeResource, i17, i17, true));
        }
    }

    public void d() {
        getTimeHandler().d();
        com.tencent.mm.sdk.platformtools.e4 timeHandler = getTimeHandler();
        long j16 = this.f111117o;
        timeHandler.c(j16, j16);
        this.f111122t = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j(this.f111109d, "[start]  time = " + this.f111122t, null);
    }

    public void e() {
        getTimeHandler().d();
        this.f111110e.clear();
        this.f111111f.clear();
        this.f111112g.clear();
        this.f111114i = 0;
        com.tencent.mm.sdk.platformtools.m2.j(this.f111109d, "[stopAndDestroy]  startTime = " + this.f111122t, null);
    }

    @Override // pp2.z6
    public FrameLayout getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    public void setIconAlpha(float f16) {
        this.f111121s = f16;
    }

    @Override // pp2.z6
    public void setInterval(long j16) {
        this.f111117o = j16;
    }

    @Override // pp2.z6
    public void setScale(float f16) {
        this.f111120r = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveConfettiView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111109d = "FinderLiveConfettiView";
        this.f111110e = Collections.synchronizedList(new ArrayList());
        this.f111111f = Collections.synchronizedList(new ArrayList());
        this.f111112g = Collections.synchronizedList(new ArrayList());
        this.f111113h = new md2.a();
        this.f111115m = true;
        md2.k4 k4Var = md2.k4.f304092a;
        this.f111117o = 500L;
        this.f111120r = 1.0f;
        this.f111121s = 1.0f;
        this.timeHandler = oh5.h.a(new lc(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveConfettiView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111109d = "FinderLiveConfettiView";
        this.f111110e = Collections.synchronizedList(new ArrayList());
        this.f111111f = Collections.synchronizedList(new ArrayList());
        this.f111112g = Collections.synchronizedList(new ArrayList());
        this.f111113h = new md2.a();
        this.f111115m = true;
        md2.k4 k4Var = md2.k4.f304092a;
        this.f111117o = 500L;
        this.f111120r = 1.0f;
        this.f111121s = 1.0f;
        this.timeHandler = oh5.h.a(new lc(this));
    }
}
