package qu1;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;

/* loaded from: classes10.dex */
public final class x extends m2 implements RecyclerView.a, View.OnDragListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f340226d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f340227e;

    /* renamed from: f, reason: collision with root package name */
    public s f340228f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f340229g;

    /* renamed from: h, reason: collision with root package name */
    public int f340230h;

    /* renamed from: i, reason: collision with root package name */
    public int f340231i;

    /* renamed from: m, reason: collision with root package name */
    public u f340232m;

    /* renamed from: n, reason: collision with root package name */
    public final int f340233n;

    /* renamed from: o, reason: collision with root package name */
    public long f340234o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f340235p;

    /* renamed from: q, reason: collision with root package name */
    public final w f340236q;

    public x(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f340226d = i16;
        this.f340229g = new Rect();
        this.f340232m = u.f340220d;
        this.f340233n = s65.x.a(context, 800.0f);
        this.f340235p = new Rect();
        this.f340236q = new w(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x028c, code lost:
    
        r4 = (android.view.View) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x028e, code lost:
    
        if (r4 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0290, code lost:
    
        r0 = r17.f340227e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0292, code lost:
    
        if (r0 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0294, code lost:
    
        r0 = r0.v0(r4);
        r1 = r17.f340228f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x029a, code lost:
    
        if (r1 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x029c, code lost:
    
        r0 = r0.getAdapterPosition();
        r2 = r1.f340219a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02a2, code lost:
    
        if (r0 == r2) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02a4, code lost:
    
        r1.f340219a = r0;
        r1.a(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02ab, code lost:
    
        kotlin.jvm.internal.o.o("callback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02ae, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02af, code lost:
    
        kotlin.jvm.internal.o.o("recyclerView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b2, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02b3, code lost:
    
        r2 = r17.f340227e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02b5, code lost:
    
        if (r2 == null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02b7, code lost:
    
        r2 = r2.getAdapter();
        kotlin.jvm.internal.o.d(r2);
        r2 = r2.getItemCount();
        r4 = r17.f340226d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02c4, code lost:
    
        if (r2 < r4) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02c8, code lost:
    
        if ((r2 % r4) != 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02ca, code lost:
    
        r1 = r1.getChildAt(r1.getChildCount() - r4);
        kotlin.jvm.internal.o.d(r1);
        r7.set(r1.getLeft() - r0, r1.getTop() - r0, r1.getRight() + r0, r1.getBottom() + r0);
        r7.offset(0, r7.height());
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02f9, code lost:
    
        if (r1.getChildCount() <= 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02fb, code lost:
    
        r1 = r1.getChildAt(r1.getChildCount() - 1);
        kotlin.jvm.internal.o.d(r1);
        r7.set(r1.getLeft() - r0, r1.getTop() - r0, r1.getRight() + r0, r1.getBottom() + r0);
        r7.offset(r7.width(), 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0327, code lost:
    
        r1 = -r0;
        r7.set(r1, r1, r11.width() + r0, r11.height() + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0335, code lost:
    
        r0 = r17.f340228f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0337, code lost:
    
        if (r0 == null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x033c, code lost:
    
        if (r0.f340219a == (-1)) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0346, code lost:
    
        if (r7.contains(r17.f340230h, r17.f340231i) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0349, code lost:
    
        if (r2 <= 1) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x034b, code lost:
    
        r1 = r17.f340228f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x034d, code lost:
    
        if (r1 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x034f, code lost:
    
        r2 = r2 - 1;
        r0 = r1.f340219a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0352, code lost:
    
        if (r2 == r0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0354, code lost:
    
        r1.f340219a = r2;
        r1.a(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x035a, code lost:
    
        kotlin.jvm.internal.o.o("callback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x035d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0366, code lost:
    
        if (r7.contains(r17.f340230h, r17.f340231i) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0368, code lost:
    
        r0 = r17.f340228f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x036a, code lost:
    
        if (r0 == null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x036c, code lost:
    
        r1 = r0.f340219a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x036e, code lost:
    
        if (r2 == r1) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0370, code lost:
    
        r0.f340219a = r2;
        r0.a(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0376, code lost:
    
        kotlin.jvm.internal.o.o("callback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0379, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x037a, code lost:
    
        kotlin.jvm.internal.o.o("callback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x037d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x037e, code lost:
    
        kotlin.jvm.internal.o.o("recyclerView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0381, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0284 A[LOOP:1: B:74:0x0226->B:98:0x0284, LOOP_END] */
    @Override // android.view.View.OnDragListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onDrag(android.view.View r18, android.view.DragEvent r19) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.x.onDrag(android.view.View, android.view.DragEvent):boolean");
    }
}
