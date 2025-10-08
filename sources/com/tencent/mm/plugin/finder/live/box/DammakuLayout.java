package com.tencent.mm.plugin.finder.live.box;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import b62.a;
import b62.b;
import b62.c;
import b62.d;
import b62.e;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.h;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import th5.l;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0004\u001b\t\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u0016\u0010\u001aJ\"\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004J\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/box/DammakuLayout;", "Landroid/widget/FrameLayout;", "", "VH", "Lb62/a;", "adapter", "Loh5/f0;", "setAdapter", "getAdapter", "Lb62/d;", "parameter", "setAnimParam", "", "isInit", "Z", "()Z", "setInit", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "b62/c", "b62/e", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DammakuLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final c f105664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DammakuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f105664d = new c(this);
    }

    public final a getAdapter() {
        o.o("adapter");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f105664d;
        cVar.f12769d.post(new b(cVar));
        m2.j("DammakuLayout", "reset: cancel", null);
        l lVar = ((h) cVar.f12766a).f293145d;
        p2 p2Var = p2.f293217d;
        q2 q2Var = (q2) lVar.get(p2Var);
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        q2 q2Var2 = (q2) ((h) cVar.f12767b).f293145d.get(p2Var);
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        cVar.f12766a = y0.a(p1.f293216c);
        cVar.f12767b = y0.a(b0.f293133a);
    }

    public final <VH> void setAdapter(a adapter) {
        o.g(adapter, "adapter");
        throw null;
    }

    public final void setAnimParam(d parameter) {
        o.g(parameter, "parameter");
        this.f105664d.getClass();
        new HashMap().put(0, new e(0, 0, false, 4, null));
    }

    public final void setInit(boolean z16) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DammakuLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105664d = new c(this);
    }
}
