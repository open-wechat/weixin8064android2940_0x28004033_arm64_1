package com.tencent.mm.feature.openmsg.uic;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;

/* loaded from: classes6.dex */
public final class d0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final r60.e f63382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f63383f;

    public d0(n0 n0Var, r60.e eVar) {
        this.f63383f = n0Var;
        this.f63382e = eVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45362ea0;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        e0 item = (e0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        r60.e eVar = this.f63382e;
        if (eVar != null) {
            eVar.a(item, i16);
        }
        RelativeLayout relativeLayout = (RelativeLayout) holder.n(R.id.f40690sr4);
        boolean z17 = item.f63386e;
        n0 n0Var = this.f63383f;
        if (z17) {
            kotlin.jvm.internal.o.d(relativeLayout);
            n0.J3(n0Var, relativeLayout, 0);
        } else {
            kotlin.jvm.internal.o.d(relativeLayout);
            n0.J3(n0Var, relativeLayout, yq.h.a(a3.f181960a, 20));
        }
        ImageView imageView = (ImageView) holder.n(R.id.h6y);
        NetworkDeviceInfo networkDeviceInfo = item.f63385d;
        if (networkDeviceInfo.f62751o) {
            Context context = a3.f181960a;
            Object obj = u3.j.f369215a;
            imageView.setColorFilter(u3.f.a(context, R.color.f35659i7), PorterDuff.Mode.SRC_IN);
        } else {
            imageView.setColorFilter((ColorFilter) null);
        }
        if (networkDeviceInfo.f62751o && kotlin.jvm.internal.o.b(networkDeviceInfo.f62743d, n0.f63413i)) {
            imageView.setImageResource(R.drawable.c1n);
        } else {
            vu0.a aVarB = vu0.a.b();
            String str = networkDeviceInfo.f62746g;
            Object value = ((oh5.n) n0.f63412h).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            aVarB.h(str, imageView, (wu0.g) value);
        }
        holder.n(R.id.f41756h75).setOnClickListener(new c0(n0Var, item));
        ((TextView) holder.n(R.id.k3s)).setText(networkDeviceInfo.f62745f);
    }
}
