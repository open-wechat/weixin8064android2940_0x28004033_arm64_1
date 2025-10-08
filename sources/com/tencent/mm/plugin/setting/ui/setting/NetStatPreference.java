package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class NetStatPreference extends Preference {
    public boolean K;

    public NetStatPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        Context context;
        int i16;
        NetStatGroup netStatGroup;
        boolean z16;
        NetStatPreference netStatPreference = this;
        super.F(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.gtt);
        linearLayout.removeAllViews();
        long j16 = 86400000;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        int i17 = 15;
        while (true) {
            context = netStatPreference.f186180d;
            AttributeSet attributeSet = null;
            if (i17 <= 0) {
                break;
            }
            NetStatGroup netStatGroup2 = new NetStatGroup(context, null);
            int i18 = (iCurrentTimeMillis - i17) + 1;
            boolean z17 = netStatPreference.K;
            netStatGroup2.f150782e.setText(DateFormat.format(netStatGroup2.getContext().getString(R.string.fc2, ""), i18 * j16).toString());
            netStatGroup2.f150781d.removeAllViews();
            int i19 = 0;
            while (i19 < 5) {
                NetStatUnit netStatUnit = new NetStatUnit(netStatGroup2.getContext(), attributeSet);
                ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
                com.tencent.mm.modelstat.v vVarQ0 = com.tencent.mm.modelstat.w0.da().q0(i18 + i19);
                if (vVarQ0 == null) {
                    i16 = i18;
                    netStatGroup = netStatGroup2;
                    z16 = z17;
                } else if (z17) {
                    netStatGroup = netStatGroup2;
                    i16 = i18;
                    z16 = z17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetStatUnit", "dknetflow peroid:%d wifi : %d %d %d %d", Integer.valueOf(vVarQ0.f67436c), Long.valueOf(vVarQ0.f67458y), Long.valueOf(vVarQ0.f67446m), Long.valueOf(vVarQ0.A), Long.valueOf(vVarQ0.f67448o));
                    netStatUnit.a(vVarQ0.f67458y + vVarQ0.f67446m, vVarQ0.A + vVarQ0.f67448o);
                } else {
                    i16 = i18;
                    netStatGroup = netStatGroup2;
                    z16 = z17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetStatUnit", "dknetflow peroid:%d mobile : %d %d %d %d", Integer.valueOf(vVarQ0.f67436c), Long.valueOf(vVarQ0.f67457x), Long.valueOf(vVarQ0.f67445l), Long.valueOf(vVarQ0.f67459z), Long.valueOf(vVarQ0.f67447n));
                    netStatUnit.a(vVarQ0.f67457x + vVarQ0.f67445l, vVarQ0.f67459z + vVarQ0.f67447n);
                }
                netStatUnit.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                NetStatGroup netStatGroup3 = netStatGroup;
                netStatGroup3.f150781d.addView(netStatUnit);
                i19++;
                attributeSet = null;
                netStatGroup2 = netStatGroup3;
                z17 = z16;
                i18 = i16;
            }
            linearLayout.addView(netStatGroup2, -2, -1);
            i17 -= 5;
            j16 = 86400000;
            netStatPreference = this;
        }
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.m8j);
        linearLayout2.removeAllViews();
        NetStatGroup netStatGroup4 = new NetStatGroup(context, null);
        boolean z18 = this.K;
        netStatGroup4.removeAllViews();
        View.inflate(netStatGroup4.getContext(), R.layout.c7h, netStatGroup4);
        netStatGroup4.f150781d = (LinearLayout) netStatGroup4.findViewById(R.id.gtt);
        NetStatRuler netStatRuler = new NetStatRuler(netStatGroup4.getContext(), null);
        netStatRuler.setTag(z18 ? "wifi" : "mobile");
        netStatRuler.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        netStatGroup4.f150781d.addView(netStatRuler);
        linearLayout2.addView(netStatGroup4);
        M(8);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzq, viewGroup2);
        return viewG;
    }

    public NetStatPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NetStatPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hp3.f.f264298b, i16, 0);
        this.K = typedArrayObtainStyledAttributes.getInt(0, 0) == 1;
        typedArrayObtainStyledAttributes.recycle();
        P(context.getString(R.string.ity, 15));
    }
}
