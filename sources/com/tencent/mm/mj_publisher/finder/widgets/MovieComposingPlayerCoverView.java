package com.tencent.mm.mj_publisher.finder.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import bv4.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import js0.m7;
import js0.n4;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import mo0.e;
import or0.a;
import zj0.l0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/widgets/MovieComposingPlayerCoverView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "or0/a", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MovieComposingPlayerCoverView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f65585d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MovieComposingPlayerCoverView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        return super.dispatchTouchEvent(ev5);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        Object next;
        boolean z16;
        o.g(ev5, "ev");
        Iterator it = this.f65585d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            e eVar = (e) ((a) next);
            eVar.getClass();
            if (ev5.getAction() == 0) {
                ArrayList arrayList = eVar.f306036f;
                if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                    z16 = false;
                    eVar.f306034d = z16;
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        if (((mo0.a) it5.next()).onDown(ev5.getX(), ev5.getY())) {
                            z16 = true;
                            break;
                        }
                    }
                    z16 = false;
                    eVar.f306034d = z16;
                }
            }
            if (eVar.f306034d) {
                break;
            }
        }
        if (next != null) {
            return true;
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        Object obj = null;
        if (ev5.getAction() == 1) {
            m7 m7Var = (m7) ((l0) n0.c(l0.class));
            l.d(m7Var.ga(), null, null, new n4(m7Var, null), 3, null);
        }
        Iterator it = this.f65585d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            e eVar = (e) ((a) next);
            eVar.getClass();
            eVar.f306032b.a(ev5);
            eVar.f306033c.b(ev5);
            if (eVar.f306034d) {
                obj = next;
                break;
            }
        }
        if (obj != null) {
            return true;
        }
        return super.onTouchEvent(ev5);
    }

    public /* synthetic */ MovieComposingPlayerCoverView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieComposingPlayerCoverView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65585d = new ArrayList();
    }
}
