package com.tencent.mm.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.RegionCodeDecoder$Region;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class ZoneRecommandPreference extends Preference {
    public RegionCodeDecoder$Region K;
    public RegionCodeDecoder$Region L;
    public RegionCodeDecoder$Region M;
    public int N;
    public TextView P;
    public TextView Q;
    public ImageView R;

    public ZoneRecommandPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.f45311c02, viewGroup2);
        this.P = (TextView) viewG.findViewById(R.id.pte);
        this.Q = (TextView) viewG.findViewById(R.id.nhj);
        this.R = (ImageView) viewG.findViewById(R.id.nhw);
        return viewG;
    }

    public final void T() {
        TextView textView = this.P;
        if (textView == null || this.Q == null) {
            return;
        }
        int i16 = this.N;
        if (i16 == 0) {
            textView.setVisibility(8);
            this.Q.setVisibility(0);
            this.Q.setText(R.string.iok);
            this.R.setImageResource(R.raw.get_location_icon);
            H(false);
            if (this.f186193t) {
                this.f186193t = false;
                return;
            }
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            textView.setVisibility(8);
            this.Q.setVisibility(0);
            this.Q.setText(R.string.ioh);
            this.R.setImageResource(R.raw.get_location_failed_icon);
            H(false);
            if (this.f186193t) {
                this.f186193t = false;
                return;
            }
            return;
        }
        textView.setVisibility(0);
        this.Q.setVisibility(8);
        this.R.setImageResource(R.raw.get_location_icon);
        RegionCodeDecoder$Region regionCodeDecoder$Region = this.K;
        String str = "";
        if (regionCodeDecoder$Region != null && !com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region.getName())) {
            str = "" + this.K.getName();
        }
        RegionCodeDecoder$Region regionCodeDecoder$Region2 = this.L;
        if (regionCodeDecoder$Region2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region2.getName())) {
            str = str + " " + this.L.getName();
        }
        RegionCodeDecoder$Region regionCodeDecoder$Region3 = this.M;
        if (regionCodeDecoder$Region3 != null && !com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region3.getName())) {
            str = str + " " + this.M.getName();
        }
        this.P.setText(str);
        H(true);
        if (!this.f186193t) {
            this.f186193t = true;
        }
    }

    public ZoneRecommandPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = 0;
        this.G = R.layout.byv;
    }
}
