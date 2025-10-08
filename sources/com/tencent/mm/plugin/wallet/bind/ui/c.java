package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.r1;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.w1;
import rg0.j1;

/* loaded from: classes10.dex */
public class c extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f168599d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f168600e;

    /* renamed from: f, reason: collision with root package name */
    public int f168601f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.wallet_core.utils.m f168602g;

    /* renamed from: h, reason: collision with root package name */
    public List f168603h;

    static {
        w9.a(R.string.fyh);
        w9.a(R.string.fyh);
        w9.a(R.string.fyh);
        w9.a(R.string.fyh);
        w9.a(R.string.fyh);
        w9.a(R.string.fyh);
    }

    public c(Context context, ArrayList arrayList) {
        this.f168599d = context;
        this.f168600e = arrayList;
        com.tencent.mm.plugin.wallet_core.utils.m mVar = new com.tencent.mm.plugin.wallet_core.utils.m();
        this.f168602g = mVar;
        mVar.c(context, this.f168600e);
        d();
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bankcard getItem(int i16) {
        if (i16 < 0 || i16 >= this.f168601f) {
            return null;
        }
        return (Bankcard) this.f168600e.get(i16);
    }

    public void c(ArrayList arrayList) {
        this.f168600e = arrayList;
        if (arrayList != null) {
            this.f168601f = arrayList.size();
        } else {
            this.f168601f = 0;
        }
        if (this.f168601f > 0) {
            this.f168602g.c(this.f168599d, this.f168600e);
        }
        d();
    }

    public final void d() {
        j1.i();
        this.f168603h = x8.P1(((String) j1.u().d().m(y2.USERINFO_WALLET_BANKCARD_SERIAL_STRING_SYNC, "")).split(","));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f168601f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        Bankcard item = getItem(i16);
        if (item == null) {
            return 4;
        }
        if (item.field_bankcardState == 9) {
            return item.field_wxcreditState == 0 ? 2 : 3;
        }
        if (item.L0() && "CITIC_CREDIT".equals(item.field_bankcardType)) {
            return 5;
        }
        if (item.J0()) {
            return 6;
        }
        return (!item.G0() || w1.J()) ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Throwable {
        boolean z16;
        b bVar;
        b bVar2;
        b bVar3;
        Bankcard item = getItem(i16);
        if (item == null) {
            return view;
        }
        int itemViewType = getItemViewType(i16);
        List list = this.f168603h;
        if (list == null || ((ArrayList) list).isEmpty()) {
            z16 = false;
        } else {
            Iterator it = ((ArrayList) this.f168603h).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(item.field_bindSerial)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        Context context = this.f168599d;
        switch (itemViewType) {
            case 2:
                if (view == null || view.getTag() == null) {
                    view = View.inflate(context, R.layout.d5n, null);
                    bVar = new b(this);
                    bVar.f168593e = (ImageView) view.findViewById(R.id.ad_);
                    bVar.f168589a = (TextView) view.findViewById(R.id.adf);
                    bVar.f168595g = (TextView) view.findViewById(R.id.k9r);
                    view.setTag(bVar);
                } else {
                    bVar = (b) view.getTag();
                }
                bVar.f168589a.setText(context.getString(R.string.kmw, item.field_bankName));
                if (!d.a(item)) {
                    bVar.f168595g.setVisibility(8);
                    break;
                } else {
                    bVar.f168595g.setVisibility(0);
                    break;
                }
            case 3:
                if (view == null || view.getTag() == null) {
                    view = View.inflate(context, R.layout.d5p, null);
                    b bVar4 = new b(this);
                    bVar4.f168593e = (ImageView) view.findViewById(R.id.ad_);
                    bVar4.f168589a = (TextView) view.findViewById(R.id.adf);
                    bVar4.f168594f = (TextView) view.findViewById(R.id.aed);
                    view.setTag(bVar4);
                    bVar2 = bVar4;
                } else {
                    bVar2 = (b) view.getTag();
                }
                int i17 = item.field_wxcreditState;
                if (i17 == 1) {
                    bVar2.f168594f.setBackgroundResource(R.drawable.chm);
                    bVar2.f168594f.setVisibility(0);
                } else if (i17 != 3) {
                    bVar2.f168594f.setVisibility(8);
                } else {
                    bVar2.f168594f.setBackgroundResource(R.drawable.chd);
                    bVar2.f168594f.setVisibility(0);
                }
                bVar2.f168589a.setText(item.field_bankName);
                this.f168602g.e(context, item, bVar2.f168593e);
                break;
            case 6:
                if (view == null || view.getTag() == null) {
                    view = View.inflate(context, R.layout.d5i, null);
                    b bVar5 = new b(this);
                    bVar5.f168593e = (ImageView) view.findViewById(R.id.ad_);
                    bVar5.f168589a = (TextView) view.findViewById(R.id.adf);
                    bVar5.f168590b = (TextView) view.findViewById(R.id.aex);
                    bVar5.f168594f = (TextView) view.findViewById(R.id.aed);
                    bVar5.f168596h = (WalletTextView) view.findViewById(R.id.pam);
                    bVar5.f168592d = (ImageView) view.findViewById(R.id.aen);
                    bVar5.f168597i = (TextView) view.findViewById(R.id.pan);
                    bVar5.f168591c = (ViewGroup) view.findViewById(R.id.pap);
                    view.setTag(bVar5);
                    bVar3 = bVar5;
                } else {
                    bVar3 = (b) view.getTag();
                }
                bVar3.f168593e.setImageDrawable(fv4.a.e(context.getResources(), R.raw.honey_pay_bank_logo, 0.0f));
                if ((bVar3.f168593e instanceof CdnImageView) && !x8.K0(item.f169545b3)) {
                    ((CdnImageView) bVar3.f168593e).setUseSdcardCache(true);
                    ((CdnImageView) bVar3.f168593e).setImgSavedPath(uf4.b.f372634a);
                    ((CdnImageView) bVar3.f168593e).b(item.f169545b3, 0, 0, R.raw.honey_pay_bank_logo);
                }
                String strK = r1.K(r1.z(item.X2), 10);
                TextView textView = bVar3.f168589a;
                x90.x xVar = (x90.x) n0.c(x90.x.class);
                float textSize = bVar3.f168589a.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strK, textSize));
                bVar3.f168590b.setText(item.f169544a3);
                if (item.Y2 == 0) {
                    String string = r1.i("" + item.W2, "100", 2, RoundingMode.HALF_UP).toString();
                    bVar3.f168596h.setPrefix(c2.b());
                    bVar3.f168596h.setText(string);
                    bVar3.f168596h.setTextSize(1, 30.0f);
                    bVar3.f168596h.setVisibility(0);
                    bVar3.f168597i.setVisibility(0);
                } else {
                    bVar3.f168596h.setVisibility(4);
                    bVar3.f168597i.setVisibility(4);
                }
                if (oj.C()) {
                    bVar3.f168591c.setBackgroundResource(R.drawable.chi);
                    bVar3.f168592d.setImageResource(R.raw.honey_pay_input_logo_dm);
                }
                view.postDelayed(new a(this, bVar3, view), 50L);
                break;
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 7;
    }
}
