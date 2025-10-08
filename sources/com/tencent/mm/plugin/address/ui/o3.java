package com.tencent.mm.plugin.address.ui;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class o3 extends BaseAdapter {

    /* renamed from: d */
    public final WalletSelectAddrUI f70234d;

    /* renamed from: e */
    public List f70235e = new ArrayList();

    /* renamed from: f */
    public boolean f70236f = false;

    /* renamed from: g */
    public final /* synthetic */ WalletSelectAddrUI f70237g;

    public o3(WalletSelectAddrUI walletSelectAddrUI, WalletSelectAddrUI walletSelectAddrUI2) {
        this.f70237g = walletSelectAddrUI;
        this.f70234d = walletSelectAddrUI2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f70235e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (q01.b) this.f70235e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n3 n3Var = new n3(this);
        WalletSelectAddrUI walletSelectAddrUI = this.f70234d;
        WalletSelectAddrUI walletSelectAddrUI2 = this.f70237g;
        if (view == null) {
            view = View.inflate(walletSelectAddrUI, R.layout.d4z, null);
            n3Var.f70222a = (TextView) view.findViewById(R.id.sba);
            n3Var.f70223b = (TextView) view.findViewById(R.id.mn);
            n3Var.f70224c = (TextView) view.findViewById(R.id.mv);
            n3Var.f70225d = (TextView) view.findViewById(R.id.sb_);
            n3Var.f70226e = (WeImageView) view.findViewById(R.id.ptv);
            n3Var.f70227f = (WeImageView) view.findViewById(R.id.sb9);
            n3Var.f70228g = (FrameLayout) view.findViewById(R.id.s_z);
            n3Var.f70229h = (WeImageView) view.findViewById(R.id.sbf);
            if (walletSelectAddrUI2.f70138z) {
                view.setBackgroundResource(R.drawable.q5);
                n3Var.f70222a.setTextColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                n3Var.f70223b.setTextColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                n3Var.f70224c.setTextColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                n3Var.f70225d.setTextColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                n3Var.f70226e.setIconColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                n3Var.f70227f.setIconColor(walletSelectAddrUI2.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            view.setTag(n3Var);
        } else {
            n3Var = (n3) view.getTag();
        }
        q01.b bVar = (q01.b) this.f70235e.get(i16);
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.f332030f)) {
            sb6.append(bVar.f332030f);
        }
        if (!TextUtils.isEmpty(bVar.f332031g)) {
            sb6.append(" ");
            sb6.append(bVar.f332031g);
        }
        if (!TextUtils.isEmpty(bVar.f332032h)) {
            sb6.append(" ");
            sb6.append(bVar.f332032h);
        }
        if (!TextUtils.isEmpty(bVar.f332038q)) {
            sb6.append(" ");
            sb6.append(bVar.f332038q);
        }
        n3Var.f70222a.setText(sb6.toString());
        n3Var.f70223b.setText(bVar.f332034m);
        n3Var.f70224c.setText(bVar.f332035n);
        n3Var.f70225d.setText(bVar.f332036o);
        n3Var.f70226e.setOnClickListener(new j3(this, bVar));
        n3Var.f70227f.setOnClickListener(new k3(this, bVar));
        n3Var.f70228g.setOnClickListener(new l3(this));
        if (walletSelectAddrUI2.f70131s) {
            n3Var.f70226e.setVisibility(8);
        }
        if (walletSelectAddrUI2.getIntent().hasExtra("KEY_ITEM_SHOW_EDIT")) {
            if (walletSelectAddrUI2.getIntent().getBooleanExtra("KEY_ITEM_SHOW_EDIT", false)) {
                n3Var.f70227f.setVisibility(0);
            } else {
                n3Var.f70227f.setVisibility(8);
            }
        }
        if (walletSelectAddrUI2.getIntent().hasExtra("KEY_ITEM_SHOW_COPY")) {
            if (walletSelectAddrUI2.getIntent().getBooleanExtra("KEY_ITEM_SHOW_COPY", false)) {
                n3Var.f70226e.setVisibility(0);
            } else {
                n3Var.f70226e.setVisibility(8);
            }
        }
        if (this.f70236f) {
            q01.b bVar2 = walletSelectAddrUI.f70123h;
            if (bVar2 == null || bVar.f332028d != bVar2.f332028d) {
                n3Var.f70229h.setVisibility(4);
            } else {
                n3Var.f70229h.setVisibility(0);
            }
        } else {
            n3Var.f70229h.setVisibility(8);
        }
        return view;
    }
}
