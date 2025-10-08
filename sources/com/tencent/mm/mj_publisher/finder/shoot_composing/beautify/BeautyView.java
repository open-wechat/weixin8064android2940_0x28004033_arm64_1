package com.tencent.mm.mj_publisher.finder.shoot_composing.beautify;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import di5.p;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.c1;
import yq0.a0;
import yq0.a1;
import yq0.b0;
import yq0.b1;
import yq0.c0;
import yq0.d0;
import yq0.d1;
import yq0.e0;
import yq0.e1;
import yq0.f0;
import yq0.f1;
import yq0.g0;
import yq0.h0;
import yq0.h1;
import yq0.i0;
import yq0.i1;
import yq0.j0;
import yq0.j1;
import yq0.k0;
import yq0.l0;
import yq0.m0;
import yq0.m1;
import yq0.n0;
import yq0.o0;
import yq0.s0;
import yq0.t0;
import yq0.u;
import yq0.v;
import yq0.v0;
import yq0.w;
import yq0.w0;
import yq0.x0;
import yq0.y;
import yq0.y0;
import yq0.z;
import yq0.z0;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010-\u001a\u00020,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00101\u001a\u000200\u00a2\u0006\u0004\b2\u00103J&\u0010\u0007\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u0010\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001a\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\"\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function2;", "Lyq0/w;", "Lkotlin/Function0;", "Loh5/f0;", "onBeautySwitch", "setOnBeautySwitch", "Lyq0/y;", "beautyModel", "setBeautyModel", "", "enabled", "setEnableMakeup", "getBeautyModel", "onDismiss", "setOnDismissListener", "Lkotlin/Function1;", "onBeautyViewDismiss", "setOnBeautyViewDismissListener", "Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView;", "d", "Loh5/g;", "getSeekBar", "()Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView;", "seekBar", "Landroidx/recyclerview/widget/RecyclerView;", "e", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "f", "getPutAwayView", "()Landroid/view/View;", "putAwayView", "Landroid/widget/TextView;", "g", "getResetText", "()Landroid/widget/TextView;", "resetText", "h", "getPanel", "panel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class BeautyView extends FrameLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f65488w = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g seekBar;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g recyclerView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g putAwayView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g resetText;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g panel;

    /* renamed from: i, reason: collision with root package name */
    public w f65494i;

    /* renamed from: m, reason: collision with root package name */
    public int f65495m;

    /* renamed from: n, reason: collision with root package name */
    public List f65496n;

    /* renamed from: o, reason: collision with root package name */
    public v f65497o;

    /* renamed from: p, reason: collision with root package name */
    public int f65498p;

    /* renamed from: q, reason: collision with root package name */
    public u f65499q;

    /* renamed from: r, reason: collision with root package name */
    public p f65500r;

    /* renamed from: s, reason: collision with root package name */
    public a f65501s;

    /* renamed from: t, reason: collision with root package name */
    public l f65502t;

    /* renamed from: u, reason: collision with root package name */
    public y f65503u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f65504v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BeautyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public static final void c(BeautyView beautyView, boolean z16) {
        if (z16) {
            beautyView.getResetText().setAlpha(0.8f);
        } else {
            beautyView.getResetText().setAlpha(0.3f);
        }
    }

    private final View getPanel() {
        Object value = this.panel.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getPutAwayView() {
        Object value = this.putAwayView.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final TextView getResetText() {
        Object value = this.resetText.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SeekBarWithValueView getSeekBar() {
        Object value = this.seekBar.getValue();
        o.f(value, "getValue(...)");
        return (SeekBarWithValueView) value;
    }

    public final void d() {
        getPanel().animate().cancel();
        getPanel().animate().translationY(getPanel().getHeight()).setDuration(100L).withEndAction(new s0(this)).start();
    }

    public final void e() {
        setVisibility(0);
        getPanel().animate().cancel();
        getPanel().animate().translationY(0.0f).setDuration(100L).start();
    }

    public final void f(a aVar) {
        MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc;
        w wVar;
        w wVar2 = this.f65494i;
        if (wVar2 == null) {
            return;
        }
        if (wVar2.a()) {
            m2.e("MicroMsg.BeautyView", "Current beauty group is blank.", null);
            return;
        }
        List<v> list = this.f65496n;
        if ((list == null || list.isEmpty()) || (mJBeautyAdjustmentDesc = wVar2.f438657h) == null) {
            wVar = wVar2;
        } else {
            wVar = wVar2;
            Map mapJ = c1.j(new oh5.l(Integer.valueOf(R.string.jph), new g0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.jys), new h0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.fy5), new i0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.cy7), new j0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.itm), new k0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.jpi), new l0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.itl), new m0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.cy6), new n0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.f48911fc), new o0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.itk), new z(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lrx), new a0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lry), new b0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lrw), new c0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lrz), new d0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lru), new e0(mJBeautyAdjustmentDesc)), new oh5.l(Integer.valueOf(R.string.lrv), new f0(mJBeautyAdjustmentDesc)));
            for (v vVar : list) {
                l lVar = (l) mapJ.get(Integer.valueOf(vVar.f438642b));
                if (lVar != null) {
                    lVar.invoke(Float.valueOf(vVar.f438645e));
                }
            }
        }
        this.f65500r.invoke(wVar, aVar);
    }

    /* renamed from: getBeautyModel, reason: from getter */
    public final y getF65503u() {
        return this.f65503u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBeautyModel(y beautyModel) {
        List list;
        Object next;
        byte b16;
        o.g(beautyModel, "beautyModel");
        this.f65503u = beautyModel;
        List list2 = beautyModel.f438667a;
        Iterator it = list2.iterator();
        while (true) {
            list = null;
            b16 = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((w) next).f438660a) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        w wVar = (w) next;
        this.f65494i = wVar;
        if (wVar == null) {
            return;
        }
        this.f65495m = list2.indexOf(wVar);
        i1 i1Var = i1.f438531d;
        w wVar2 = this.f65494i;
        if (wVar2 != null) {
            this.f65500r.invoke(wVar2, new j1(this, wVar2, i1Var));
        }
        u uVar = new u(ph5.n0.T0(list2));
        uVar.f438637g = new h1(this, uVar);
        this.f65499q = uVar;
        int i16 = this.f65495m;
        int i17 = uVar.f438636f;
        uVar.f438636f = i16;
        int i18 = 1;
        if ((i17 >= 0 && i17 < uVar.f438634d.size()) != false) {
            uVar.notifyItemChanged(i17);
        }
        uVar.notifyItemChanged(uVar.f438636f);
        getRecyclerView().setItemAnimator(null);
        getRecyclerView().setAdapter(this.f65499q);
        int itemDecorationCount = getRecyclerView().getItemDecorationCount();
        for (int i19 = 0; i19 < itemDecorationCount; i19++) {
            getRecyclerView().S0(i19);
        }
        getRecyclerView().N(new m1(list, i18, b16 == true ? 1 : 0));
    }

    public final void setEnableMakeup(boolean z16) {
    }

    public final void setOnBeautySwitch(p onBeautySwitch) {
        o.g(onBeautySwitch, "onBeautySwitch");
        this.f65500r = onBeautySwitch;
    }

    public final void setOnBeautyViewDismissListener(l onBeautyViewDismiss) {
        o.g(onBeautyViewDismiss, "onBeautyViewDismiss");
        this.f65502t = onBeautyViewDismiss;
    }

    public final void setOnDismissListener(a onDismiss) {
        o.g(onDismiss, "onDismiss");
        this.f65501s = onDismiss;
    }

    public /* synthetic */ BeautyView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.seekBar = h.b(iVar, new f1(this));
        this.recyclerView = h.b(iVar, new d1(this));
        this.putAwayView = h.b(iVar, new yq0.c1(this));
        this.resetText = h.b(iVar, new e1(this));
        this.panel = h.b(iVar, new b1(this));
        this.f65495m = -1;
        this.f65498p = -1;
        this.f65500r = y0.f438668d;
        this.f65501s = a1.f438463d;
        this.f65502t = z0.f438674d;
        LayoutInflater.from(context).inflate(R.layout.dd9, this);
        getPanel().setTranslationY(getResources().getDimension(R.dimen.alc));
        getSeekBar().setOnSeekBarChangeListener(new t0(this));
        getResetText().setOnClickListener(new v0(this));
        getPutAwayView().setOnClickListener(new w0(this));
        View viewFindViewById = findViewById(R.id.asv);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnClickListener(new x0(this));
    }
}
