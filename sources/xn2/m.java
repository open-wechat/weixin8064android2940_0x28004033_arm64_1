package xn2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import java.util.List;
import qt1.r;
import rt.z;

/* loaded from: classes7.dex */
public class m extends BaseAdapter {

    /* renamed from: d */
    public final Context f425480d;

    /* renamed from: e */
    public final List f425481e;

    /* renamed from: f */
    public final List f425482f;

    public m(Context context, List list, List list2) {
        this.f425480d = context;
        this.f425481e = list2;
        this.f425482f = list;
    }

    public final l a(View view) {
        l lVar = new l(null);
        lVar.f425478a = (ImageView) view.findViewById(R.id.bgw);
        lVar.f425479b = (TextView) view.findViewById(R.id.bgz);
        view.setTag(lVar);
        return lVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f425481e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f425481e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l lVarA;
        Context context = this.f425480d;
        if (view == null) {
            view = View.inflate(context, R.layout.sa, null);
            lVarA = a(view);
        } else {
            lVarA = (l) view.getTag();
            if (lVarA == null) {
                lVarA = a(view);
            }
        }
        List list = this.f425481e;
        int size = list.size() % 4;
        if (i16 >= 0 && i16 < list.size()) {
            List list2 = this.f425482f;
            if (i16 < list2.size()) {
                lVarA.f425478a.setVisibility(0);
                lVarA.f425479b.setVisibility(0);
                ((w) ((z) n0.c(z.class))).aa(lVarA.f425478a, (String) list2.get(i16));
                lVarA.f425479b.setText((CharSequence) list.get(i16));
                lVarA.f425479b.setText(((nt1.b) ((r) n0.c(r.class))).da(context, (CharSequence) list.get(i16)));
                if (list.size() <= 12 || i16 < list.size() - size) {
                    lVarA.f425479b.setPadding(0, 0, 0, 0);
                } else {
                    lVarA.f425479b.setPadding(0, 0, 0, is4.a.h(context, R.dimen.b4));
                }
            }
        }
        return view;
    }
}
