package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.view.FavourLayout;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class o3 extends BaseAdapter {

    /* renamed from: d */
    public final Context f170516d;

    /* renamed from: e */
    public ArrayList f170517e;

    /* renamed from: f */
    public final int f170518f;

    /* renamed from: g */
    public final Orders f170519g;

    /* renamed from: i */
    public final com.tencent.mm.plugin.wallet_core.utils.m f170521i;

    /* renamed from: n */
    public final boolean f170523n;

    /* renamed from: h */
    public String f170520h = "";

    /* renamed from: m */
    public boolean f170522m = true;

    public o3(Context context, ArrayList arrayList, int i16, Orders orders) {
        this.f170519g = null;
        this.f170523n = false;
        this.f170516d = context;
        this.f170517e = arrayList;
        this.f170518f = i16;
        this.f170519g = orders;
        com.tencent.mm.plugin.wallet_core.utils.m mVar = new com.tencent.mm.plugin.wallet_core.utils.m();
        this.f170521i = mVar;
        mVar.c(context, this.f170517e);
        if (orders == null || orders.T != 1) {
            return;
        }
        this.f170523n = true;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Bankcard getItem(int i16) {
        if (this.f170523n) {
            return (Bankcard) this.f170517e.get(i16);
        }
        int count = getCount();
        Orders orders = this.f170519g;
        if (orders == null || !orders.G.equals("CFT")) {
            count--;
        }
        if (i16 < count) {
            return (Bankcard) this.f170517e.get(i16);
        }
        return null;
    }

    public void c(ArrayList arrayList, boolean z16) {
        if (arrayList == null) {
            this.f170517e = new ArrayList();
        } else {
            this.f170517e = arrayList;
        }
        this.f170522m = z16;
        if (this.f170517e.size() > 0) {
            this.f170521i.c(this.f170516d, this.f170517e);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f170523n) {
            ArrayList arrayList = this.f170517e;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }
        Orders orders = this.f170519g;
        int i16 = (orders == null || !orders.G.equals("CFT")) ? 1 : 0;
        ArrayList arrayList2 = this.f170517e;
        return arrayList2 != null ? i16 + arrayList2.size() : i16;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Throwable {
        n3 n3Var;
        me4.j0 j0Var;
        me4.a aVar;
        me4.j0 j0Var2;
        me4.a aVar2;
        me4.v0 v0Var;
        if (view == null) {
            view = View.inflate(this.f170516d, R.layout.d5x, null);
            n3Var = new n3(this);
            n3Var.f170472a = (TextView) view.findViewById(R.id.obc);
            n3Var.f170473b = (TextView) view.findViewById(R.id.ns9);
            n3Var.f170475d = (CdnImageView) view.findViewById(R.id.ad_);
            n3Var.f170474c = (FavourLayout) view.findViewById(R.id.dy3);
            n3Var.f170476e = view.findViewById(R.id.pgs);
            n3Var.f170477f = (ImageView) view.findViewById(R.id.aer);
            n3Var.f170478g = (ImageView) view.findViewById(R.id.k7j);
            n3Var.f170473b.setText("");
            view.setTag(n3Var);
        } else {
            n3Var = (n3) view.getTag();
        }
        if (i16 == getCount() - 1) {
            ViewGroup.LayoutParams layoutParams = n3Var.f170476e.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = 0;
                layoutParams2.bottomMargin = is4.a.b(this.f170516d, 16);
                n3Var.f170476e.setLayoutParams(layoutParams);
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = n3Var.f170476e.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.leftMargin = is4.a.b(this.f170516d, 40);
                layoutParams4.bottomMargin = 0;
                n3Var.f170476e.setLayoutParams(layoutParams3);
            }
        }
        n3Var.f170473b.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.tk));
        n3Var.f170474c.setVisibility(8);
        Bankcard item = getItem(i16);
        if (item == null) {
            n3Var.f170473b.setVisibility(8);
            n3Var.f170472a.setText(R.string.kv1);
            n3Var.f170475d.setVisibility(8);
            n3Var.f170478g.setVisibility(0);
            LinkedList<String> linkedList = new LinkedList<>();
            Orders orders = this.f170519g;
            if (orders != null && (j0Var2 = orders.N) != null && (aVar2 = j0Var2.f304563u) != null && (v0Var = aVar2.f304470e) != null) {
                Iterator it = v0Var.f304604d.iterator();
                while (it.hasNext()) {
                    linkedList.add(((me4.w0) it.next()).f304605d);
                }
            }
            if (this.f170522m && linkedList.size() > 0) {
                n3Var.f170474c.setVisibility(0);
                n3Var.f170473b.setVisibility(8);
                n3Var.f170474c.setWording(linkedList);
            }
        } else {
            n3Var.f170475d.setVisibility(0);
            n3Var.f170478g.setVisibility(8);
            n3Var.f170473b.setVisibility(0);
            n3Var.f170473b.setText("");
            if (item.J0()) {
                TextView textView = n3Var.f170472a;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = this.f170516d;
                String str = item.field_desc;
                float textSize = n3Var.f170472a.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
            } else {
                n3Var.f170472a.setText(item.field_desc);
            }
            if (item.E0()) {
                Bankcard bankcard = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345170h;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(bankcard.I2)) {
                    n3Var.f170472a.setText(bankcard.I2);
                } else if (bankcard.H2 >= 0.0d) {
                    n3Var.f170472a.setText(this.f170516d.getString(nt0.w1.J() ? R.string.kjr : R.string.kjq, com.tencent.mm.wallet_core.ui.r1.m(bankcard.H2)));
                } else {
                    n3Var.f170472a.setText(this.f170516d.getText(R.string.kmq));
                }
            } else if (item.K0()) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(item.I2)) {
                    double d16 = item.H2;
                    if (d16 >= 0.0d) {
                        n3Var.f170472a.setText(this.f170516d.getString(R.string.kow, com.tencent.mm.wallet_core.ui.r1.m(d16)));
                    } else {
                        n3Var.f170472a.setText(this.f170516d.getText(R.string.kmq));
                    }
                } else {
                    n3Var.f170472a.setText(item.I2);
                }
            }
            n3Var.f170473b.setVisibility(0);
            switch (item.y0(this.f170518f, this.f170519g)) {
                case 1:
                    n3Var.f170473b.setText(R.string.kv4);
                    break;
                case 2:
                    n3Var.f170473b.setText(R.string.kv_);
                    break;
                case 3:
                    n3Var.f170473b.setText(R.string.kve);
                    break;
                case 4:
                    n3Var.f170473b.setText(R.string.kv6);
                    break;
                case 5:
                    n3Var.f170473b.setText(R.string.kv2);
                    break;
                case 6:
                    n3Var.f170473b.setText(R.string.kv8);
                    break;
                case 7:
                    n3Var.f170473b.setText(R.string.kvc);
                    break;
                case 8:
                    n3Var.f170473b.setText(item.field_forbidWord);
                    break;
                default:
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(item.field_tips)) {
                        n3Var.f170473b.setText(item.field_tips);
                        break;
                    } else {
                        n3Var.f170473b.setVisibility(8);
                        break;
                    }
            }
            String string = n3Var.f170473b.getText().toString();
            n3Var.f170472a.setTextColor(this.f170516d.getResources().getColor(R.color.a0c));
            if (!isEnabled(i16)) {
                n3Var.f170472a.setTextColor(this.f170516d.getResources().getColor(R.color.tk));
            }
            String str2 = this.f170520h;
            if (str2 == null || !str2.equalsIgnoreCase(item.field_bindSerial)) {
                n3Var.f170477f.setVisibility(8);
            } else {
                n3Var.f170477f.setVisibility(0);
            }
            n3Var.f170475d.setTag(R.id.pbo, null);
            n3Var.f170475d.setTag(null);
            n3Var.f170475d.setImageDrawable(null);
            n3Var.f170473b.setOnClickListener(null);
            if (item.E0()) {
                com.tencent.mm.plugin.wallet_core.utils.m mVar = this.f170521i;
                CdnImageView cdnImageView = n3Var.f170475d;
                mVar.getClass();
                if (cdnImageView != null) {
                    cdnImageView.setTag(R.id.pbo, null);
                    cdnImageView.setImageResource(R.drawable.ch9);
                }
            } else if (item.K0()) {
                this.f170521i.f(item, n3Var.f170475d);
            } else if (item.J0()) {
                n3Var.f170475d.setImageDrawable(fv4.a.e(com.tencent.mm.sdk.platformtools.a3.f181964e, R.raw.honey_pay_bank_logo, 0.0f));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(item.f169545b3)) {
                    n3Var.f170475d.setUseSdcardCache(true);
                    n3Var.f170475d.setImgSavedPath(uf4.b.f372634a);
                    n3Var.f170475d.b(item.f169545b3, 0, 0, R.raw.honey_pay_bank_logo);
                }
            } else {
                this.f170521i.e(this.f170516d, item, n3Var.f170475d);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(item.field_forbid_title) && !com.tencent.mm.sdk.platformtools.x8.K0(item.field_forbid_url)) {
                String str3 = string + "  ";
                SpannableString spannableString = new SpannableString(str3 + item.field_forbid_title);
                n3Var.f170473b.setOnClickListener(new m3(this));
                spannableString.setSpan(new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.a_t)), str3.length(), str3.length() + item.field_forbid_title.length(), 34);
                n3Var.f170473b.setText(spannableString);
                n3Var.f170473b.setTag(item.field_forbid_url);
            } else if (this.f170522m && com.tencent.mm.sdk.platformtools.x8.K0(item.field_forbidWord) && com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                LinkedList<String> linkedList2 = new LinkedList<>();
                Orders orders2 = this.f170519g;
                if (orders2 != null && (j0Var = orders2.N) != null && (aVar = j0Var.f304563u) != null) {
                    Iterator it5 = aVar.f304469d.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            me4.c cVar = (me4.c) it5.next();
                            if (cVar.f304501d.equals(item.field_bindSerial)) {
                                Iterator it6 = cVar.f304502e.iterator();
                                while (it6.hasNext()) {
                                    linkedList2.add(((me4.d) it6.next()).f304503d);
                                }
                            }
                        }
                    }
                }
                if (linkedList2.size() > 0) {
                    n3Var.f170474c.setVisibility(0);
                    n3Var.f170473b.setVisibility(8);
                    n3Var.f170474c.setWording(linkedList2);
                }
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        Bankcard item = getItem(i16);
        return item == null || item.y0(this.f170518f, this.f170519g) == 0;
    }
}
