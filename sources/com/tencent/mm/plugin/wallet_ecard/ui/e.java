package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.qc;

/* loaded from: classes10.dex */
public class e extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ WalletECardBindCardListUI f171003d;

    public e(WalletECardBindCardListUI walletECardBindCardListUI, a aVar) {
        this.f171003d = walletECardBindCardListUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f171003d.f170975g).size() + 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        WalletECardBindCardListUI walletECardBindCardListUI = this.f171003d;
        if (i16 < ((ArrayList) walletECardBindCardListUI.f170975g).size()) {
            return ((ArrayList) walletECardBindCardListUI.f170975g).get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return i16 >= ((ArrayList) this.f171003d.f170975g).size() ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i16);
        WalletECardBindCardListUI walletECardBindCardListUI = this.f171003d;
        if (itemViewType == 1) {
            if (view == null) {
                view = LayoutInflater.from(walletECardBindCardListUI.getContext()).inflate(R.layout.a4w, viewGroup, false);
                view.setTag(new c(walletECardBindCardListUI, view));
            }
            ((c) view.getTag()).f171002a.setText(R.string.bt0);
        } else {
            if (view == null) {
                view = LayoutInflater.from(walletECardBindCardListUI.getContext()).inflate(R.layout.a4v, viewGroup, false);
                view.setTag(new f(walletECardBindCardListUI, view));
            }
            d dVar = (d) view.getTag();
            qc qcVar = (qc) getItem(i16);
            f fVar = (f) dVar;
            if (qcVar != null) {
                CdnImageView cdnImageView = fVar.f171004a;
                cdnImageView.setRoundCorner(true);
                cdnImageView.setUrl(qcVar.f408186m);
                String str = String.format("%s %s(%s)", qcVar.f408180d, qcVar.f408182f, qcVar.f408184h);
                TextView textView = fVar.f171005b;
                textView.setText(str);
                boolean zK0 = x8.K0(qcVar.f408188o);
                TextView textView2 = fVar.f171006c;
                if (zK0) {
                    textView2.setText(String.format("%s", qcVar.f408183g));
                } else {
                    textView2.setText(String.format("%s\uff0c%s", qcVar.f408183g, qcVar.f408188o));
                }
                boolean z16 = qcVar.f408187n;
                WalletECardBindCardListUI walletECardBindCardListUI2 = fVar.f171007d;
                if (z16) {
                    m2.j("MicroMsg.WalletECardBindCardListUI", "disable card: %s", qcVar.f408180d);
                    view.setEnabled(false);
                    textView.setTextColor(walletECardBindCardListUI2.getResources().getColor(R.color.vk));
                    textView2.setTextColor(walletECardBindCardListUI2.getResources().getColor(R.color.vk));
                } else {
                    view.setEnabled(true);
                    textView.setTextColor(walletECardBindCardListUI2.getResources().getColor(R.color.a0c));
                    textView2.setTextColor(walletECardBindCardListUI2.getResources().getColor(R.color.a09));
                }
            } else {
                fVar.getClass();
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        qc qcVar = (qc) getItem(i16);
        return qcVar != null ? !qcVar.f408187n : super.isEnabled(i16);
    }
}
