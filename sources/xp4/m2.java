package xp4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes7.dex */
public class m2 extends BaseAdapter {

    /* renamed from: d */
    public final Context f426056d;

    /* renamed from: e */
    public final List f426057e;

    /* renamed from: f */
    public final List f426058f;

    public m2(Context context, List list, List list2) {
        this.f426056d = context;
        this.f426057e = list2;
        this.f426058f = list;
    }

    public final l2 a(View view) {
        l2 l2Var = new l2(null);
        l2Var.f426034a = (ImageView) view.findViewById(R.id.bgw);
        l2Var.f426035b = (TextView) view.findViewById(R.id.bgz);
        view.setTag(l2Var);
        return l2Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f426057e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f426057e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l2 l2VarA;
        Context context = this.f426056d;
        if (view == null) {
            view = View.inflate(context, R.layout.sa, null);
            view.findViewById(R.id.bgw).setImportantForAccessibility(2);
            l2VarA = a(view);
        } else {
            l2VarA = (l2) view.getTag();
            if (l2VarA == null) {
                l2VarA = a(view);
            }
        }
        List list = this.f426057e;
        int size = list.size() % 4;
        if (i16 >= 0 && i16 < list.size()) {
            List list2 = this.f426058f;
            if (i16 < list2.size()) {
                l2VarA.f426034a.setVisibility(0);
                l2VarA.f426035b.setVisibility(0);
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(l2VarA.f426034a, (String) list2.get(i16));
                l2VarA.f426035b.setText((CharSequence) list.get(i16));
                l2VarA.f426035b.setText(((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, (CharSequence) list.get(i16)));
                if (list.size() <= 12 || i16 < list.size() - size) {
                    l2VarA.f426035b.setPadding(0, 0, 0, 0);
                } else {
                    l2VarA.f426035b.setPadding(0, 0, 0, is4.a.h(context, R.dimen.b4));
                }
            }
        }
        return view;
    }
}
