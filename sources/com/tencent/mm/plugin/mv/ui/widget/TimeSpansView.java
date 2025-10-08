package com.tencent.mm.plugin.mv.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kb3.h0;
import kb3.i0;
import kb3.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u001d\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aR*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0005\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\t\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/widget/TimeSpansView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "value", "W1", "J", "getTotalDuration", "()J", "setTotalDuration", "(J)V", "totalDuration", "", "X1", "D", "getWidthPerMills", "()D", "widthPerMills", "Y1", "getProgress", "setProgress", "progress", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "kb3/i0", "kb3/j0", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TimeSpansView extends RecyclerView {
    public final LinearLayoutManager U1;
    public final double V1;

    /* renamed from: W1, reason: from kotlin metadata */
    public long totalDuration;

    /* renamed from: X1, reason: from kotlin metadata */
    public final double widthPerMills;

    /* renamed from: Y1, reason: from kotlin metadata */
    public long progress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeSpansView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.U1 = linearLayoutManager;
        this.V1 = 5000.0d;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.c4o, (ViewGroup) null, false);
        o.d(viewInflate);
        new i0(viewInflate).f288216d.setText("00:00");
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.widthPerMills = viewInflate.getMeasuredWidth() / 5000.0d;
        setAdapter(new j0(this));
        setLayoutManager(linearLayoutManager);
        setClipChildren(false);
        setClipToPadding(false);
        f(new h0());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void f1(int i16, int i17) {
        double d16 = this.totalDuration;
        o.d(getAdapter());
        int i18 = i16 / 2;
        setPadding(i18, 0, ((int) ((d16 - (r8.getItemCount() * this.V1)) * this.widthPerMills)) + i18, 0);
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public final double getWidthPerMills() {
        return this.widthPerMills;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        f1(i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void setProgress(long j16) {
        this.progress = j16;
        double d16 = j16;
        double d17 = this.V1;
        int i16 = (int) (d16 / d17);
        double d18 = (d16 - (d17 * i16)) * this.widthPerMills;
        LinearLayoutManager linearLayoutManager = this.U1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(-((int) d18)));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView", "setProgress", "(J)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        a.f(linearLayoutManager, "com/tencent/mm/plugin/mv/ui/widget/TimeSpansView", "setProgress", "(J)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }

    public final void setTotalDuration(long j16) {
        this.totalDuration = j16;
        m2.j("MicroMsg.TimeSpansView", "setup duration: " + this.totalDuration, null);
        f1(getWidth(), getHeight());
    }
}
