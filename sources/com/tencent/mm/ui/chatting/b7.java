package com.tencent.mm.ui.chatting;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import java.util.List;

/* loaded from: classes10.dex */
public final class b7 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingSendDataToDeviceUI f186854e;

    public b7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f186854e = chattingSendDataToDeviceUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ckd;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        NetworkDeviceInfo item = (NetworkDeviceInfo) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.h6y);
        boolean z17 = item.f62751o;
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f186854e;
        if (z17) {
            imageView.setColorFilter(chattingSendDataToDeviceUI.I1, PorterDuff.Mode.SRC_IN);
        } else {
            imageView.setColorFilter((ColorFilter) null);
        }
        if (item.f62751o && kotlin.jvm.internal.o.b(item.f62743d, chattingSendDataToDeviceUI.J1)) {
            imageView.setImageResource(R.drawable.c1n);
        } else {
            vu0.a.b().h(item.f62746g, imageView, chattingSendDataToDeviceUI.f186609r1);
        }
        holder.n(R.id.f41756h75).setOnClickListener(new a7(item, chattingSendDataToDeviceUI));
        ((TextView) holder.n(R.id.k3s)).setText(item.f62745f);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
