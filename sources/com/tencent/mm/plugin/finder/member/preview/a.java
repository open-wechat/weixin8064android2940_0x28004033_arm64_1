package com.tencent.mm.plugin.finder.member.preview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public final class a extends m2 {

    /* renamed from: d */
    public final Context f114240d;

    /* renamed from: e */
    public final int f114241e;

    /* renamed from: f */
    public final int f114242f;

    /* renamed from: g */
    public final boolean f114243g;

    /* renamed from: h */
    public final Drawable f114244h;

    /* renamed from: i */
    public final int f114245i;

    /* renamed from: m */
    public final int f114246m;

    public a(Context context, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f114240d = context;
        this.f114241e = i16;
        this.f114242f = i17;
        this.f114243g = z16;
        ColorDrawable colorDrawable = new ColorDrawable(a3.a(R.color.FG_3));
        this.f114244h = colorDrawable;
        this.f114245i = (int) a3.f181960a.getResources().getDimension(R.dimen.bh);
        this.f114246m = (int) a3.f181960a.getResources().getDimension(R.dimen.bv);
        colorDrawable.setBounds(0, 0, 0, s65.x.a(context, 1.0f));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        h3 h3VarV0 = parent.v0(view);
        Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
        if (numValueOf != null && numValueOf.intValue() == this.f114241e && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        int i16 = this.f114242f;
        outRect.left = i16;
        outRect.right = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int childCount = parent.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = parent.getChildAt(i16);
            h3 h3VarV0 = parent.v0(childAt);
            Integer numValueOf = h3VarV0 != null ? Integer.valueOf(h3VarV0.getItemViewType()) : null;
            Drawable drawable = this.f114244h;
            int i17 = this.f114245i;
            if (i16 != 0 && (numValueOf == null || numValueOf.intValue() != this.f114241e)) {
                drawable.setBounds(childAt.getLeft() + this.f114246m, childAt.getTop(), childAt.getRight(), childAt.getTop() + i17);
                drawable.draw(c16);
            } else if (i16 != 0 || this.f114243g) {
                drawable.setBounds(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getTop() + i17);
                drawable.draw(c16);
            }
        }
    }

    public /* synthetic */ a(Context context, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        this(context, i16, i17, (i18 & 8) != 0 ? true : z16);
    }
}
