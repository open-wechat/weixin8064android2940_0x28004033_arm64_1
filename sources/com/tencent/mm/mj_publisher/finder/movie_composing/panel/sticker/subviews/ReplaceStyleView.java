package com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import di5.a;
import g4.e1;
import g4.o1;
import g4.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import ph5.c0;
import ph5.n0;
import tp0.c;
import wo0.b;
import x3.d;
import xp0.h;
import xp0.j;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u00a2\u0006\u0004\b$\u0010%J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/subviews/ReplaceStyleView;", "Landroid/widget/FrameLayout;", "", "Lvp0/a;", "styleDataList", "Loh5/f0;", "setStyleDataList", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Loh5/g;", "getRvFancyTextStyle", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFancyTextStyle", "Lxp0/h;", "f", "Lxp0/h;", "getSelectedStickerStyleCallback", "()Lxp0/h;", "setSelectedStickerStyleCallback", "(Lxp0/h;)V", "selectedStickerStyleCallback", "Lkotlin/Function0;", "", "g", "Ldi5/a;", "getGetPanelDiffHeight", "()Ldi5/a;", "setGetPanelDiffHeight", "(Ldi5/a;)V", "getPanelDiffHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ReplaceStyleView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g rvFancyTextStyle;

    /* renamed from: e, reason: collision with root package name */
    public final c f65232e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public h selectedStickerStyleCallback;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public a getPanelDiffHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplaceStyleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final RecyclerView getRvFancyTextStyle() {
        Object value = ((n) this.rvFancyTextStyle).getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void a(int i16) {
        c cVar = this.f65232e;
        cVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = cVar.f347609d;
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            vp0.a aVar = (vp0.a) obj;
            if (aVar.f385287c) {
                linkedHashMap.put(Integer.valueOf(i17), vp0.a.a(aVar, null, null, false, 3, null));
            }
            i17 = i18;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            vp0.a aVar2 = (vp0.a) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (aVar2 != null) {
                arrayList.set(iIntValue, aVar2);
                cVar.notifyItemChanged(iIntValue);
            }
        }
        vp0.a aVar3 = (vp0.a) n0.Y(arrayList, i16);
        if (aVar3 != null) {
            cVar.v(i16, vp0.a.a(aVar3, null, null, true, 3, null));
        }
    }

    public final a getGetPanelDiffHeight() {
        return this.getPanelDiffHeight;
    }

    public final h getSelectedStickerStyleCallback() {
        return this.selectedStickerStyleCallback;
    }

    public final void setGetPanelDiffHeight(a aVar) {
        this.getPanelDiffHeight = aVar;
    }

    public final void setSelectedStickerStyleCallback(h hVar) {
        this.selectedStickerStyleCallback = hVar;
    }

    public final void setStyleDataList(List<vp0.a> styleDataList) {
        o.g(styleDataList, "styleDataList");
        this.f65232e.w(styleDataList);
    }

    public /* synthetic */ ReplaceStyleView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceStyleView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        int iC;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.rvFancyTextStyle = oh5.h.a(new xp0.i(this));
        c cVar = new c(true, new j(this));
        this.f65232e = cVar;
        ad.b(context).inflate(R.layout.dg7, this);
        RecyclerView rvFancyTextStyle = getRvFancyTextStyle();
        k2 itemAnimator = rvFancyTextStyle.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        wo0.a aVar = new wo0.a();
        int dimensionPixelSize = m.a(context).getDimensionPixelSize(R.dimen.f36490c9);
        int dimensionPixelSize2 = m.a(context).getDimensionPixelSize(R.dimen.f36490c9);
        aVar.f394083c = dimensionPixelSize;
        aVar.f394084d = dimensionPixelSize2;
        aVar.f394081a = m.a(context).getDimensionPixelSize(R.dimen.f36489c8);
        aVar.f394082b = m.a(context).getDimensionPixelSize(R.dimen.f36489c8);
        rvFancyTextStyle.N(new b(aVar));
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(rvFancyTextStyle);
        d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        if (dVarA != null) {
            iC = dVarA.f419671d - dVarA.f419669b;
        } else {
            iC = nk.c(rvFancyTextStyle.getContext());
        }
        Integer numValueOf = Integer.valueOf(iC);
        Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
        rvFancyTextStyle.N(new xp0.g(4, this, num != null ? num.intValue() : m.a(context).getDimensionPixelSize(R.dimen.ajd)));
        rvFancyTextStyle.setLayoutManager(new GridLayoutManager(context, 4));
        getRvFancyTextStyle().setAdapter(cVar);
    }
}
