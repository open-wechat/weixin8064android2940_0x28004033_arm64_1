package com.tencent.mm.plugin.nearlife.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashMap;
import rd5.t0;
import wq4.qv3;

/* loaded from: classes13.dex */
public class k extends a {
    public double A;
    public double B;

    /* renamed from: u, reason: collision with root package name */
    public vb3.i f143499u;

    /* renamed from: v, reason: collision with root package name */
    public String f143500v;

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f143501w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f143502x;

    /* renamed from: y, reason: collision with root package name */
    public final String f143503y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f143504z;

    public k(Context context, View.OnClickListener onClickListener, String str, boolean z16, boolean z17, String str2, boolean z18) {
        super(context, onClickListener, str, z17);
        HashMap map = new HashMap();
        this.f143501w = map;
        this.f143502x = true;
        this.f143504z = false;
        this.A = -85.0d;
        this.B = -1000.0d;
        vb3.i iVar = new vb3.i("", new qv3());
        iVar.f380845b = "NotCheckIn";
        iVar.f380846c = context.getString(R.string.h5r);
        this.f143502x = z16;
        this.f143503y = str2;
        map.put(iVar.f380845b, 2);
        if (!z17 && z16) {
            a(iVar, 0);
            notifyDataSetChanged();
        }
        this.f143504z = z18;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l lVar;
        View viewInflate;
        String strZ1;
        String string;
        Context context = this.f143476f;
        if (view == null) {
            lVar = new l(this);
            viewInflate = View.inflate(context, R.layout.c5x, null);
            lVar.f143509d = (TextView) viewInflate.findViewById(R.id.i16);
            lVar.f143511f = (TextView) viewInflate.findViewById(R.id.f41960i15);
            lVar.f143510e = (TextView) viewInflate.findViewById(R.id.f41959i14);
            lVar.f143508c = (LinearLayout) viewInflate.findViewById(R.id.m7k);
            WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.mjd);
            lVar.f143512g = weImageView;
            String str = this.f143503y;
            if (str != null) {
                weImageView.setIconColor(Color.parseColor(str));
            }
            lVar.f143508c.setOnClickListener(this.f143487t);
            viewInflate.setTag(lVar);
        } else {
            lVar = (l) view.getTag();
            viewInflate = view;
        }
        vb3.i item = getItem(i16);
        HashMap map = this.f143501w;
        int iIntValue = map.containsKey(item.f380845b) ? ((Integer) map.get(item.f380845b)).intValue() : 0;
        lVar.f143512g.setVisibility(8);
        lVar.f143506a = iIntValue;
        lVar.f143507b = item;
        if (!x8.K0(this.f143500v) && this.f143500v.equals(item.f380845b)) {
            lVar.f143512g.setVisibility(0);
        }
        if (iIntValue == 0) {
            lVar.f143509d.setTextColor(context.getResources().getColor(R.color.a0c));
            lVar.f143510e.setVisibility(0);
        } else if (iIntValue == 1) {
            lVar.f143509d.setTextColor(context.getResources().getColor(R.color.a0c));
            lVar.f143510e.setVisibility(8);
        } else if (iIntValue == 2) {
            lVar.f143510e.setVisibility(8);
            lVar.f143509d.setTextColor(context.getResources().getColor(R.color.f36338a62));
            if (x8.K0(this.f143500v)) {
                lVar.f143512g.setVisibility(0);
            }
        }
        lVar.f143513h = item.f380845b;
        String strF = a.f(item.f380847d);
        double d16 = item.f380854k;
        double d17 = item.f380853j;
        float f16 = item.f380856m;
        if (f16 > 0.0d || !(this.A == -85.0d || this.B == -1000.0d)) {
            int iDistanceBetween = (int) f16;
            if (iDistanceBetween <= 0) {
                iDistanceBetween = (int) TencentLocationUtils.distanceBetween(this.A, this.B, d16, d17);
            }
            if (iDistanceBetween < 100) {
                strZ1 = is4.a.r(context, R.string.lff);
            } else if (iDistanceBetween >= 1000) {
                strZ1 = x8.z1("%.1fkm", Double.valueOf(iDistanceBetween / 1000.0d));
            } else {
                strZ1 = iDistanceBetween + "m";
            }
            if (x8.J0(strF)) {
                string = strZ1;
            } else {
                string = strZ1 + APLogFileUtil.SEPARATOR_LOG + ((Object) strF);
            }
        } else {
            string = strF.toString();
        }
        if (this.f143474d) {
            lVar.f143509d.setText(es2.q.c(context, item.f380846c, this.f143485r));
            lVar.f143510e.setText(es2.q.c(context, string, this.f143485r));
        } else {
            lVar.f143509d.setText(item.f380846c);
            lVar.f143510e.setText(string);
        }
        lVar.f143511f.setVisibility(8);
        if (this.f143504z) {
            lVar.f143508c.setBackground(context.getDrawable(R.drawable.aov));
            lVar.f143509d.setTextColor(Color.parseColor("#CCFFFFFF"));
            lVar.f143510e.setTextColor(Color.parseColor("#80FFFFFF"));
            lVar.f143511f.setTextColor(Color.parseColor("#CCFFFFFF"));
        }
        return viewInflate;
    }

    public vb3.i l(String str, String str2, String str3) {
        if (this.f143499u == null) {
            vb3.i iVar = new vb3.i("", new qv3());
            this.f143499u = iVar;
            iVar.f380845b = "City";
            this.f143501w.put("City", 1);
            a(this.f143499u, this.f143502x ? 1 : 0);
        }
        vb3.i iVar2 = this.f143499u;
        iVar2.f380857n = str3;
        iVar2.f380846c = str;
        iVar2.f380851h = str2;
        notifyDataSetChanged();
        return this.f143499u;
    }

    public void m(double d16, double d17) {
        double d18 = this.A;
        boolean z16 = (d18 == d16 && d18 == d17) ? false : true;
        this.A = d16;
        this.B = d17;
        if (z16) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.nearlife.ui.k$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f143505d.notifyDataSetChanged();
                }
            });
        }
    }
}
