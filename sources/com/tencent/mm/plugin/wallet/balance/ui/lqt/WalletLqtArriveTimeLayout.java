package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.za5;

/* loaded from: classes10.dex */
public class WalletLqtArriveTimeLayout extends LinearLayout {

    /* renamed from: d */
    public final List f167897d;

    /* renamed from: e */
    public final List f167898e;

    /* renamed from: f */
    public za5 f167899f;

    /* renamed from: g */
    public t f167900g;

    /* renamed from: h */
    public boolean f167901h;

    /* renamed from: i */
    public final View.OnClickListener f167902i;

    public WalletLqtArriveTimeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f167897d = new ArrayList();
        this.f167898e = new ArrayList();
        this.f167901h = false;
        this.f167902i = new s(this);
    }

    public final void a() {
        t tVar = this.f167900g;
        if (tVar != null) {
            k6 k6Var = (k6) tVar;
            k6Var.getClass();
            int i16 = WalletLqtSaveFetchUI.L1;
            k6Var.f168222a.Q6(true);
        }
    }

    public void b(List list, boolean z16) {
        this.f167901h = true;
        List list2 = this.f167897d;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        List list3 = this.f167898e;
        ((ArrayList) list3).clear();
        removeAllViews();
        setVisibility(0);
        if (list2 == null || ((ArrayList) list2).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) list2).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            za5 za5Var = (za5) it.next();
            View view = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.d73, (ViewGroup) this, false);
            u uVar = new u(null);
            uVar.f168370d = view;
            uVar.f168367a = (TextView) view.findViewById(R.id.ixh);
            uVar.f168368b = (TextView) view.findViewById(R.id.ixg);
            uVar.f168369c = (RadioButton) view.findViewById(R.id.ixj);
            uVar.f168367a.setText(za5Var.f415897e);
            if (x8.K0(za5Var.f415898f)) {
                uVar.f168368b.setVisibility(8);
            } else {
                uVar.f168368b.setText(za5Var.f415898f);
            }
            if (this.f167899f != null) {
                int i17 = this.f167899f.f415896d;
            }
            if (z16) {
                za5 za5Var2 = this.f167899f;
                if (za5Var2 != null && za5Var2.f415896d == za5Var.f415896d) {
                    uVar.f168369c.setChecked(true);
                }
            } else if (i16 == 0) {
                uVar.f168369c.setChecked(true);
                this.f167899f = za5Var;
            }
            uVar.f168371e = i16;
            view.setTag(uVar);
            view.setOnClickListener(this.f167902i);
            ((ArrayList) list3).add(new WeakReference(uVar));
            addView(view);
            i16++;
        }
    }

    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtArriveTimeLayout", "input money: %s", str);
        List list = this.f167897d;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.isEmpty()) {
                return;
            }
            this.f167899f = null;
            ArrayList arrayList2 = (ArrayList) this.f167898e;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() != null) {
                    ((u) weakReference.get()).f168369c.setEnabled(true);
                    ((u) weakReference.get()).f168369c.setChecked(false);
                }
            }
            int iK0 = com.tencent.mm.wallet_core.ui.r1.k0(str, "100");
            Iterator it5 = arrayList.iterator();
            int i16 = 0;
            while (it5.hasNext()) {
                za5 za5Var = (za5) it5.next();
                int i17 = za5Var.f415899g;
                if (i17 < 0 || iK0 <= i17) {
                    u uVar = (u) ((WeakReference) arrayList2.get(i16)).get();
                    if (uVar != null) {
                        uVar.f168369c.setEnabled(true);
                        uVar.f168367a.setEnabled(true);
                        uVar.f168368b.setEnabled(true);
                        uVar.f168370d.setEnabled(true);
                        if (this.f167899f == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtArriveTimeLayout", "auto select type: %s", Integer.valueOf(za5Var.f415896d));
                            uVar.f168369c.setChecked(true);
                            this.f167899f = za5Var;
                            a();
                            if (i16 > 0) {
                                uVar.f168367a.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.su));
                            } else {
                                uVar.f168367a.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColorStateList(R.color.a_z));
                            }
                        } else {
                            uVar.f168367a.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColorStateList(R.color.a_z));
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtArriveTimeLayout", "disable item: %s, %s", Integer.valueOf(i16), Integer.valueOf(za5Var.f415899g));
                    u uVar2 = (u) ((WeakReference) arrayList2.get(i16)).get();
                    if (uVar2 != null) {
                        uVar2.f168369c.setChecked(false);
                        uVar2.f168369c.setEnabled(false);
                        uVar2.f168367a.setEnabled(false);
                        uVar2.f168368b.setEnabled(false);
                        uVar2.f168370d.setEnabled(false);
                        this.f167899f = null;
                        a();
                    }
                }
                i16++;
            }
        }
    }

    public List<za5> getRedeemTypeList() {
        return this.f167897d;
    }

    public za5 getSelectRedeemType() {
        return this.f167899f;
    }

    public void setCallback(t tVar) {
        this.f167900g = tVar;
    }

    public WalletLqtArriveTimeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f167897d = new ArrayList();
        this.f167898e = new ArrayList();
        this.f167901h = false;
        this.f167902i = new s(this);
    }
}
