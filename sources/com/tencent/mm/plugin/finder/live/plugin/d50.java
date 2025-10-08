package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class d50 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final List f106339d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        f50 holder = (f50) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = (ArrayList) this.f106339d;
        e50 e50Var = (e50) arrayList.get(i16 % arrayList.size());
        String str = e50Var.f106472b;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (str != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(str, null, 2, null);
            View view = holder.itemView;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
            dVarA.c(wVar, (ImageView) view, p1Var.h(oe2.o1.f319029h));
        } else {
            Bitmap bitmap = e50Var.f106471a;
            if (bitmap != null) {
                View view2 = holder.itemView;
                kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.widget.ImageView");
                ((ImageView) view2).setImageBitmap(bitmap);
            } else {
                f0Var = null;
            }
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "onBindViewHolder: empty data:" + e50Var + " for position:" + (i16 % arrayList.size()), null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        int i17 = (int) w50.S;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i17, i17);
        marginLayoutParams.setMarginStart((int) parent.getContext().getResources().getDimension(R.dimen.cn));
        marginLayoutParams.setMarginEnd((int) parent.getContext().getResources().getDimension(R.dimen.cn));
        imageView.setLayoutParams(marginLayoutParams);
        return new f50(imageView);
    }
}
