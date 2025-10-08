package oz2;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r2 extends BaseAdapter {

    /* renamed from: d */
    public final Context f323419d;

    /* renamed from: e */
    public String f323420e;

    /* renamed from: f */
    public ArrayList f323421f = new ArrayList();

    /* renamed from: g */
    public final SparseArray f323422g = new SparseArray();

    public r2(Context context) {
        this.f323419d = context;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public String getItem(int i16) {
        if (this.f323421f == null || i16 >= getCount()) {
            return null;
        }
        return (String) this.f323421f.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f323421f;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        w4 w4Var;
        Context context = this.f323419d;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(context).inflate(R.layout.a2c, viewGroup, false);
            w4Var = new w4(view);
            view.setTag(w4Var);
        } else {
            w4Var = (w4) view.getTag();
        }
        MMTextView mMTextView = w4Var.f323463d;
        String item = getItem(i16);
        boolean z16 = x8.f182599a;
        if (item == null) {
            item = "";
        }
        int textSize = (int) w4Var.f323463d.getTextSize();
        int iHashCode = item.hashCode();
        SparseArray sparseArray = this.f323422g;
        SpannableString spannableString = (SpannableString) sparseArray.get(iHashCode);
        if (spannableString == null) {
            spannableString = new SpannableString(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, item, textSize));
            int iIndexOf = item.indexOf(this.f323420e);
            if (iIndexOf == -1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelSearchAdapter", "hight light %s error.", item);
            } else {
                int length = this.f323420e.length() + iIndexOf;
                spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aaq)), iIndexOf, length, 33);
                spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
                sparseArray.put(iHashCode, spannableString);
            }
        }
        mMTextView.setText(spannableString);
        return view;
    }
}
