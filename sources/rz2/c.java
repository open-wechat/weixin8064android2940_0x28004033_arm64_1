package rz2;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.MMTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kz2.r;
import oz2.w4;
import x90.x;

/* loaded from: classes10.dex */
public class c extends c2 {

    /* renamed from: d */
    public ArrayList f351148d;

    /* renamed from: i */
    public final Context f351153i;

    /* renamed from: q */
    public boolean f351158q;

    /* renamed from: r */
    public boolean f351159r;

    /* renamed from: e */
    public final List f351149e = new LinkedList();

    /* renamed from: f */
    public final List f351150f = new LinkedList();

    /* renamed from: g */
    public List f351151g = new LinkedList();

    /* renamed from: h */
    public final List f351152h = new LinkedList();

    /* renamed from: m */
    public int f351154m = 0;

    /* renamed from: n */
    public ArrayList f351155n = null;

    /* renamed from: o */
    public final Map f351156o = new HashMap();

    /* renamed from: p */
    public String f351157p = "";

    /* renamed from: s */
    public boolean f351160s = true;

    /* renamed from: t */
    public b f351161t = null;

    /* renamed from: u */
    public final SparseArray f351162u = new SparseArray();

    public c(Context context) {
        this.f351153i = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f351148d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        w4 w4Var = (w4) h3Var;
        com.tencent.mm.storage.h3 h3VarV = v(i16);
        MMTextView mMTextView = w4Var.f323463d;
        String str = h3VarV.field_labelName;
        Context context = this.f351153i;
        int iH = is4.a.h(context, R.dimen.ia);
        int iHashCode = str.hashCode();
        SparseArray sparseArray = this.f351162u;
        SpannableString spannableString = (SpannableString) sparseArray.get(iHashCode);
        if (spannableString == null) {
            spannableString = new SpannableString(((w90.e) ((x) n0.c(x.class))).Ia(context, str, iH));
            int iIndexOf = str.indexOf(this.f351157p);
            if (iIndexOf != -1) {
                int length = this.f351157p.length() + iIndexOf;
                spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aaq)), iIndexOf, length, 33);
                spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
                sparseArray.put(iHashCode, spannableString);
            }
        }
        mMTextView.setText(spannableString);
        String strValueOf = String.valueOf(h3VarV.field_labelID);
        a aVar = new a(this, strValueOf, h3VarV, w4Var, i16);
        View view = w4Var.f323465f;
        view.setOnClickListener(aVar);
        view.setOnTouchListener(null);
        w4Var.f323467h.setVisibility(8);
        int i17 = this.f351154m;
        CheckBox checkBox = w4Var.f323466g;
        if (i17 == 1) {
            checkBox.setVisibility(0);
        } else {
            checkBox.setVisibility(8);
        }
        boolean z16 = this.f351159r;
        TextView textView = w4Var.f323464e;
        if (z16) {
            textView.setVisibility(0);
            textView.setText(context.getResources().getString(R.string.g94, Integer.valueOf(w(strValueOf))));
        } else {
            textView.setVisibility(8);
        }
        if (this.f351151g.contains(strValueOf)) {
            checkBox.setEnabled(false);
            checkBox.setChecked(true);
        } else {
            checkBox.setEnabled(true);
            if (checkBox.getVisibility() == 0) {
                checkBox.setChecked(((LinkedList) this.f351149e).contains(strValueOf));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a2e, viewGroup, false);
        w4 w4Var = new w4(viewInflate);
        viewInflate.setTag(w4Var);
        return w4Var;
    }

    public com.tencent.mm.storage.h3 v(int i16) {
        ArrayList arrayList = this.f351148d;
        if (arrayList == null || i16 > arrayList.size()) {
            return null;
        }
        return (com.tencent.mm.storage.h3) this.f351148d.get(i16);
    }

    public int w(String str) {
        int i16;
        Map map = this.f351156o;
        Integer num = (Integer) ((HashMap) map).get(str);
        if (num != null) {
            return num.intValue();
        }
        ArrayList arrayListO2 = r.aa().o2(str);
        int i17 = 0;
        if (x8.L0(arrayListO2)) {
            i16 = 0;
        } else {
            int size = arrayListO2.size();
            Iterator it = arrayListO2.iterator();
            while (it.hasNext()) {
                if (d3.G3((String) it.next())) {
                    i17++;
                }
            }
            i16 = i17;
            i17 = size;
        }
        ((HashMap) map).put(str, Integer.valueOf(i17 - i16));
        return i17;
    }

    public void x(ArrayList arrayList) {
        if (arrayList == null) {
            this.f351148d = new ArrayList();
            notifyDataSetChanged();
            return;
        }
        List list = this.f351150f;
        if (((LinkedList) list).size() > 0) {
            List list2 = this.f351152h;
            ((LinkedList) list2).clear();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                com.tencent.mm.storage.h3 h3Var = (com.tencent.mm.storage.h3) arrayList.get(i16);
                if (((LinkedList) list).contains(String.valueOf(h3Var.field_labelID))) {
                    ((LinkedList) list2).add(String.valueOf(h3Var.field_labelID));
                }
            }
            List list3 = this.f351149e;
            ((LinkedList) list3).clear();
            ((LinkedList) list3).addAll(list2);
        }
        this.f351148d = arrayList;
        notifyDataSetChanged();
    }
}
