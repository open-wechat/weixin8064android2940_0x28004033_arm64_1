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
import yq0.a3;
import yq0.b3;
import yq0.c3;
import yq0.d3;
import yq0.e3;
import yq0.f3;
import yq0.g3;
import yq0.h3;
import yq0.i3;
import yq0.j3;
import yq0.l3;
import yq0.m1;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020!\u00a2\u0006\u0004\b#\u0010$J1\u0010\b\u001a\u00020\u00052\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\nJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0014\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fR\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/MakeupView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function2;", "Lyq0/b3;", "Lkotlin/coroutines/Continuation;", "Loh5/f0;", "", "onMakeupSwitch", "setOnMakeupSwitch", "(Ldi5/p;)V", "Lyq0/c3;", "makeupModel", "setMakeupModel", "getMakeupModel", "getCurrentMakeup", "Lkotlin/Function0;", "onDismiss", "setOnDismissListener", "Landroid/view/View;", "d", "Loh5/g;", "getPanel", "()Landroid/view/View;", "panel", "Landroidx/recyclerview/widget/RecyclerView;", "e", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MakeupView extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f65521m = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g panel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g recyclerView;

    /* renamed from: f, reason: collision with root package name */
    public b3 f65524f;

    /* renamed from: g, reason: collision with root package name */
    public p f65525g;

    /* renamed from: h, reason: collision with root package name */
    public a f65526h;

    /* renamed from: i, reason: collision with root package name */
    public c3 f65527i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MakeupView(Context context, AttributeSet attributeSet) {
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
        getPanel().animate().translationY(getPanel().getHeight()).setDuration(100L).withEndAction(new f3(this)).start();
    }

    public final void b() {
        setVisibility(0);
        getPanel().animate().cancel();
        getPanel().animate().translationY(0.0f).setDuration(100L).start();
    }

    /* renamed from: getCurrentMakeup, reason: from getter */
    public final b3 getF65524f() {
        return this.f65524f;
    }

    /* renamed from: getMakeupModel, reason: from getter */
    public final c3 getF65527i() {
        return this.f65527i;
    }

    public final void setMakeupModel(c3 makeupModel) {
        List list;
        Object next;
        byte b16;
        o.g(makeupModel, "makeupModel");
        this.f65527i = makeupModel;
        List list2 = makeupModel.f438489a;
        Iterator it = list2.iterator();
        while (true) {
            list = null;
            b16 = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((b3) next).f438479d) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.f65524f = (b3) next;
        a3 a3Var = new a3(list2);
        a3Var.f438469f = new l3(this, a3Var);
        getRecyclerView().setAdapter(a3Var);
        int itemDecorationCount = getRecyclerView().getItemDecorationCount();
        for (int i16 = 0; i16 < itemDecorationCount; i16++) {
            getRecyclerView().S0(i16);
        }
        getRecyclerView().N(new m1(list, 1, b16 == true ? 1 : 0));
    }

    public final void setOnDismissListener(a onDismiss) {
        o.g(onDismiss, "onDismiss");
        this.f65526h = onDismiss;
    }

    public final void setOnMakeupSwitch(p onMakeupSwitch) {
        o.g(onMakeupSwitch, "onMakeupSwitch");
        this.f65525g = onMakeupSwitch;
    }

    public /* synthetic */ MakeupView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MakeupView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.panel = h.b(iVar, new i3(this));
        this.recyclerView = h.b(iVar, new j3(this));
        this.f65525g = new h3(null);
        this.f65526h = g3.f438522d;
        LayoutInflater.from(context).inflate(R.layout.dwo, this);
        getPanel().setTranslationY(getResources().getDimension(R.dimen.alf));
        View viewFindViewById = findViewById(R.id.rwd);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new d3(this));
        View viewFindViewById2 = findViewById(R.id.rw8);
        o.f(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new e3(this));
        getPanel().requestFocus();
    }
}
