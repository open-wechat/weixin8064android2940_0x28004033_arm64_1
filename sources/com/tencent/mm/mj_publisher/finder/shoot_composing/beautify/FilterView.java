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
import fi5.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import yq0.g2;
import yq0.h2;
import yq0.i2;
import yq0.j2;
import yq0.l2;
import yq0.m1;
import yq0.m2;
import yq0.n2;
import yq0.o2;
import yq0.p2;
import yq0.q2;
import yq0.r2;
import yq0.s2;
import yq0.t2;
import yq0.u2;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010'\u001a\u00020&\u00a2\u0006\u0004\b(\u0010)J1\u0010\b\u001a\u00020\u00052\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\nJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0014\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fR\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 \u00a8\u0006*"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/FilterView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function2;", "Lyq0/i2;", "Lkotlin/coroutines/Continuation;", "Loh5/f0;", "", "onFilterSwitch", "setOnFilterSwitch", "(Ldi5/p;)V", "Lyq0/j2;", "filterModel", "setFilterModel", "getFilterModel", "getCurrentFilter", "Lkotlin/Function0;", "onDismiss", "setOnDismissListener", "Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView;", "d", "Loh5/g;", "getSeekBar", "()Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView;", "seekBar", "Landroid/view/View;", "e", "getPanel", "()Landroid/view/View;", "panel", "Landroidx/recyclerview/widget/RecyclerView;", "f", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FilterView extends FrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f65512n = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g seekBar;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g panel;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g recyclerView;

    /* renamed from: g, reason: collision with root package name */
    public i2 f65516g;

    /* renamed from: h, reason: collision with root package name */
    public p f65517h;

    /* renamed from: i, reason: collision with root package name */
    public a f65518i;

    /* renamed from: m, reason: collision with root package name */
    public j2 f65519m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterView(Context context, AttributeSet attributeSet) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final SeekBarWithValueView getSeekBar() {
        Object value = this.seekBar.getValue();
        o.f(value, "getValue(...)");
        return (SeekBarWithValueView) value;
    }

    public final void b() {
        getPanel().animate().cancel();
        getPanel().animate().translationY(getPanel().getHeight()).setDuration(100L).withEndAction(new o2(this)).start();
    }

    public final void c() {
        setVisibility(0);
        getPanel().animate().cancel();
        getPanel().animate().translationY(0.0f).setDuration(100L).start();
    }

    /* renamed from: getCurrentFilter, reason: from getter */
    public final i2 getF65516g() {
        return this.f65516g;
    }

    /* renamed from: getFilterModel, reason: from getter */
    public final j2 getF65519m() {
        return this.f65519m;
    }

    public final void setFilterModel(j2 filterModel) {
        Object next;
        o.g(filterModel, "filterModel");
        this.f65519m = filterModel;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (h2 h2Var : filterModel.f438545a) {
            int size = arrayList.size();
            if (size != 0) {
                arrayList2.add(Integer.valueOf(size));
            }
            Iterator it = h2Var.f438528b.iterator();
            while (it.hasNext()) {
                arrayList.add((i2) it.next());
            }
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (it5.hasNext()) {
                next = it5.next();
                if (((i2) next).f438536d) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        i2 i2Var = (i2) next;
        this.f65516g = i2Var;
        if ((i2Var == null || i2Var.a()) ? false : true) {
            getSeekBar().setVisibility(0);
            SeekBarWithValueView seekBar = getSeekBar();
            i2 i2Var2 = this.f65516g;
            o.d(i2Var2);
            seekBar.setProgress(d.b(i2Var2.f438537e * 100));
        } else {
            getSeekBar().setVisibility(4);
        }
        g2 g2Var = new g2(arrayList);
        g2Var.f438521f = new u2(this, g2Var);
        getRecyclerView().setAdapter(g2Var);
        int itemDecorationCount = getRecyclerView().getItemDecorationCount();
        for (int i16 = 0; i16 < itemDecorationCount; i16++) {
            getRecyclerView().S0(i16);
        }
        getRecyclerView().N(new m1(arrayList2));
    }

    public final void setOnDismissListener(a onDismiss) {
        o.g(onDismiss, "onDismiss");
        this.f65518i = onDismiss;
    }

    public final void setOnFilterSwitch(p onFilterSwitch) {
        o.g(onFilterSwitch, "onFilterSwitch");
        this.f65517h = onFilterSwitch;
    }

    public /* synthetic */ FilterView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.seekBar = h.b(iVar, new t2(this));
        this.panel = h.b(iVar, new r2(this));
        this.recyclerView = h.b(iVar, new s2(this));
        this.f65517h = new q2(null);
        this.f65518i = p2.f438601d;
        LayoutInflater.from(context).inflate(R.layout.dd_, this);
        getPanel().setTranslationY(getResources().getDimension(R.dimen.ale));
        getSeekBar().setOnSeekBarChangeListener(new l2(this));
        View viewFindViewById = findViewById(R.id.rkr);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new m2(this));
        View viewFindViewById2 = findViewById(R.id.rko);
        o.f(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setOnClickListener(new n2(this));
        getPanel().requestFocus();
    }
}
