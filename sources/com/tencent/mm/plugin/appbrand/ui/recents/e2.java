package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class e2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final SparseArray f84841d = new SparseArray();

    /* renamed from: e */
    public final ArrayList f84842e;

    /* renamed from: f */
    public LayoutInflater f84843f;

    public e2(ArrayList arrayList) {
        this.f84842e = arrayList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f84842e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        Object objV = v(i16);
        f2 f2Var = (f2) this.f84841d.get(getItemViewType(i16));
        if (objV == null || f2Var == null) {
            return 0L;
        }
        ((v0) f2Var).getClass();
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) objV;
        return (appBrandRecentTaskInfo.f71948w + appBrandRecentTaskInfo.A).hashCode();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        Object objV = v(i16);
        if (objV == null) {
            return 0;
        }
        return objV.getClass().hashCode();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        f2 f2Var = (f2) this.f84841d.get(getItemViewType(i16));
        if (f2Var != null) {
            f2Var.a(h3Var, v(i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        f2 f2Var = (f2) this.f84841d.get(i16);
        if (f2Var == null) {
            return null;
        }
        Context context = viewGroup.getContext();
        if (this.f84843f == null) {
            this.f84843f = LayoutInflater.from(context);
        }
        LayoutInflater layoutInflater = this.f84843f;
        v0 v0Var = (v0) f2Var;
        v0Var.getClass();
        return new c1(v0Var.f84934b, layoutInflater.inflate(R.layout.fg, viewGroup, false));
    }

    public Object v(int i16) {
        if (i16 < 0 || i16 >= getItemCount()) {
            return null;
        }
        return this.f84842e.get(i16);
    }

    public boolean w() {
        ArrayList arrayList = this.f84842e;
        return arrayList == null || x8.L0(arrayList);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        f2 f2Var = (f2) this.f84841d.get(getItemViewType(i16));
        if (f2Var == null) {
            super.onBindViewHolder(h3Var, i16, list);
            return;
        }
        if (list.size() > 0) {
            Object objV = v(i16);
            boolean z16 = false;
            Object obj = list.get(0);
            v0 v0Var = (v0) f2Var;
            v0Var.getClass();
            c1 c1Var = (c1) h3Var;
            if (obj != null && (obj instanceof Bundle)) {
                Bundle bundle = (Bundle) obj;
                if (bundle.size() > 0) {
                    if (bundle.containsKey("nick_name")) {
                        c1Var.f84817e.setText(bundle.getString("nick_name"));
                    }
                    int i17 = bundle.getInt("used_in_third_party_app", -1);
                    if (bundle.get("running_flag") != null || bundle.get("third_party_app_using_desc") != null || i17 != -1) {
                        v0Var.d(c1Var, ((AppBrandRecentTaskInfo) objV).A, bundle.getLong("running_flag", 0L), i17 == 0 ? "" : bundle.getString("third_party_app_using_desc"));
                    }
                    if (bundle.get("icon") != null) {
                        v0Var.b(c1Var, bundle.getString("icon"));
                    }
                    if (!v0Var.f84934b.I.f84800u) {
                        bundle.containsKey("star");
                    }
                    v0Var.c(c1Var);
                    z16 = true;
                }
            }
            if (z16) {
                return;
            }
        }
        f2Var.a(h3Var, v(i16));
    }
}
