package sz0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.dw2;
import wq4.xi4;

/* loaded from: classes8.dex */
public class c0 extends BaseAdapter {

    /* renamed from: d */
    public final LayoutInflater f359713d;

    /* renamed from: e */
    public LinkedList f359714e;

    /* renamed from: f */
    public LinkedList f359715f;

    /* renamed from: g */
    public boolean f359716g;

    /* renamed from: h */
    public boolean[] f359717h;

    public c0(LayoutInflater layoutInflater) {
        this.f359713d = layoutInflater;
    }

    public String[] a() {
        int i16 = 0;
        for (boolean z16 : this.f359717h) {
            if (z16) {
                i16++;
            }
        }
        String[] strArr = new String[i16];
        int i17 = 0;
        for (int i18 = 0; i18 < this.f359714e.size(); i18++) {
            if (this.f359717h[i18]) {
                strArr[i17] = ((xi4) this.f359714e.get(i18)).f414361h;
                i17++;
            }
        }
        return strArr;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f359716g) {
            LinkedList linkedList = this.f359715f;
            if (linkedList == null) {
                return 0;
            }
            return linkedList.size();
        }
        LinkedList linkedList2 = this.f359714e;
        if (linkedList2 != null) {
            return linkedList2.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f359716g ? this.f359715f.get(i16) : this.f359714e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b0 b0Var;
        String[] strArrSplit;
        b0 b0Var2;
        boolean z16 = this.f359716g;
        LayoutInflater layoutInflater = this.f359713d;
        if (z16) {
            dw2 dw2Var = (dw2) this.f359715f.get(i16);
            if (view == null || ((b0) view.getTag()).f359709f != 2) {
                view = layoutInflater.inflate(R.layout.ble, viewGroup, false);
                b0Var2 = new b0();
                b0Var2.f359709f = 2;
                b0Var2.f359704a = (TextView) view.findViewById(R.id.ldd);
                view.setTag(b0Var2);
            } else {
                b0Var2 = (b0) view.getTag();
            }
            b0Var2.f359704a.setText(dw2Var.f397703e);
            return view;
        }
        xi4 xi4Var = (xi4) this.f359714e.get(i16);
        if (view == null || ((b0) view.getTag()).f359709f != 1) {
            view = layoutInflater.inflate(R.layout.bld, viewGroup, false);
            b0Var = new b0();
            b0Var.f359709f = 1;
            b0Var.f359705b = (TextView) view.findViewById(R.id.hfd);
            b0Var.f359706c = (TextView) view.findViewById(R.id.hfb);
            b0Var.f359708e = (CheckBox) view.findViewById(R.id.hfe);
            b0Var.f359707d = (TextView) view.findViewById(R.id.hf0);
            view.setTag(b0Var);
        } else {
            b0Var = (b0) view.getTag();
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        if (nz0.k.ma().e0(xi4Var.f414361h)) {
            b0Var.f359707d.setVisibility(0);
        } else {
            b0Var.f359707d.setVisibility(8);
        }
        TextView textView = b0Var.f359705b;
        String string = xi4Var.f414360g;
        String str = "";
        if ((string == null || string.length() <= 0) && (((string = xi4Var.f414358e) == null || string.length() <= 0) && (((string = new rj.v(xi4Var.f414357d).toString()) == null || string.length() <= 0) && ((string = xi4Var.f414359f) == null || string.length() <= 0)))) {
            string = "";
        }
        textView.setText(string);
        TextView textView2 = b0Var.f359706c;
        int i17 = xi4Var.f414362i;
        if (i17 == 0 || i17 == 2) {
            str = xi4Var.f414361h;
        } else if (i17 == 1) {
            String str2 = xi4Var.f414361h;
            if (!x8.K0(str2) && (strArrSplit = str2.split("@")) != null && strArrSplit.length >= 2 && !x8.K0(strArrSplit[0])) {
                str = "@" + strArrSplit[0];
            }
        }
        textView2.setText(str);
        b0Var.f359708e.setChecked(this.f359717h[i16]);
        return view;
    }
}
