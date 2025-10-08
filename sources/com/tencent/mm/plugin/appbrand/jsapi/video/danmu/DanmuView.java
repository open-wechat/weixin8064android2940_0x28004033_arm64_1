package com.tencent.mm.plugin.appbrand.jsapi.video.danmu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import c71.u;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import k71.a;
import k71.c;
import k71.g;
import k71.h;

/* loaded from: classes12.dex */
public class DanmuView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Context f78662d;

    /* renamed from: e, reason: collision with root package name */
    public int f78663e;

    /* renamed from: f, reason: collision with root package name */
    public int f78664f;

    /* renamed from: g, reason: collision with root package name */
    public int f78665g;

    /* renamed from: h, reason: collision with root package name */
    public float f78666h;

    /* renamed from: i, reason: collision with root package name */
    public float f78667i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f78668m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f78669n;

    /* renamed from: o, reason: collision with root package name */
    public g f78670o;

    /* renamed from: p, reason: collision with root package name */
    public HashMap f78671p;

    /* renamed from: q, reason: collision with root package name */
    public final Deque f78672q;

    /* renamed from: r, reason: collision with root package name */
    public final List f78673r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f78674s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f78675t;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f78676u;

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f78677v;

    /* renamed from: w, reason: collision with root package name */
    public Paint f78678w;

    /* renamed from: x, reason: collision with root package name */
    public long f78679x;

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f78680y;

    public DanmuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        this.f78671p = new HashMap(this.f78663e);
        for (int i16 = 0; i16 < this.f78663e; i16++) {
            this.f78671p.put(Integer.valueOf(i16), new ArrayList(this.f78665g));
        }
        e();
    }

    public final void b() {
        HashMap map = this.f78671p;
        if (map != null && !map.isEmpty()) {
            this.f78671p.clear();
        }
        synchronized (this.f78672q) {
            if (!this.f78672q.isEmpty()) {
                ((LinkedList) this.f78672q).clear();
            }
        }
    }

    public final int c(h hVar) {
        int i16 = 0;
        while (true) {
            try {
                int i17 = this.f78663e;
                if (i16 >= i17) {
                    return -1;
                }
                int i18 = (i16 + 0) % i17;
                ArrayList arrayList = (ArrayList) this.f78671p.get(Integer.valueOf(i18));
                if (arrayList.size() == 0) {
                    return i18;
                }
                if (arrayList.size() <= this.f78665g) {
                    if (!((a) hVar).b((h) arrayList.get(arrayList.size() - 1))) {
                        return i18;
                    }
                }
                i16++;
            } catch (Exception e16) {
                m2.s("MicroMsg.DanmuView", "findVacant,Exception:" + e16.getMessage(), null);
                return -1;
            }
        }
    }

    public final double d() {
        this.f78677v.addLast(Long.valueOf(System.nanoTime()));
        double dLongValue = (r0 - ((Long) this.f78677v.getFirst()).longValue()) / 1.0E9d;
        if (this.f78677v.size() > 100) {
            this.f78677v.removeFirst();
        }
        if (dLongValue > 0.0d) {
            return this.f78677v.size() / dLongValue;
        }
        return 0.0d;
    }

    public final void e() {
        this.f78674s = new int[this.f78663e];
        float fB = is4.a.b(this.f78662d, 18) * 2.0f;
        float height = getHeight() * this.f78666h;
        int i16 = 0;
        int i17 = 0;
        while (i17 < this.f78663e) {
            int i18 = i17 + 1;
            this.f78674s[i17] = (int) (((i18 * fB) + height) - ((3.0f * fB) / 4.0f));
            i17 = i18;
        }
        if (this.f78669n) {
            this.f78680y.clear();
            this.f78680y.add(Float.valueOf(height));
            while (i16 < this.f78663e) {
                i16++;
                this.f78680y.add(Float.valueOf((i16 * fB) + height));
            }
        }
    }

    public void f() {
        float f16 = this.f78666h;
        float f17 = this.f78667i;
        if (f16 >= f17) {
            throw new IllegalArgumentException("start_Y_offset must < end_Y_offset");
        }
        if (f16 < 0.0f || f16 >= 1.0f || f17 < 0.0f || f17 > 1.0f) {
            throw new IllegalArgumentException("start_Y_offset and end_Y_offset must between 0 and 1)");
        }
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        a();
    }

    public final void g() {
        if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
            post(new c(this));
        } else {
            this.f78676u = false;
            invalidate();
        }
    }

    public float getYOffset() {
        return this.f78667i - this.f78666h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        LinkedList linkedList;
        int iC;
        LinkedList linkedList2;
        super.onDraw(canvas);
        if (this.f78676u) {
            m2.j("MicroMsg.DanmuView", "inTransition", null);
            return;
        }
        if (this.f78675t != 1) {
            if (this.f78675t == 2) {
                try {
                    canvas.drawColor(0);
                    for (int i16 = 0; i16 < this.f78671p.size(); i16++) {
                        Iterator it = ((ArrayList) this.f78671p.get(Integer.valueOf(i16))).iterator();
                        while (it.hasNext()) {
                            ((a) ((h) it.next())).a(canvas, true);
                        }
                    }
                    if (this.f78668m && this.f78677v != null) {
                        canvas.drawText("FPS:" + ((int) d()), 5.0f, 20.0f, this.f78678w);
                    }
                    if (this.f78669n && (linkedList2 = this.f78680y) != null) {
                        Iterator it5 = linkedList2.iterator();
                        while (it5.hasNext()) {
                            float fFloatValue = ((Float) it5.next()).floatValue();
                            canvas.drawLine(0.0f, fFloatValue, getWidth(), fFloatValue, this.f78678w);
                        }
                    }
                } catch (Exception e16) {
                    m2.s("MicroMsg.DanmuView", "STATUS_PAUSE onDraw e=%s", e16);
                }
                invalidate();
                return;
            }
            return;
        }
        try {
            canvas.drawColor(0);
            for (int i17 = 0; i17 < this.f78671p.size(); i17++) {
                Iterator it6 = ((ArrayList) this.f78671p.get(Integer.valueOf(i17))).iterator();
                while (it6.hasNext()) {
                    h hVar = (h) it6.next();
                    a aVar = (a) hVar;
                    int i18 = aVar.f286713b;
                    if (i18 < 0 && Math.abs(i18) > aVar.f286716e) {
                        it6.remove();
                    } else {
                        ((a) hVar).a(canvas, false);
                    }
                }
            }
            if (System.currentTimeMillis() - this.f78679x > this.f78664f) {
                this.f78679x = System.currentTimeMillis();
                synchronized (this.f78672q) {
                    if (((LinkedList) this.f78672q).size() > 0) {
                        h hVar2 = (h) ((LinkedList) this.f78672q).getFirst();
                        int currPosSec = ((u) this.f78670o).f19973a.f78612f.getCurrPosSec();
                        while (hVar2 != null) {
                            if (!(currPosSec - ((a) hVar2).f286719h > 10)) {
                                break;
                            }
                            ((LinkedList) this.f78672q).pollFirst();
                            hVar2 = (h) ((LinkedList) this.f78672q).getFirst();
                        }
                        if (hVar2 != null) {
                            int i19 = ((a) hVar2).f286719h;
                            if ((currPosSec >= i19 && currPosSec - i19 <= 10) && (iC = c(hVar2)) >= 0) {
                                int width = canvas.getWidth() - 2;
                                int i26 = this.f78674s[iC];
                                a aVar2 = (a) hVar2;
                                aVar2.f286713b = width;
                                aVar2.f286714c = i26;
                                ((a) hVar2).a(canvas, false);
                                ((ArrayList) this.f78671p.get(Integer.valueOf(iC))).add(hVar2);
                                ((LinkedList) this.f78672q).pollFirst();
                            }
                        }
                    }
                }
            }
            if (this.f78668m && this.f78677v != null) {
                canvas.drawText("FPS:" + ((int) d()), 5.0f, 20.0f, this.f78678w);
            }
            if (this.f78669n && (linkedList = this.f78680y) != null) {
                Iterator it7 = linkedList.iterator();
                while (it7.hasNext()) {
                    float fFloatValue2 = ((Float) it7.next()).floatValue();
                    canvas.drawLine(0.0f, fFloatValue2, getWidth(), fFloatValue2, this.f78678w);
                }
            }
        } catch (Exception e17) {
            m2.s("MicroMsg.DanmuView", "STATUS_RUNNING onDraw e=%s", e17);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        e();
    }

    public void setDanmuViewCallBack(g gVar) {
        this.f78670o = gVar;
    }

    public void setMaxRow(int i16) {
        this.f78663e = i16;
        HashMap map = this.f78671p;
        if (map != null) {
            synchronized (map) {
                for (int i17 = 0; i17 < this.f78671p.size(); i17++) {
                    ArrayList arrayList = (ArrayList) this.f78671p.get(Integer.valueOf(i17));
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
            }
        }
        a();
    }

    public void setMaxRunningPerRow(int i16) {
        this.f78665g = i16;
    }

    public void setPickItemInterval(int i16) {
        this.f78664f = i16;
    }

    public void setShowFps(boolean z16) {
        this.f78668m = z16;
        if (z16) {
            if (this.f78678w == null || this.f78677v == null) {
                TextPaint textPaint = new TextPaint(1);
                this.f78678w = textPaint;
                textPaint.setColor(-256);
                this.f78678w.setTextSize(20.0f);
                this.f78677v = new LinkedList();
            }
        }
    }

    public void setShowLines(boolean z16) {
        this.f78669n = z16;
        if (z16 && this.f78680y == null) {
            this.f78680y = new LinkedList();
        }
    }

    public DanmuView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78663e = 5;
        this.f78664f = 500;
        this.f78665g = 10;
        this.f78666h = 0.0f;
        this.f78667i = 0.6f;
        this.f78668m = false;
        this.f78669n = false;
        this.f78672q = new LinkedList();
        this.f78673r = new LinkedList();
        this.f78675t = 3;
        this.f78679x = 0L;
        this.f78662d = context;
    }
}
