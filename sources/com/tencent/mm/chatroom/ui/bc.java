package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.core.provider.TypeModifier;
import com.tencent.mm.accessibility.uitl.AccUtil;
import java.security.InvalidParameterException;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class bc extends View {

    /* renamed from: l1, reason: collision with root package name */
    public static int f61132l1;

    /* renamed from: p0, reason: collision with root package name */
    public static int f61133p0;

    /* renamed from: p1, reason: collision with root package name */
    public static int f61134p1;

    /* renamed from: x0, reason: collision with root package name */
    public static int f61135x0;

    /* renamed from: y0, reason: collision with root package name */
    public static int f61136y0;
    public final int A;
    public int B;
    public int C;
    public int D;
    public final Boolean E;
    public int F;
    public final int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final Time f61137J;
    public final Calendar K;
    public final Calendar L;
    public final Boolean M;
    public final Context N;
    public int P;
    public final DateFormatSymbols Q;
    public yb R;
    public final ac S;
    public Collection T;
    public int U;
    public int V;
    public final Map W;

    /* renamed from: d, reason: collision with root package name */
    public final int f61138d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f61139e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f61140f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f61141g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f61142h;

    /* renamed from: i, reason: collision with root package name */
    public Paint f61143i;

    /* renamed from: m, reason: collision with root package name */
    public final int f61144m;

    /* renamed from: n, reason: collision with root package name */
    public final int f61145n;

    /* renamed from: o, reason: collision with root package name */
    public final int f61146o;

    /* renamed from: p, reason: collision with root package name */
    public final int f61147p;

    /* renamed from: q, reason: collision with root package name */
    public final StringBuilder f61148q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f61149r;

    /* renamed from: s, reason: collision with root package name */
    public int f61150s;

    /* renamed from: t, reason: collision with root package name */
    public int f61151t;

    /* renamed from: u, reason: collision with root package name */
    public int f61152u;

    /* renamed from: v, reason: collision with root package name */
    public int f61153v;

    /* renamed from: w, reason: collision with root package name */
    public int f61154w;

    /* renamed from: x, reason: collision with root package name */
    public int f61155x;

    /* renamed from: y, reason: collision with root package name */
    public int f61156y;

    /* renamed from: z, reason: collision with root package name */
    public int f61157z;

    public bc(Context context, TypedArray typedArray) {
        super(context);
        this.f61138d = 80;
        this.f61149r = false;
        this.f61150s = -1;
        this.f61151t = -1;
        this.f61152u = -1;
        this.f61153v = -1;
        this.f61154w = -1;
        this.f61155x = -1;
        this.f61156y = -1;
        this.f61157z = 1;
        this.A = 7;
        this.B = 7;
        this.C = 0;
        this.F = 32;
        this.G = 0;
        this.P = 6;
        this.Q = new DateFormatSymbols();
        this.S = new ac(this);
        this.T = new ArrayList();
        this.U = Integer.MIN_VALUE;
        this.V = Integer.MIN_VALUE;
        this.W = new HashMap();
        this.N = context;
        Resources resources = context.getResources();
        this.L = Calendar.getInstance();
        this.K = Calendar.getInstance();
        Time time = new Time(Time.getCurrentTimezone());
        this.f61137J = time;
        time.setToNow();
        typedArray.getColor(2, resources.getColor(R.color.a0_));
        typedArray.getColor(5, resources.getColor(R.color.a0_));
        typedArray.getColor(3, resources.getColor(R.color.a0_));
        int color = typedArray.getColor(3, resources.getColor(R.color.a0a));
        this.f61144m = typedArray.getColor(6, resources.getColor(R.color.a0_));
        this.f61145n = typedArray.getColor(7, resources.getColor(R.color.a0_));
        this.f61146o = typedArray.getColor(4, resources.getColor(R.color.f36216y3));
        int color2 = typedArray.getColor(8, resources.getColor(R.color.a3z));
        this.f61147p = color2;
        int color3 = typedArray.getColor(9, resources.getColor(R.color.f36322a40));
        this.E = Boolean.valueOf(typedArray.getBoolean(11, false));
        this.f61148q = new StringBuilder(50);
        f61135x0 = typedArray.getDimensionPixelSize(18, resources.getDimensionPixelSize(R.dimen.abv));
        f61134p1 = typedArray.getDimensionPixelSize(20, resources.getDimensionPixelSize(R.dimen.abx));
        f61136y0 = typedArray.getDimensionPixelSize(19, resources.getDimensionPixelSize(R.dimen.abw));
        f61132l1 = typedArray.getDimensionPixelOffset(14, resources.getDimensionPixelOffset(R.dimen.a2_));
        f61133p0 = typedArray.getDimensionPixelSize(17, resources.getDimensionPixelOffset(R.dimen.a9m));
        this.F = (typedArray.getDimensionPixelSize(0, resources.getDimensionPixelOffset(R.dimen.f36978q5)) - f61132l1) / 6;
        this.G = typedArray.getDimensionPixelSize(1, resources.getDimensionPixelOffset(R.dimen.f37019rb));
        this.M = Boolean.valueOf(typedArray.getBoolean(12, true));
        Paint paint = new Paint();
        this.f61142h = paint;
        paint.setAntiAlias(true);
        this.f61142h.setTextSize(f61134p1);
        this.f61142h.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        this.f61142h.setColor(color);
        this.f61142h.setTextAlign(Paint.Align.LEFT);
        this.f61142h.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f61141g = paint2;
        paint2.setFakeBoldText(true);
        this.f61141g.setAntiAlias(true);
        this.f61141g.setColor(color3);
        this.f61141g.setTextAlign(Paint.Align.CENTER);
        this.f61141g.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f61143i = paint3;
        paint3.setFakeBoldText(true);
        this.f61143i.setAntiAlias(true);
        this.f61143i.setColor(color2);
        this.f61143i.setTextAlign(Paint.Align.CENTER);
        this.f61143i.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.f61139e = paint4;
        paint4.setAntiAlias(true);
        this.f61139e.setTextSize(f61136y0);
        this.f61139e.setColor(color);
        this.f61139e.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        this.f61139e.setStyle(Paint.Style.FILL);
        this.f61139e.setTextAlign(Paint.Align.CENTER);
        this.f61139e.setFakeBoldText(true);
        Paint paint5 = new Paint();
        this.f61140f = paint5;
        paint5.setAntiAlias(true);
        this.f61140f.setTextSize(f61135x0);
        this.f61140f.setStyle(Paint.Style.FILL);
        this.f61140f.setTextAlign(Paint.Align.CENTER);
        this.f61140f.setFakeBoldText(false);
        setAccessibilityDelegate(new zb(this));
    }

    public static void a(bc bcVar) {
        int i16 = bcVar.H;
        int i17 = bcVar.f61138d;
        int i18 = ((i16 - (i17 * 2)) / (bcVar.A * 2)) + i17;
        int i19 = f61134p1;
        int i26 = i18 - (i19 / 2);
        int i27 = ((f61132l1 - i19) / 2) + i19;
        Rect rect = new Rect();
        StringBuilder sb6 = new StringBuilder(bcVar.getMonthAndYearString().toLowerCase());
        sb6.setCharAt(0, Character.toUpperCase(sb6.charAt(0)));
        bcVar.f61142h.getTextBounds(sb6.toString(), 0, sb6.length(), rect);
        rect.set(rect.left - 20, rect.top - 20, rect.right + 20, rect.bottom + 20);
        rect.offset(i26, i27);
        ((HashMap) bcVar.W).put(0, new Pair(null, rect));
    }

    public static AccessibilityNodeInfo b(bc bcVar, int i16) {
        bcVar.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        h4.l lVar = new h4.l(accessibilityNodeInfoObtain);
        HashMap map = (HashMap) bcVar.W;
        if (!map.isEmpty()) {
            int[] iArr = new int[2];
            bcVar.getLocationOnScreen(iArr);
            if (i16 == -1) {
                WeakHashMap weakHashMap = g4.o1.f235921a;
                Object objF = g4.x0.f(bcVar);
                if (objF instanceof View) {
                    lVar.f258880b = -1;
                    accessibilityNodeInfoObtain.setParent((View) objF);
                }
                bcVar.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                lVar.f258881c = i16;
                accessibilityNodeInfoObtain.setSource(bcVar, i16);
                lVar.n("com.tencent.mm.chatroom.ui.SimpleMonthView");
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    lVar.f258879a.addChild(bcVar, ((Integer) it.next()).intValue());
                }
                return accessibilityNodeInfoObtain;
            }
            if (i16 == 0) {
                if (map.get(Integer.valueOf(i16)) == null) {
                    return accessibilityNodeInfoObtain;
                }
                lVar.f258880b = -1;
                accessibilityNodeInfoObtain.setParent(bcVar, -1);
                Rect rect = new Rect((Rect) ((Pair) map.get(Integer.valueOf(i16))).second);
                rect.offset(iArr[0], iArr[1]);
                lVar.l(rect);
                lVar.f258881c = i16;
                accessibilityNodeInfoObtain.setSource(bcVar, i16);
                lVar.n("android.view.View");
                accessibilityNodeInfoObtain.setPackageName(bcVar.getContext().getPackageName());
                lVar.p(bcVar.getMonthAndYearString());
                lVar.s(true);
                lVar.r(true);
                lVar.q(true);
                accessibilityNodeInfoObtain.setVisibleToUser(true);
                accessibilityNodeInfoObtain.setClickable(false);
                accessibilityNodeInfoObtain.setLongClickable(false);
                lVar.m(false);
                if (bcVar.U == 0) {
                    lVar.i(true);
                } else {
                    lVar.i(false);
                }
                lVar.b(h4.f.f258863h);
                lVar.b(h4.f.f258866k);
                lVar.b(h4.f.f258865j);
                return accessibilityNodeInfoObtain;
            }
            lVar.f258880b = -1;
            accessibilityNodeInfoObtain.setParent(bcVar, -1);
            if (map.containsKey(Integer.valueOf(i16))) {
                Rect rect2 = new Rect((Rect) ((Pair) map.get(Integer.valueOf(i16))).second);
                rect2.offset(iArr[0], iArr[1]);
                lVar.l(rect2);
                lVar.f258881c = i16;
                accessibilityNodeInfoObtain.setSource(bcVar, i16);
                km.a aVar = (km.a) ((Pair) map.get(Integer.valueOf(i16))).first;
                lVar.n(TypeModifier.BUTTON_CLASS);
                accessibilityNodeInfoObtain.setPackageName(bcVar.getContext().getPackageName());
                lVar.v("" + aVar.f291344b);
                lVar.s(true);
                lVar.r(true);
                lVar.q(true);
                accessibilityNodeInfoObtain.setVisibleToUser(true);
                accessibilityNodeInfoObtain.setClickable(true);
                accessibilityNodeInfoObtain.setLongClickable(false);
                lVar.m(false);
                if (bcVar.U == i16) {
                    lVar.i(true);
                } else {
                    lVar.i(false);
                }
                lVar.b(h4.f.f258862g);
                lVar.b(h4.f.f258863h);
                lVar.b(h4.f.f258866k);
                lVar.b(h4.f.f258865j);
                return accessibilityNodeInfoObtain;
            }
        }
        return null;
    }

    private String getMonthAndYearString() {
        this.f61148q.setLength(0);
        long timeInMillis = this.K.getTimeInMillis();
        return DateUtils.formatDateRange(getContext(), timeInMillis, timeInMillis, 52);
    }

    public final void c(km.a aVar) {
        if (this.R != null) {
            if (!this.M.booleanValue()) {
                int i16 = aVar.f291345c;
                Time time = this.f61137J;
                if (i16 == time.month && aVar.f291346d == time.year && aVar.f291344b < time.monthDay) {
                    return;
                }
            }
            gm.d dVar = (gm.d) this.R;
            if (aVar != null) {
                dVar.v(aVar);
            } else {
                dVar.getClass();
            }
        }
    }

    public final boolean d(int i16, Time time) {
        int i17 = this.I;
        int i18 = time.year;
        return i17 < i18 || (i17 == i18 && this.D < time.month) || (this.D == time.month && i16 < time.monthDay);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iIntValue;
        if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x16 = motionEvent.getX();
                float y16 = motionEvent.getY();
                Iterator it = ((HashMap) this.W).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        iIntValue = Integer.MIN_VALUE;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Rect) ((Pair) entry.getValue()).second).contains((int) x16, (int) y16)) {
                        iIntValue = ((Integer) entry.getKey()).intValue();
                        break;
                    }
                }
                int i16 = this.V;
                if (i16 != iIntValue) {
                    this.V = iIntValue;
                    if (iIntValue != Integer.MIN_VALUE) {
                        e(iIntValue, 128);
                    }
                    e(i16, 256);
                }
                return true;
            }
            if (action == 10) {
                int i17 = this.V;
                if (i17 != Integer.MIN_VALUE && i17 != Integer.MIN_VALUE) {
                    this.V = Integer.MIN_VALUE;
                    e(i17, 256);
                }
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final boolean e(int i16, int i17) {
        if (i16 == Integer.MIN_VALUE) {
            return false;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i17);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(getContext().getPackageName());
        accessibilityEventObtain.setSource(this, i16);
        return getParent().requestSendAccessibilityEvent(this, accessibilityEventObtain);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0352 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r17) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.bc.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(View.MeasureSpec.getSize(i16), (this.F * this.P) + f61132l1 + this.G);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        this.H = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getAction()
            r1 = 1
            if (r0 != r1) goto L7b
            float r0 = r8.getX()
            float r8 = r8.getY()
            int r2 = r7.f61138d
            float r3 = (float) r2
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L75
            int r4 = r7.H
            int r4 = r4 - r2
            float r5 = (float) r4
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L75
            int r5 = com.tencent.mm.chatroom.ui.bc.f61132l1
            float r5 = (float) r5
            int r6 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r6 >= 0) goto L26
            goto L75
        L26:
            float r8 = r8 - r5
            int r8 = (int) r8
            int r5 = r7.F
            int r8 = r8 / r5
            float r0 = r0 - r3
            int r3 = r7.A
            float r5 = (float) r3
            float r0 = r0 * r5
            int r4 = r4 - r2
            float r2 = (float) r4
            float r0 = r0 / r2
            int r0 = (int) r0
            int r2 = r7.C
            int r4 = r7.f61157z
            if (r2 >= r4) goto L3b
            int r2 = r2 + r3
        L3b:
            int r2 = r2 - r4
            int r0 = r0 - r2
            int r0 = r0 + r1
            int r8 = r8 * r3
            int r0 = r0 + r8
            int r8 = r7.D
            r2 = 11
            if (r8 > r2) goto L75
            if (r8 < 0) goto L75
            int r2 = r7.I
            int r8 = vm.a.a(r8, r2)
            if (r8 < r0) goto L75
            if (r0 >= r1) goto L53
            goto L75
        L53:
            km.a r8 = new km.a
            int r2 = r7.I
            int r3 = r7.D
            r8.<init>(r2, r3, r0)
            java.util.Collection r0 = r7.T
            java.util.Iterator r0 = r0.iterator()
        L62:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L75
            java.lang.Object r2 = r0.next()
            km.a r2 = (km.a) r2
            boolean r3 = r2.equals(r8)
            if (r3 == 0) goto L62
            goto L76
        L75:
            r2 = 0
        L76:
            if (r2 == 0) goto L7b
            r7.c(r2)
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.bc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMarkDate(Collection<km.a> collection) {
        if (collection == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SimpleMonthView", "markDateList is null", null);
        } else {
            this.T = collection;
            post(new wb(this, collection));
        }
    }

    public void setMonthParams(HashMap<String, Integer> map) {
        int i16;
        if (!map.containsKey("month") && !map.containsKey("year")) {
            throw new InvalidParameterException("You must specify month and year for this view");
        }
        setTag(map);
        if (map.containsKey("height")) {
            int iIntValue = map.get("height").intValue();
            this.F = iIntValue;
            if (iIntValue < 10) {
                this.F = 10;
            }
        }
        if (map.containsKey("selected_begin_day")) {
            this.f61150s = map.get("selected_begin_day").intValue();
        }
        if (map.containsKey("selected_last_day")) {
            this.f61151t = map.get("selected_last_day").intValue();
        }
        if (map.containsKey("selected_begin_month")) {
            this.f61152u = map.get("selected_begin_month").intValue();
        }
        if (map.containsKey("selected_last_month")) {
            this.f61153v = map.get("selected_last_month").intValue();
        }
        if (map.containsKey("selected_begin_year")) {
            this.f61154w = map.get("selected_begin_year").intValue();
        }
        if (map.containsKey("selected_last_year")) {
            this.f61155x = map.get("selected_last_year").intValue();
        }
        this.D = map.get("month").intValue();
        this.I = map.get("year").intValue();
        this.f61149r = false;
        this.f61156y = -1;
        int i17 = this.D;
        Calendar calendar = this.K;
        calendar.set(2, i17);
        calendar.set(1, this.I);
        calendar.set(5, 1);
        this.C = calendar.get(7);
        if (map.containsKey("week_start")) {
            this.f61157z = map.get("week_start").intValue();
        } else {
            calendar.setFirstDayOfWeek(1);
            this.f61157z = calendar.getFirstDayOfWeek();
        }
        this.B = vm.a.a(this.D, this.I);
        int i18 = 0;
        while (true) {
            i16 = this.B;
            if (i18 >= i16) {
                break;
            }
            i18++;
            Time time = this.f61137J;
            if (this.I == time.year && this.D == time.month && i18 == time.monthDay) {
                this.f61149r = true;
                this.f61156y = i18;
            }
            d(i18, time);
        }
        int i19 = this.C;
        int i26 = this.f61157z;
        int i27 = this.A;
        if (i19 < i26) {
            i19 += i27;
        }
        int i28 = (i19 - i26) + i16;
        this.P = (i28 / i27) + (i28 % i27 > 0 ? 1 : 0);
    }

    public void setOnDayClickListener(yb ybVar) {
        this.R = ybVar;
    }
}
