package cz4;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import nt0.n8;

/* loaded from: classes7.dex */
public final class i1 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r */
    public xy4.n f207148r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final String J3(i1 i1Var, Context context, i8 i8Var, rn0.q qVar, boolean z16, int i16) throws Resources.NotFoundException {
        String strV0;
        String string;
        String string2;
        String string3;
        i1Var.getClass();
        if (qVar == null || i8Var == null || context == null) {
            return "";
        }
        if (i16 != 1) {
            if (i16 == 3) {
                if (i1Var.L3()) {
                    String string4 = i1Var.getActivity().getString(R.string.b2k);
                    kotlin.jvm.internal.o.d(string4);
                    return string4;
                }
                if (!z16) {
                    string = i1Var.getActivity().getString(R.string.b2m);
                } else if (x8.K0(qVar.U1)) {
                    string = a3.f181960a.getString(R.string.b2l);
                } else {
                    string = a3.f181960a.getString(R.string.b2l) + '-' + qVar.U1;
                }
                kotlin.jvm.internal.o.d(string);
                return string;
            }
            if (i16 == 4) {
                if (i1Var.L3()) {
                    String string5 = i1Var.getActivity().getString(R.string.b37);
                    kotlin.jvm.internal.o.d(string5);
                    return string5;
                }
                if (!z16) {
                    string2 = i1Var.getActivity().getString(R.string.b38);
                } else if (x8.K0(qVar.U1)) {
                    string2 = i1Var.getActivity().getString(R.string.b39);
                } else {
                    string2 = i1Var.getActivity().getString(R.string.b39) + '-' + qVar.U1;
                }
                kotlin.jvm.internal.o.d(string2);
                return string2;
            }
            if (i16 == 5) {
                if (i1Var.L3()) {
                    String string6 = i1Var.getActivity().getString(R.string.b2r);
                    kotlin.jvm.internal.o.d(string6);
                    return string6;
                }
                if (!z16) {
                    string3 = i1Var.getActivity().getString(R.string.b2q);
                } else if (x8.K0(qVar.U1)) {
                    string3 = i1Var.getActivity().getString(R.string.b2p);
                } else {
                    string3 = i1Var.getActivity().getString(R.string.b2p) + '-' + qVar.U1;
                }
                kotlin.jvm.internal.o.d(string3);
                return string3;
            }
            if (i16 == 6) {
                String string7 = context.getResources().getString(R.string.b2n);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                return string7;
            }
            if (i16 != 7) {
                String description = qVar.f347427g;
                kotlin.jvm.internal.o.f(description, "description");
                return description;
            }
        }
        d3 d3VarF0 = ((o3) n8.b().r()).f0(i8Var.V0());
        if (d3VarF0 != null) {
            strV0 = d3VarF0.l2();
            kotlin.jvm.internal.o.d(strV0);
        } else {
            strV0 = i8Var.V0();
            kotlin.jvm.internal.o.d(strV0);
        }
        if (i1Var.L3()) {
            String string8 = i1Var.getActivity().getString(R.string.b30);
            kotlin.jvm.internal.o.d(string8);
            return string8;
        }
        String string9 = z16 ? x8.K0(qVar.U1) ? i8Var.J0() != 1 ? i1Var.getActivity().getString(R.string.b36) : i1Var.getActivity().getString(R.string.b34, strV0) : qVar.U1 : i1Var.getActivity().getString(R.string.b2m);
        kotlin.jvm.internal.o.d(string9);
        return string9;
    }

    public static final int K3(i1 i1Var, Context context, i8 i8Var, rn0.q qVar, boolean z16, int i16) {
        i1Var.getClass();
        if (qVar != null && i8Var != null && context != null && i16 != 1) {
            if (i16 != 3) {
                if (i16 == 4) {
                    return R.raw.c2c_remittance_rejected_icon;
                }
                if (i16 != 5) {
                    if (i16 == 6) {
                        return R.raw.c2c_remittance_cancle_icon;
                    }
                }
            }
            return R.raw.c2c_remittance_received_icon;
        }
        return R.raw.c2c_remittance_icon;
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        G3();
        bz4.a.d(bz4.a.f18829a, 5, 0, 0, 6, null);
        E3(this.f207066o, item.f440592d);
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemPayUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.fgv), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207148r == null) {
            this.f207148r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207148r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public final boolean L3() {
        return d3.E4(this.f207066o) || d3.h4(this.f207066o);
    }

    public boolean M3(int i16) {
        return x8.D1("1001", 0) == i16 || x8.D1("1002", 0) == i16 || x8.D1("1005", 0) == i16 || 419430449 == i16;
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new b2(viewInflate);
    }

    @Override // xy4.q
    public int getCount() {
        return this.f207064m.size();
    }

    @Override // xy4.q
    public yy4.f getItem(int i16) {
        Object obj = this.f207064m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (yy4.f) obj;
    }

    @Override // xy4.q
    public void t0(xy4.k holder, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        b2 b2Var = (b2) holder;
        yy4.g gVar = (yy4.g) getItem(i16);
        boolean zK0 = x8.K0(gVar.f440599k);
        TextView textView = b2Var.f207077n;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            String str = gVar.f440599k;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        int iB = is4.a.b(getActivity(), 6);
        ImageView imageView = b2Var.f207076m;
        imageView.setPadding(iB, iB, iB, iB);
        imageView.setImageResource(gVar.f440598j);
        imageView.setBackgroundColor(gVar.f440600l);
    }
}
