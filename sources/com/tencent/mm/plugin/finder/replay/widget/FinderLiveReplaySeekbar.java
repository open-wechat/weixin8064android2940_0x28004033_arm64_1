package com.tencent.mm.plugin.finder.replay.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import di5.l;
import dk2.j;
import ek2.u;
import ek2.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import org.chromium.base.BaseSwitches;
import ph5.d0;
import tb2.e;
import tw4.d5;
import wq4.dz3;
import xj2.k1;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u001d\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B%\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\b!\u0010%J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\u0002J \u0010\u000e\u001a\u00020\u00042\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0018\u00010\fR\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u000bJ \u0010\u000f\u001a\u00020\u00042\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0018\u00010\fR\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u000bR!\u0010\u0015\u001a\f\u0012\b\u0012\u00060\fR\u00020\u00000\u00108\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/widget/FinderLiveReplaySeekbar;", "Landroid/widget/SeekBar;", "Landroid/view/View;", "contentView", "Loh5/f0;", "setFragmentPreview", "", "Lwq4/dz3;", "items", "setFragmentItems", "getFragmentView", "Lkotlin/Function1;", "Lek2/v;", "callback", "setBreakpointClickCallback", "setBreakPointDoubleClickCallback", "", "u", "Ljava/util/List;", "getFragmentItems", "()Ljava/util/List;", "fragmentItems", "", BaseSwitches.V, "Z", "isDragging", "()Z", "setDragging", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveReplaySeekbar extends SeekBar {

    /* renamed from: d */
    public final String f118024d;

    /* renamed from: e */
    public float f118025e;

    /* renamed from: f */
    public float f118026f;

    /* renamed from: g */
    public long f118027g;

    /* renamed from: h */
    public boolean f118028h;

    /* renamed from: i */
    public l f118029i;

    /* renamed from: m */
    public l f118030m;

    /* renamed from: n */
    public v f118031n;

    /* renamed from: o */
    public boolean f118032o;

    /* renamed from: p */
    public final List f118033p;

    /* renamed from: q */
    public d5 f118034q;

    /* renamed from: r */
    public final Vibrator f118035r;

    /* renamed from: s */
    public int f118036s;

    /* renamed from: t */
    public x0 f118037t;

    /* renamed from: u, reason: from kotlin metadata */
    public final List fragmentItems;

    /* renamed from: v */
    public boolean isDragging;

    public FinderLiveReplaySeekbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f118024d = "FinderLiveReplaySeekbar";
        this.f118033p = new ArrayList();
        Object systemService = getContext().getSystemService("vibrator");
        o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f118035r = (Vibrator) systemService;
        this.fragmentItems = new ArrayList();
        setOnSeekBarChangeListener(new u(this));
    }

    public final List<v> getFragmentItems() {
        return this.fragmentItems;
    }

    public final View getFragmentView() {
        d5 d5Var = this.f118034q;
        if (d5Var != null) {
            return d5Var.getContentView();
        }
        return null;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        for (v vVar : this.fragmentItems) {
            vVar.getClass();
            e eVar = k1.f424159r.a().f424164c;
            int iF3 = eVar != null ? ((j) eVar.a(j.class)).F3() : -1;
            float paddingLeft = vVar.f221939d.getPaddingLeft();
            dz3 dz3Var = vVar.f221937b;
            FinderLiveReplaySeekbar finderLiveReplaySeekbar = vVar.f221936a;
            Drawable drawable = vVar.f221938c;
            int integer = (int) ((paddingLeft + ((dz3Var.getInteger(0) / iF3) * ((finderLiveReplaySeekbar.getWidth() - finderLiveReplaySeekbar.getPaddingLeft()) - finderLiveReplaySeekbar.getPaddingRight()))) - (drawable.getIntrinsicWidth() / 2));
            if (dz3Var.getInteger(0) <= iF3) {
                int paddingTop = (int) ((r3.getPaddingTop() + (finderLiveReplaySeekbar.getHeight() / 2.0f)) - (drawable.getIntrinsicHeight() / 2.0f));
                drawable.setBounds(integer, paddingTop, drawable.getIntrinsicWidth() + integer, drawable.getIntrinsicHeight() + paddingTop);
                drawable.draw(canvas);
            }
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0059  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBreakPointDoubleClickCallback(l callback) {
        o.g(callback, "callback");
        this.f118030m = callback;
    }

    public final void setBreakpointClickCallback(l callback) {
        o.g(callback, "callback");
        this.f118029i = callback;
    }

    public final void setDragging(boolean z16) {
        this.isDragging = z16;
    }

    public final void setFragmentItems(List<? extends dz3> items) {
        o.g(items, "items");
        List list = this.fragmentItems;
        ((ArrayList) list).clear();
        ArrayList arrayList = new ArrayList(d0.q(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(new v(this, this, (dz3) it.next()));
        }
        ((ArrayList) list).addAll(arrayList);
        invalidate();
    }

    public final void setFragmentPreview(View contentView) {
        o.g(contentView, "contentView");
        d5 d5Var = new d5(contentView, -2, -2);
        d5Var.setOutsideTouchable(true);
        d5Var.setFocusable(true);
        this.f118034q = d5Var;
    }

    public FinderLiveReplaySeekbar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f118024d = "FinderLiveReplaySeekbar";
        this.f118033p = new ArrayList();
        Object systemService = getContext().getSystemService("vibrator");
        o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f118035r = (Vibrator) systemService;
        this.fragmentItems = new ArrayList();
        setOnSeekBarChangeListener(new u(this));
    }
}
