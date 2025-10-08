package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class fs extends c75.r {

    /* renamed from: e */
    public boolean f97806e;

    /* renamed from: f */
    public final boolean f97807f;

    public fs() {
        a20 a20Var = a20.f118939a;
        this.f97807f = ((Number) ((o32.g) ((oh5.n) a20.f119306y7).getValue()).p()).intValue() == 1;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b77;
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x004c A[SYNTHETIC] */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r23, c75.c r24, int r25, int r26, boolean r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.fs.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(Context context, WeImageView weImageView, boolean z16, int i16) {
        if (z16) {
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.finder_icons_filled_star);
            }
            if (weImageView == null) {
                return;
            }
            weImageView.setIconColor(context.getResources().getColor(R.color.a0m));
            return;
        }
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.finder_icons_outlined_star2);
        }
        if (weImageView == null) {
            return;
        }
        weImageView.setIconColor(context.getResources().getColor(i16));
    }
}
