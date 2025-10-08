package com.tencent.mm.mj_publisher.finder.shoot_composing.beautify;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import di5.a;
import di5.p;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import yq0.b2;
import yq0.m1;
import yq0.q1;
import yq0.r1;
import yq0.s1;
import yq0.t1;
import yq0.u1;
import yq0.v1;
import yq0.w1;
import yq0.x1;
import yq0.y1;
import yq0.z1;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020!\u00a2\u0006\u0004\b#\u0010$J1\u0010\b\u001a\u00020\u00052\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\nJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0014\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fR\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FaceEffectView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function2;", "Lyq0/r1;", "Lkotlin/coroutines/Continuation;", "Loh5/f0;", "", "onFaceEffectSwitch", "setOnFaceEffectSwitch", "(Ldi5/p;)V", "Lyq0/s1;", "faceEffectModel", "setFaceEffectModel", "getFaceEffectModel", "getCurrentFaceEffect", "Lkotlin/Function0;", "onDismiss", "setOnDismissListener", "Landroid/view/View;", "d", "Loh5/g;", "getPanel", "()Landroid/view/View;", "panel", "Landroidx/recyclerview/widget/RecyclerView;", "e", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FaceEffectView extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f65505m = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g panel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g recyclerView;

    /* renamed from: f, reason: collision with root package name */
    public r1 f65508f;

    /* renamed from: g, reason: collision with root package name */
    public p f65509g;

    /* renamed from: h, reason: collision with root package name */
    public a f65510h;

    /* renamed from: i, reason: collision with root package name */
    public s1 f65511i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FaceEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final View getPanel() {
        Object value = this.panel.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void a() {
        getPanel().animate().cancel();
        getPanel().animate().translationY(getPanel().getHeight()).setDuration(100L).withEndAction(new v1(this)).start();
    }

    public final void b() {
        setVisibility(0);
        getPanel().animate().cancel();
        getPanel().animate().translationY(0.0f).setDuration(100L).start();
    }

    /* renamed from: getCurrentFaceEffect, reason: from getter */
    public final r1 getF65508f() {
        return this.f65508f;
    }

    /* renamed from: getFaceEffectModel, reason: from getter */
    public final s1 getF65511i() {
        return this.f65511i;
    }

    public final void setFaceEffectModel(s1 faceEffectModel) {
        List list;
        Object next;
        byte b16;
        o.g(faceEffectModel, "faceEffectModel");
        this.f65511i = faceEffectModel;
        List list2 = faceEffectModel.f438625a;
        Iterator it = list2.iterator();
        while (true) {
            list = null;
            b16 = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((r1) next).f438615d) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.f65508f = (r1) next;
        q1 q1Var = new q1(list2);
        q1Var.f438606f = new b2(this, q1Var);
        getRecyclerView().setAdapter(q1Var);
        int itemDecorationCount = getRecyclerView().getItemDecorationCount();
        for (int i16 = 0; i16 < itemDecorationCount; i16++) {
            getRecyclerView().S0(i16);
        }
        getRecyclerView().N(new m1(list, 1, b16 == true ? 1 : 0));
    }

    public final void setOnDismissListener(a onDismiss) {
        o.g(onDismiss, "onDismiss");
        this.f65510h = onDismiss;
    }

    public final void setOnFaceEffectSwitch(p onFaceEffectSwitch) {
        o.g(onFaceEffectSwitch, "onFaceEffectSwitch");
        this.f65509g = onFaceEffectSwitch;
    }

    public /* synthetic */ FaceEffectView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceEffectView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.panel = h.b(iVar, new y1(this));
        this.recyclerView = h.b(iVar, new z1(this));
        this.f65509g = new x1(null);
        this.f65510h = w1.f438659d;
        LayoutInflater.from(context).inflate(R.layout.dwk, this);
        getPanel().setTranslationY(getResources().getDimension(R.dimen.ald));
        View viewFindViewById = findViewById(R.id.rkb);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new t1(this));
        View viewFindViewById2 = findViewById(R.id.rk6);
        o.f(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new u1(this));
        getPanel().requestFocus();
    }
}
