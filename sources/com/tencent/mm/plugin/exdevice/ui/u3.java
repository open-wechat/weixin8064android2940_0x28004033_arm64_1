package com.tencent.mm.plugin.exdevice.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.x7;

/* loaded from: classes10.dex */
public class u3 extends BaseAdapter {

    /* renamed from: d */
    public final Runnable f94144d = new s3(this);

    /* renamed from: e */
    public final /* synthetic */ ExdeviceProfileAffectedUserView f94145e;

    public u3(ExdeviceProfileAffectedUserView exdeviceProfileAffectedUserView, p3 p3Var) {
        this.f94145e = exdeviceProfileAffectedUserView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f94145e.f93758h;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f94145e.f93758h.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        t3 t3Var;
        com.tencent.mm.modelavatar.q0 q0VarQ0;
        ExdeviceProfileAffectedUserView exdeviceProfileAffectedUserView = this.f94145e;
        String str = (String) exdeviceProfileAffectedUserView.f93758h.get(i16);
        if (view == null) {
            view = LayoutInflater.from(exdeviceProfileAffectedUserView.getContext()).inflate(R.layout.a_8, viewGroup, false);
            t3Var = new t3(this);
            t3Var.f94132a = (ImageView) view.findViewById(R.id.a9m);
            view.setTag(t3Var);
        } else {
            t3Var = (t3) view.getTag();
        }
        Runnable runnable = this.f94144d;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.r0 r0VarMa = com.tencent.mm.modelavatar.b1.ma();
        if (r0VarMa != null && ((q0VarQ0 = r0VarMa.q0(str)) == null || x8.K0(q0VarQ0.d()))) {
            boolean z16 = x8.f182599a;
            ((nt0.w6) x7.a()).a(str, "", new com.tencent.mm.plugin.exdevice.model.p0(System.currentTimeMillis(), runnable));
        }
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = t3Var.f94132a;
        ((com.tencent.mm.feature.avatar.w) zVar).getClass();
        com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.5f, true);
        return view;
    }
}
