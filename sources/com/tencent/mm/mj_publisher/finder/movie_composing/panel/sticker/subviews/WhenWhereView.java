package com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import di5.l;
import g4.e1;
import g4.o1;
import g4.v2;
import java.util.List;
import java.util.WeakHashMap;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import tp0.c;
import vp0.a;
import wo0.b;
import x3.d;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/subviews/WhenWhereView;", "Landroid/widget/FrameLayout;", "Ltp0/c;", "d", "Loh5/g;", "getWhenWhereAdapter", "()Ltp0/c;", "whenWhereAdapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WhenWhereView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g whenWhereAdapter;

    /* renamed from: e, reason: collision with root package name */
    public l f65236e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhenWhereView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final c getWhenWhereAdapter() {
        return (c) ((n) this.whenWhereAdapter).getValue();
    }

    public final void a(List whenWhereDataList, l selectedCallback) {
        o.g(whenWhereDataList, "whenWhereDataList");
        o.g(selectedCallback, "selectedCallback");
        this.f65236e = selectedCallback;
        getWhenWhereAdapter().w(whenWhereDataList);
    }

    public final void b(int i16, a stickerData) {
        o.g(stickerData, "stickerData");
        c whenWhereAdapter = getWhenWhereAdapter();
        whenWhereAdapter.getClass();
        whenWhereAdapter.v(i16, stickerData);
    }

    public /* synthetic */ WhenWhereView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhenWhereView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        int iC;
        super(context, attributeSet, i16);
        o.g(context, "context");
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.whenWhereAdapter = h.a(new xp0.n(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = m.a(context).getDimensionPixelSize(R.dimen.f36490c9);
        addView(recyclerView, layoutParams);
        wo0.a aVar = new wo0.a();
        int dimensionPixelSize = m.a(context).getDimensionPixelSize(R.dimen.f36490c9);
        int dimensionPixelSize2 = m.a(context).getDimensionPixelSize(R.dimen.f36490c9);
        aVar.f394083c = dimensionPixelSize;
        aVar.f394084d = dimensionPixelSize2;
        aVar.f394081a = m.a(context).getDimensionPixelSize(R.dimen.f36489c8);
        aVar.f394082b = m.a(context).getDimensionPixelSize(R.dimen.f36489c8);
        recyclerView.N(new b(aVar));
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(this);
        d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        if (dVarA != null) {
            iC = dVarA.f419671d - dVarA.f419669b;
        } else {
            iC = nk.c(getContext());
        }
        Integer numValueOf = Integer.valueOf(iC);
        Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
        recyclerView.N(new xp0.l(4, num != null ? num.intValue() : m.a(context).getDimensionPixelSize(R.dimen.ajd)));
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView.setAdapter(getWhenWhereAdapter());
    }
}
