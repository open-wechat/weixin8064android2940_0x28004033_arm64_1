package jl3;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;

/* loaded from: classes7.dex */
public final class n extends c2 {

    /* renamed from: d */
    public final int[] f280909d = {R.color.holo_blue_dark, R.color.holo_green_dark, R.color.holo_red_dark, R.color.holo_orange_dark};

    /* renamed from: e */
    public final /* synthetic */ DemoNineFragment f280910e;

    public n(DemoNineFragment demoNineFragment) {
        this.f280910e = demoNineFragment;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f280910e.f148758h.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.itemView;
        int[] iArr = this.f280909d;
        view.setBackgroundResource(iArr[i16 % iArr.length]);
        TextView textView = ((m) holder).f280908d;
        textView.setText("\u8fd9\u662f\u6570\u636e\u9879" + i16);
        textView.setTextColor(textView.getResources().getColor(com.tencent.mm.R.color.aaw));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        DemoNineFragment demoNineFragment = this.f280910e;
        View viewInflate = LayoutInflater.from(demoNineFragment.getContext()).inflate(com.tencent.mm.R.layout.cfh, (ViewGroup) null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new m(demoNineFragment, viewInflate);
    }
}
