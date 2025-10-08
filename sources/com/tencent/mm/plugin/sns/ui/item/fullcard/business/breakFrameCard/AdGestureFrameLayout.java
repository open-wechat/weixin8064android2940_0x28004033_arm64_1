package com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zv3.b;
import zv3.g;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/AdGestureFrameLayout;", "Landroid/widget/FrameLayout;", "Lzv3/b;", "iTouchEventProxy", "Loh5/f0;", "setTouchEventProxy", "Lcom/tencent/mm/plugin/sns/ui/widget/t2;", "onGestureListener", "setOnGestureListener", "getGestureListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdGestureFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public b f159430d;

    /* renamed from: e, reason: collision with root package name */
    public final List f159431e;

    /* renamed from: f, reason: collision with root package name */
    public t2 f159432f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdGestureFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("clearGesture", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        ((ArrayList) this.f159431e).clear();
        SnsMethodCalculate.markEndTimeMs("clearGesture", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
    }

    public final List b() {
        SnsMethodCalculate.markStartTimeMs("copyPath", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f159431e).iterator();
        while (it.hasNext()) {
            PointF pointF = (PointF) it.next();
            arrayList.add(new PointF(pointF.x, pointF.y));
        }
        SnsMethodCalculate.markEndTimeMs("copyPath", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        return arrayList;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b bVar;
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16 && (bVar = this.f159430d) != null) {
            ((g) bVar).a(motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        return zDispatchTouchEvent;
    }

    public final t2 getGestureListener() {
        SnsMethodCalculate.markStartTimeMs("getGestureListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        t2 t2Var = this.f159432f;
        SnsMethodCalculate.markEndTimeMs("getGestureListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        return t2Var;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        getParent().requestDisallowInterceptTouchEvent(true);
        boolean z16 = motionEvent != null && motionEvent.getAction() == 0;
        List list = this.f159431e;
        if (z16) {
            t2 t2Var = this.f159432f;
            if (t2Var != null) {
                t2Var.c();
            }
            a();
            ((ArrayList) list).add(new PointF(motionEvent.getX(), motionEvent.getY()));
        } else {
            if (motionEvent != null && motionEvent.getAction() == 2) {
                ((ArrayList) list).add(new PointF(motionEvent.getX(), motionEvent.getY()));
                b bVar = this.f159430d;
                if (bVar != null) {
                    ((g) bVar).a(motionEvent);
                }
            } else {
                if (motionEvent != null && motionEvent.getAction() == 1) {
                    m2.j("AdGestureFrameLayout", "point count %d", Integer.valueOf(((ArrayList) list).size()));
                    if (((ArrayList) list).size() < 6) {
                        a();
                        t2 t2Var2 = this.f159432f;
                        if (t2Var2 != null) {
                            t2Var2.a();
                        }
                    } else {
                        b bVar2 = this.f159430d;
                        if (bVar2 != null) {
                            ((g) bVar2).a(motionEvent);
                        }
                        t2 t2Var3 = this.f159432f;
                        if (t2Var3 != null) {
                            t2Var3.b(b());
                        }
                    }
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    t2 t2Var4 = this.f159432f;
                    if (t2Var4 != null) {
                        t2Var4.b(b());
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        return true;
    }

    public final void setOnGestureListener(t2 t2Var) {
        SnsMethodCalculate.markStartTimeMs("setOnGestureListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        this.f159432f = t2Var;
        SnsMethodCalculate.markEndTimeMs("setOnGestureListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
    }

    public final void setTouchEventProxy(b bVar) {
        SnsMethodCalculate.markStartTimeMs("setTouchEventProxy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
        this.f159430d = bVar;
        m2.j("AdGestureFrameLayout", "setTouchEventProxy: " + bVar, null);
        SnsMethodCalculate.markEndTimeMs("setTouchEventProxy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdGestureFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f159431e = new ArrayList();
    }
}
