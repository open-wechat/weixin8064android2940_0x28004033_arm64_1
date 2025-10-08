package com.tencent.mm.plugin.appbrand.widget.actionbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd1.r;
import rd1.t;
import u3.f;
import u3.j;
import ue.s;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandCapsuleFrameLayoutWithHotspot;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rd1/r", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class AppBrandCapsuleFrameLayoutWithHotspot extends FrameLayout {

    /* renamed from: g */
    public static final r f85773g = new r(null);

    /* renamed from: h */
    public static final s f85774h = new s(Boolean.FALSE);

    /* renamed from: d */
    public List f85775d;

    /* renamed from: e */
    public List f85776e;

    /* renamed from: f */
    public boolean f85777f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandCapsuleFrameLayoutWithHotspot(Context context) {
        super(context);
        o.g(context, "context");
        this.f85777f = true;
        a();
    }

    private final void a() {
        if (f85773g.a()) {
            setWillNotDraw(false);
            post(new rd1.s(this));
        }
    }

    public final void d() {
        if (this.f85777f) {
            this.f85777f = false;
            View viewFindViewById = findViewById(R.id.go);
            View viewFindViewById2 = findViewById(R.id.gn);
            View viewFindViewById3 = findViewById(R.id.gk);
            if (viewFindViewById == null || viewFindViewById2 == null || viewFindViewById3 == null) {
                return;
            }
            Rect rect = new Rect();
            getHitRect(rect);
            Rect rect2 = new Rect();
            viewFindViewById3.getHitRect(rect2);
            Rect rect3 = new Rect();
            viewFindViewById.getHitRect(rect3);
            Rect rect4 = new Rect();
            viewFindViewById2.getHitRect(rect4);
            rect4.offset(rect2.left, rect2.top);
            rect3.offset(rect2.left, rect2.top);
            int i16 = rect.right;
            int i17 = rect2.right;
            int i18 = i16 - i17;
            int i19 = rect2.top;
            int i26 = i19 - rect.top;
            int i27 = rect.bottom;
            int i28 = rect2.bottom;
            int i29 = i27 - i28;
            if (i18 > 0) {
                rect2.left -= i18;
                rect2.right = i17 + i18;
                rect3.left -= i18;
                rect4.right += i18;
            }
            if (i29 > 0) {
                rect2.bottom = i28 + i29;
                rect3.bottom += i29;
                rect4.bottom += i29;
            }
            if (i26 > 0) {
                rect2.top = i19 - i26;
                rect3.top -= i26;
                rect4.top -= i26;
            }
            List list = this.f85775d;
            r rVar = f85773g;
            if (list == null) {
                this.f85775d = new ArrayList();
                if (rVar.a()) {
                    this.f85776e = new ArrayList();
                }
            }
            if (rVar.a()) {
                List list2 = this.f85776e;
                o.d(list2);
                list2.add(new Rect(rect3));
                List list3 = this.f85776e;
                o.d(list3);
                list3.add(new Rect(rect4));
                invalidate();
            }
            List list4 = this.f85775d;
            o.d(list4);
            list4.add(new TouchDelegate(rect3, viewFindViewById));
            List list5 = this.f85775d;
            o.d(list5);
            list5.add(new TouchDelegate(rect4, viewFindViewById2));
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        List<Rect> list;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (!f85773g.a() || (list = this.f85776e) == null) {
            return;
        }
        for (Rect rect : list) {
            canvas.save();
            canvas.clipRect(rect);
            Context context = getContext();
            Object obj = j.f369215a;
            canvas.drawColor(f.a(context, R.color.aat));
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            this.f85777f = true;
            List list = this.f85775d;
            if (list != null) {
                ((ArrayList) list).clear();
            }
            if (f85773g.a()) {
                List list2 = this.f85776e;
                if (list2 != null) {
                    ((ArrayList) list2).clear();
                    invalidate();
                }
                post(new t(this));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            return zOnTouchEvent;
        }
        d();
        List list = this.f85775d;
        if (list == null) {
            return zOnTouchEvent;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (((TouchDelegate) it.next()).onTouchEvent(event)) {
                return true;
            }
        }
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandCapsuleFrameLayoutWithHotspot(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f85777f = true;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandCapsuleFrameLayoutWithHotspot(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f85777f = true;
        a();
    }
}
