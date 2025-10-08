package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.x7;
import r53.i3;
import wq4.fy5;
import wq4.pv3;

/* loaded from: classes9.dex */
public class q0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f143372d;

    /* renamed from: e, reason: collision with root package name */
    public rw4.g f143373e = new rw4.g(15, new n0(this));

    /* renamed from: f, reason: collision with root package name */
    public rw4.e f143374f = null;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143375g;

    public q0(NearbyFriendsUI nearbyFriendsUI, Context context) {
        this.f143375g = nearbyFriendsUI;
        this.f143372d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f143375g.f143267n.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (pv3) ((LinkedList) this.f143375g.f143267n).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        r0 r0Var;
        if (this.f143374f == null) {
            this.f143374f = new o0(this);
        }
        rw4.g gVar = this.f143373e;
        if (gVar != null) {
            gVar.b(i16, this.f143374f);
        }
        Context context = this.f143372d;
        if (view == null) {
            r0Var = new r0();
            viewInflate = View.inflate(context, R.layout.c68, null);
            r0Var.f143377a = (TextView) viewInflate.findViewById(R.id.k5r);
            r0Var.f143379c = (TextView) viewInflate.findViewById(R.id.k5u);
            r0Var.f143378b = (TextView) viewInflate.findViewById(R.id.k5m);
            r0Var.f143380d = (ImageView) viewInflate.findViewById(R.id.k5l);
            r0Var.f143381e = (TextView) viewInflate.findViewById(R.id.k5o);
            r0Var.f143382f = (ImageView) viewInflate.findViewById(R.id.k5w);
            r0Var.f143383g = (ImageView) viewInflate.findViewById(R.id.k5v);
            r0Var.f143385i = (ImageView) viewInflate.findViewById(R.id.k5i);
            r0Var.f143386j = (ImageView) viewInflate.findViewById(R.id.k5j);
            r0Var.f143387k = (ImageView) viewInflate.findViewById(R.id.k5k);
            r0Var.f143388l = (ImageView) viewInflate.findViewById(R.id.f40426bz2);
            ViewGroup.LayoutParams layoutParams = r0Var.f143383g.getLayoutParams();
            layoutParams.height = is4.a.h(context, R.dimen.i_);
            layoutParams.width = is4.a.h(context, R.dimen.i_);
            r0Var.f143383g.setLayoutParams(layoutParams);
            r0Var.f143384h = (ImageView) viewInflate.findViewById(R.id.k5t);
            viewInflate.setTag(r0Var);
        } else {
            viewInflate = view;
            r0Var = (r0) view.getTag();
        }
        NearbyFriendsUI nearbyFriendsUI = this.f143375g;
        pv3 pv3Var = (pv3) ((LinkedList) nearbyFriendsUI.f143267n).get(i16);
        TextView textView = r0Var.f143377a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = pv3Var.f407689e;
        float textSize = r0Var.f143377a.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        if (nearbyFriendsUI.f143270q == 1) {
            int i17 = pv3Var.f407694m;
            if (i17 == 1) {
                r0Var.f143384h.setVisibility(0);
                r0Var.f143384h.setImageResource(R.raw.ic_sex_male);
                r0Var.f143384h.setContentDescription(context.getString(R.string.f48292gr0));
            } else if (i17 != 2) {
                r0Var.f143384h.setVisibility(8);
            } else {
                r0Var.f143384h.setVisibility(0);
                r0Var.f143384h.setImageResource(R.raw.ic_sex_female);
                r0Var.f143384h.setContentDescription(context.getString(R.string.cea));
            }
        } else {
            r0Var.f143384h.setVisibility(8);
        }
        if (pv3Var.f407696o == 0 || x7.b() == null) {
            r0Var.f143382f.setVisibility(8);
        } else {
            r0Var.f143382f.setVisibility(0);
            r0Var.f143382f.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(((o24.d) x7.b()).b(pv3Var.f407696o, true), 2.0f));
            r0Var.f143384h.setVisibility(8);
        }
        r0Var.f143378b.setText(pv3Var.f407693i);
        r0Var.f143385i.setVisibility(8);
        r0Var.f143386j.setVisibility(8);
        r0Var.f143387k.setVisibility(8);
        r0Var.f143388l.setVisibility(8);
        if (pv3Var instanceof sb3.c) {
            LinkedList linkedList = ((sb3.c) pv3Var).F;
            if (linkedList != null && linkedList.size() == 1) {
                r0Var.f143385i.setVisibility(0);
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143385i, (String) linkedList.get(0));
            } else if (linkedList != null && linkedList.size() == 2) {
                r0Var.f143385i.setVisibility(0);
                r0Var.f143386j.setVisibility(0);
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143385i, (String) linkedList.get(0));
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143386j, (String) linkedList.get(1));
            } else if (linkedList != null && linkedList.size() >= 3) {
                r0Var.f143385i.setVisibility(0);
                r0Var.f143386j.setVisibility(0);
                r0Var.f143387k.setVisibility(0);
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143385i, (String) linkedList.get(0));
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143386j, (String) linkedList.get(1));
                NearbyFriendsUI.K6(nearbyFriendsUI, r0Var.f143387k, (String) linkedList.get(2));
            }
            l0 l0Var = (l0) ((HashMap) nearbyFriendsUI.f143268o).get(pv3Var.f407688d);
            if (l0Var != null) {
                int i18 = l0Var.f143347l;
                if (i18 == -1) {
                    i18 = 0;
                }
                l0Var.f143347l = i18;
                if (l0Var.f143338c > 0) {
                    r0Var.f143388l.setVisibility(0);
                }
            }
            r0Var.f143388l.setOnClickListener(new p0(this, pv3Var));
        }
        String str2 = pv3Var.f407692h;
        if (str2 == null || str2.trim().equals("")) {
            r0Var.f143379c.setVisibility(8);
        } else {
            r0Var.f143379c.setVisibility(0);
            TextView textView2 = r0Var.f143379c;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str3 = pv3Var.f407692h;
            float textSize2 = r0Var.f143379c.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize2));
        }
        fy5 fy5Var = pv3Var.f407704w;
        if (fy5Var == null || (fy5Var.f399500d & 1) <= 0) {
            r0Var.f143383g.setVisibility(8);
        } else {
            r0Var.f143383g.setVisibility(0);
        }
        if (pv3Var.f407694m == 10000) {
            r0Var.f143380d.setImageBitmap(null);
            wu0.f fVar = new wu0.f();
            fVar.f417286g = py2.a.a();
            fVar.f417281b = true;
            fVar.f417298s = true;
            vu0.a.b().h(pv3Var.f407707z, r0Var.f143380d, fVar.a());
            if (x8.K0(pv3Var.f407699r)) {
                r0Var.f143381e.setVisibility(8);
            } else {
                r0Var.f143381e.setText(pv3Var.f407699r);
                r0Var.f143381e.setVisibility(0);
            }
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(r0Var.f143380d, pv3Var.f407688d);
            if (((u1) ((i3) rg0.j1.s(i3.class))).fa().h(pv3Var.f407688d)) {
                r0Var.f143381e.setVisibility(0);
                if (d3.C3(pv3Var.f407696o)) {
                    r0Var.f143381e.setText(nearbyFriendsUI.getString(R.string.f48433h62));
                } else {
                    d3 d3VarQ = ((u1) ((i3) rg0.j1.s(i3.class))).fa().q(pv3Var.f407688d);
                    if (d3VarQ != null) {
                        TextView textView3 = r0Var.f143377a;
                        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                        String strL2 = x8.K0(d3VarQ.l2()) ? pv3Var.f407689e : d3VarQ.l2();
                        float textSize3 = r0Var.f143377a.getTextSize();
                        ((w90.e) xVar3).getClass();
                        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize3));
                    }
                    r0Var.f143381e.setText(nearbyFriendsUI.getString(R.string.h67));
                }
            } else {
                r0Var.f143381e.setVisibility(8);
            }
        }
        return viewInflate;
    }
}
