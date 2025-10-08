package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class l3 extends BaseAdapter {

    /* renamed from: d */
    public final Context f170367d;

    /* renamed from: e */
    public List f170368e = new ArrayList();

    public l3(WalletCardSelectUI walletCardSelectUI, Context context) {
        this.f170367d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f170368e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (ElementQuery) this.f170368e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate = View.inflate(this.f170367d, R.layout.d5e, null);
        CheckedTextView checkedTextView = (CheckedTextView) viewInflate.findViewById(R.id.bt_);
        ElementQuery elementQuery = (ElementQuery) this.f170368e.get(i16);
        String str = elementQuery.f169616e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(elementQuery.f169633y)) {
            checkedTextView.setEnabled(true);
        } else {
            str = str + "[" + elementQuery.f169633y + "]";
            checkedTextView.setEnabled(false);
        }
        checkedTextView.setText(str);
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        return com.tencent.mm.sdk.platformtools.x8.K0(((ElementQuery) this.f170368e.get(i16)).f169633y);
    }
}
