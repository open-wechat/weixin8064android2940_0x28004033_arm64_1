package com.tencent.mm.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.RegionCodeDecoder$Region;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class ZonePreference extends Preference {
    public RegionCodeDecoder$Region K;
    public CharSequence L;
    public TextView M;

    public ZonePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.K == null) {
            return;
        }
        ((TextView) view.findViewById(R.id.pte)).setText(this.K.getName());
        this.M = (TextView) view.findViewById(R.id.nsi);
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.f45310c01, viewGroup2);
        return viewG;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void P(CharSequence charSequence) {
        this.L = charSequence;
        T();
    }

    public final void T() {
        if (this.M == null) {
            return;
        }
        CharSequence charSequence = this.L;
        if (charSequence == null || com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString())) {
            this.M.setVisibility(8);
        } else {
            this.M.setVisibility(0);
        }
        this.M.setText(this.L);
    }

    public void V(RegionCodeDecoder$Region regionCodeDecoder$Region) {
        if (regionCodeDecoder$Region == null || com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region.getName()) || com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region.getCode())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ZonePreference", "setZoneItem item = null", null);
            return;
        }
        J(regionCodeDecoder$Region.getCode() + regionCodeDecoder$Region.isCity());
        this.K = regionCodeDecoder$Region;
    }

    public ZonePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }
}
