package com.tencent.mm.plugin.exdevice.ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import wq4.ul3;

/* loaded from: classes10.dex */
public final class o0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f94050d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final wu0.g f94051e;

    /* renamed from: f, reason: collision with root package name */
    public final String f94052f;

    /* renamed from: g, reason: collision with root package name */
    public final s0 f94053g;

    /* renamed from: h, reason: collision with root package name */
    public final String f94054h;

    public o0(String str, s0 s0Var, String str2) {
        this.f94052f = str;
        this.f94053g = s0Var;
        this.f94054h = str2;
        wu0.f fVar = new wu0.f();
        fVar.f417296q = R.color.a48;
        this.f94051e = fVar.a();
    }

    public final int a(String str) {
        int i16 = 0;
        while (true) {
            List list = this.f94050d;
            if (i16 >= ((ArrayList) list).size()) {
                return -1;
            }
            if (((t0) ((ArrayList) list).get(i16)).b().compareTo(str) == 0) {
                return i16;
            }
            i16++;
        }
    }

    public final boolean c(t0 t0Var) {
        String str;
        ul3 ul3Var = t0Var.f94124f;
        if (ul3Var == null) {
            return false;
        }
        s0 s0Var = s0.SCAN_CATALOG;
        s0 s0Var2 = this.f94053g;
        if (s0Var2 == s0Var) {
            String str2 = ul3Var.f411715d;
            return str2 != null && str2.compareTo(this.f94052f) == 0 && (str = t0Var.f94124f.f411729u) != null && str.compareTo(this.f94054h) == 0;
        }
        if (s0Var2 == s0.SCAN_MY_DEVICE) {
            return ul3Var.f411731w != 0;
        }
        nh5.a.g(null, false);
        return false;
    }

    public boolean d(String str) {
        return str == null || str.length() == 0;
    }

    @Override // android.widget.Adapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public t0 getItem(int i16) {
        int i17 = -1;
        int i18 = 0;
        while (true) {
            List list = this.f94050d;
            if (i18 >= ((ArrayList) list).size()) {
                return null;
            }
            if (((t0) ((ArrayList) list).get(i18)).f94119a) {
                i17++;
            }
            if (i17 == i16) {
                return (t0) ((ArrayList) list).get(i18);
            }
            i18++;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int i16 = 0;
        int i17 = 0;
        while (true) {
            List list = this.f94050d;
            if (i16 >= ((ArrayList) list).size()) {
                return i17;
            }
            if (((t0) ((ArrayList) list).get(i16)).f94119a) {
                i17++;
            }
            i16++;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n0 n0Var;
        ul3 ul3Var;
        t0 item = getItem(i16);
        if (view == null) {
            n0 n0Var2 = new n0(null);
            View viewInflate = View.inflate(viewGroup.getContext(), R.layout.a9j, null);
            n0Var2.f94032a = (TextView) viewInflate.findViewById(R.id.k3h);
            n0Var2.f94033b = (ImageView) viewInflate.findViewById(R.id.h5u);
            viewInflate.setTag(n0Var2);
            n0Var = n0Var2;
            view = viewInflate;
        } else {
            n0Var = (n0) view.getTag();
        }
        if (item == null || (ul3Var = item.f94124f) == null) {
            nh5.a.g(null, false);
            return view;
        }
        p0 p0Var = item.f94120b;
        String strSubstring = "";
        if (p0Var == p0.CONNECT_PROTO_TYPE_BLUE) {
            q0 q0Var = item.f94121c;
            String str = q0Var.f94080a;
            String str2 = q0Var.f94081b;
            ul3 ul3Var2 = item.f94124f;
            String str3 = ul3Var2.f411727s;
            String str4 = ul3Var2.A;
            if (str4 == null || str4.length() < 4) {
                String str5 = item.f94121c.f94081b;
                if (str5 != null && str5.length() >= 4) {
                    String str6 = item.f94121c.f94081b;
                    strSubstring = str6.substring(str6.length() - 4, str6.length());
                }
            } else {
                strSubstring = str4.substring(str4.length() - 4, str4.length());
            }
            String str7 = item.f94124f.f411727s + " " + strSubstring;
            SpannableString spannableString = new SpannableString(str7);
            spannableString.setSpan(new ForegroundColorSpan(viewGroup.getContext().getResources().getColor(R.color.f36062tk)), item.f94124f.f411727s.length() + 1, str7.length(), 17);
            n0Var.f94032a.setText(spannableString);
        } else if (p0Var == p0.CONNECT_PROTO_TYPE_WIFI) {
            String str8 = ul3Var.A;
            if (str8 == null || str8.length() < 4) {
                String str9 = item.f94124f.f411717f;
                if (str9 != null && str9.length() >= 4) {
                    String str10 = item.f94124f.f411717f;
                    strSubstring = str10.substring(str10.length() - 4, str10.length());
                }
            } else {
                strSubstring = str8.substring(str8.length() - 4, str8.length());
            }
            String str11 = item.f94124f.f411727s + " " + strSubstring;
            SpannableString spannableString2 = new SpannableString(str11);
            spannableString2.setSpan(new ForegroundColorSpan(viewGroup.getContext().getResources().getColor(R.color.f36062tk)), item.f94124f.f411727s.length() + 1, str11.length(), 17);
            n0Var.f94032a.setText(spannableString2);
        } else {
            nh5.a.g(null, false);
        }
        String str12 = item.f94124f.f411725q;
        if (!d(str12)) {
            vu0.a.b().h(str12, n0Var.f94033b, this.f94051e);
        }
        return view;
    }
}
