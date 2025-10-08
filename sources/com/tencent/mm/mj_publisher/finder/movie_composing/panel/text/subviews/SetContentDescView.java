package com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import aq0.i;
import com.tencent.maas.base.MJID;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import cp0.r6;
import cp0.s6;
import cq0.b;
import gq0.k;
import gq0.l;
import gq0.q;
import gq0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import je0.c;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mr0.s;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.c0;
import ph5.n0;
import qo0.a;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u00a2\u0006\u0004\b&\u0010'J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/maas/base/MJID;", "getSelectedClipSegmentID", "getSelectedSegmentID$plugin_mj_template_release", "()Lcom/tencent/maas/base/MJID;", "getSelectedSegmentID", "Lcq0/b;", "callback", "Loh5/f0;", "setDescClickCallback", "Landroid/widget/TextView;", "e", "Loh5/g;", "getTvDesc", "()Landroid/widget/TextView;", "tvDesc", "Landroid/widget/ImageView;", "f", "getDeleteButton", "()Landroid/widget/ImageView;", "deleteButton", "Laq0/i;", "g", "getSegmentAdapter", "()Laq0/i;", "segmentAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "h", "getRvSegments", "()Landroidx/recyclerview/widget/RecyclerView;", "rvSegments", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SetContentDescView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public b f65250d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g tvDesc;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g deleteButton;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g segmentAdapter;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g rvSegments;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SetContentDescView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final ImageView getDeleteButton() {
        Object value = ((n) this.deleteButton).getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final RecyclerView getRvSegments() {
        Object value = ((n) this.rvSegments).getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i getSegmentAdapter() {
        return (i) ((n) this.segmentAdapter).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MJID getSelectedClipSegmentID() {
        Object next;
        Iterator it = getSegmentAdapter().f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((gp0.n) next).f255129d) {
                break;
            }
        }
        gp0.n nVar = (gp0.n) next;
        if (nVar != null) {
            return nVar.f255126a;
        }
        return null;
    }

    private final TextView getTvDesc() {
        Object value = ((n) this.tvDesc).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void c(List list, int i16) {
        o.g(list, "list");
        getSegmentAdapter().w(list);
        e(i16);
    }

    public final void d(MJID segmentID, String desc) {
        int i16;
        float f16;
        o.g(segmentID, "segmentID");
        o.g(desc, "desc");
        getTvDesc().setText(desc);
        boolean z16 = desc.length() > 0;
        getDeleteButton().setVisibility(desc.length() > 0 ? 0 : 8);
        ArrayList arrayList = getSegmentAdapter().f347609d;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (o.b(((gp0.n) it.next()).f255126a, segmentID)) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            numValueOf.intValue();
            gp0.n nVar = (gp0.n) n0.Y(arrayList, i16);
            if (nVar != null) {
                getSegmentAdapter().v(i16, gp0.n.a(nVar, null, null, 0, false, z16, 15, null));
            }
        }
        if (z16) {
            r6 r6Var = s6.f205032d;
            f16 = 1.0f;
        } else {
            r6 r6Var2 = s6.f205032d;
            f16 = 0.3f;
        }
        a aVar = a.f338323v;
        View viewFindViewWithTag = findViewWithTag(aVar);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList2.add(Float.valueOf(f16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewWithTag, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView", "setContentDesc", "(Lcom/tencent/maas/base/MJID;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewWithTag.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView", "setContentDesc", "(Lcom/tencent/maas/base/MJID;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        findViewWithTag(aVar).setEnabled(z16);
    }

    public final void e(int i16) {
        i segmentAdapter = getSegmentAdapter();
        segmentAdapter.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = segmentAdapter.f347609d;
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            gp0.n nVar = (gp0.n) obj;
            if (nVar.f255129d) {
                linkedHashMap.put(Integer.valueOf(i17), gp0.n.a(nVar, null, null, 0, false, false, 23, null));
            }
            i17 = i18;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            gp0.n nVar2 = (gp0.n) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (nVar2 != null) {
                arrayList.set(iIntValue, nVar2);
                segmentAdapter.notifyItemChanged(iIntValue);
            }
        }
        gp0.n nVar3 = (gp0.n) n0.Y(getSegmentAdapter().f347609d, i16);
        if (nVar3 != null) {
            getSegmentAdapter().v(i16, gp0.n.a(nVar3, null, null, 0, true, false, 23, null));
        }
    }

    public final void f(MJID segmentID) {
        o.g(segmentID, "segmentID");
        Iterator it = getSegmentAdapter().f347609d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (o.b(((gp0.n) it.next()).f255126a, segmentID)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != -1) {
            e(i16);
        }
    }

    public final MJID getSelectedSegmentID$plugin_mj_template_release() {
        Object next;
        Iterator it = getSegmentAdapter().f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((gp0.n) next).f255129d) {
                break;
            }
        }
        gp0.n nVar = (gp0.n) next;
        if (nVar != null) {
            return nVar.f255126a;
        }
        return null;
    }

    public final void setDescClickCallback(b callback) {
        o.g(callback, "callback");
        this.f65250d = callback;
    }

    public /* synthetic */ SetContentDescView(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetContentDescView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.tvDesc = h.a(new r(this));
        this.deleteButton = h.a(new gq0.n(this));
        this.segmentAdapter = h.a(new q(this));
        this.rvSegments = h.a(new gq0.o(this));
        ad.b(context).inflate(R.layout.dgb, this);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.f40670o5);
        s sVar = s.f306316a;
        o.d(viewGroup);
        viewGroup.addView(sVar.a(viewGroup, a.f338323v, R.string.f48339iu, R.drawable.f37837n3, context.getResources().getDimensionPixelSize(R.dimen.f36550dv), new k(this)));
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = sVar.b(this) + m.a(context).getDimensionPixelSize(R.dimen.f37366ag2);
            viewGroup.setLayoutParams(layoutParams2);
            RecyclerView rvSegments = getRvSegments();
            rvSegments.setLayoutManager(new LinearLayoutManager(context, 0, false));
            k2 itemAnimator = rvSegments.getItemAnimator();
            l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
            if (l3Var != null) {
                l3Var.f7827g = false;
            }
            rvSegments.N(new wo0.c((int) (m.a(a3.f181960a).getDisplayMetrics().density * 4), (int) (m.a(a3.f181960a).getDisplayMetrics().density * 12), 0, 0, 0, null, 60, null));
            rvSegments.N(new aq0.c(context));
            rvSegments.setAdapter(getSegmentAdapter());
            getTvDesc().setOnClickListener(new l(this));
            getDeleteButton().setOnClickListener(new gq0.m(this));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
