package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import wq4.gb6;
import wq4.kw4;

/* loaded from: classes10.dex */
public class b5 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168088d;

    public b5(WalletLqtPlanHomeUI walletLqtPlanHomeUI, s4 s4Var) {
        this.f168088d = walletLqtPlanHomeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f168088d.f168009r.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (kw4) this.f168088d.f168009r.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        WalletLqtPlanHomeUI walletLqtPlanHomeUI = this.f168088d;
        if (view == null) {
            view = LayoutInflater.from(walletLqtPlanHomeUI.getContext()).inflate(R.layout.btp, viewGroup, false);
            view.setTag(new d5(walletLqtPlanHomeUI, view));
        }
        kw4 kw4Var = (kw4) walletLqtPlanHomeUI.f168009r.get(i16);
        d5 d5Var = (d5) view.getTag();
        WalletTextView walletTextView = d5Var.f168121b;
        walletTextView.b();
        BigDecimal bigDecimalI = com.tencent.mm.wallet_core.ui.r1.i("" + kw4Var.f403511e, "100", 2, RoundingMode.HALF_UP);
        double dIntValue = (double) bigDecimalI.intValue();
        double dDoubleValue = bigDecimalI.doubleValue();
        WalletLqtPlanHomeUI walletLqtPlanHomeUI2 = d5Var.f168130k;
        if (dIntValue == dDoubleValue) {
            String strConcat = "" + bigDecimalI.intValue();
            walletLqtPlanHomeUI2.getClass();
            if (!strConcat.contains(".")) {
                strConcat = strConcat.concat(".00");
            }
            walletTextView.setText(strConcat);
        } else {
            String string = bigDecimalI.toString();
            walletLqtPlanHomeUI2.getClass();
            if (!string.contains(".")) {
                string = string.concat(".00");
            }
            walletTextView.setText(string);
        }
        String str = String.format("%s %s(%s)", kw4Var.f403521r, kw4Var.f403523t, kw4Var.f403513g);
        TextView textView = d5Var.f168124e;
        textView.setText(str);
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        xf4.c1 c1Var = new xf4.c1(kw4Var.f403522s);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(c1Var);
        CdnImageView cdnImageView = d5Var.f168129j;
        if (bitmapD != null) {
            cdnImageView.setImageBitmap(bitmapD);
        }
        gb6 gb6Var = kw4Var.f403516m;
        TextView textView2 = d5Var.f168125f;
        if (gb6Var == null || x8.K0(gb6Var.f399765d)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(kw4Var.f403516m.f399765d);
            if (x8.K0(kw4Var.f403516m.f399766e)) {
                textView2.setTextColor(walletLqtPlanHomeUI2.getResources().getColor(R.color.BW_50));
            } else {
                textView2.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(kw4Var.f403516m.f399766e, true));
            }
            textView2.setVisibility(0);
        }
        d5Var.f168128i.setVisibility(8);
        d5Var.f168126g.setVisibility(8);
        if (kw4Var.f403517n != null) {
            d5Var.f168123d.setOnClickListener(new c5(d5Var, kw4Var));
        }
        int i17 = kw4Var.f403520q;
        ImageView imageView = d5Var.f168122c;
        TextView textView3 = d5Var.f168127h;
        if (i17 != 1) {
            textView3.setVisibility(0);
            textView.setAlpha(0.2f);
            walletTextView.setAlpha(0.2f);
            cdnImageView.setAlpha(0.3f);
            imageView.setAlpha(1.0f);
        } else {
            textView3.setVisibility(8);
            textView.setAlpha(1.0f);
            walletTextView.setAlpha(1.0f);
            cdnImageView.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
        }
        return view;
    }
}
