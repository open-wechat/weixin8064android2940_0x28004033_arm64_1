package oc1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import java.util.ArrayList;
import java.util.List;
import wt0.q0;

/* loaded from: classes8.dex */
public final class b0 extends c2 {

    /* renamed from: d */
    public final ArrayList f317785d;

    /* renamed from: e */
    public final d0 f317786e;

    public b0(ArrayList dataList, d0 d0Var) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f317785d = dataList;
        this.f317786e = d0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f317785d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        LocalUsageInfo localUsageInfo = (LocalUsageInfo) this.f317785d.get(i16);
        return (localUsageInfo.f71954d + localUsageInfo.f71956f).hashCode();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h0 holder = (h0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f317785d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.h((LocalUsageInfo) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.fg, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new h0(viewInflate, this.f317786e);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        h0 holder = (h0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        boolean zIsEmpty = payloads.isEmpty();
        ArrayList arrayList = this.f317785d;
        if (!zIsEmpty) {
            Object obj = payloads.get(0);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle != null && !bundle.isEmpty()) {
                Object obj2 = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                holder.f317805m = (LocalUsageInfo) obj2;
                if (bundle.get("icon") != null) {
                    wt0.b bVar = wt0.d0.f417016a;
                    LocalUsageInfo localUsageInfo = holder.f317805m;
                    kotlin.jvm.internal.o.d(localUsageInfo);
                    bVar.b(holder.f317801f, localUsageInfo.f71961n, wt0.a.h(), q0.f417042d);
                }
                if (bundle.get("nick_name") != null) {
                    holder.i();
                    return;
                }
                return;
            }
        }
        Object obj3 = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj3, "get(...)");
        holder.h((LocalUsageInfo) obj3);
    }
}
