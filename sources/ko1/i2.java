package ko1;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class i2 extends BaseAdapter {

    /* renamed from: d */
    public final Activity f292043d;

    /* renamed from: f */
    public AdapterView.OnItemClickListener f292045f;

    /* renamed from: e */
    public List f292044e = Collections.emptyList();

    /* renamed from: g */
    public final View.OnClickListener f292046g = new i2$$a();

    /* renamed from: h */
    public final View.OnClickListener f292047h = new View.OnClickListener() { // from class: ko1.i2$$b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i2 i2Var = this.f292048d;
            i2Var.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", i2Var, array);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(view);
            Object[] array2 = arrayList2.toArray();
            arrayList2.clear();
            ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", i2Var, array2);
            Integer num = (Integer) view.getTag();
            AdapterView.OnItemClickListener onItemClickListener = i2Var.f292045f;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(null, view, num.intValue(), -1L);
            }
            ie0.a.h(i2Var, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            ie0.a.h(i2Var, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    };

    public i2(Activity activity) {
        this.f292043d = activity;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public c getItem(int i16) {
        if (i16 < 0 || i16 >= this.f292044e.size()) {
            return null;
        }
        return (c) this.f292044e.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f292044e.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return -1L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        j2 j2Var;
        Activity activity = this.f292043d;
        if (view == null) {
            j2Var = new j2();
            viewInflate = LayoutInflater.from(activity).inflate(R.layout.yt, viewGroup, false);
            j2Var.f292076e = viewInflate.findViewById(R.id.bxc);
            j2Var.f292072a = (ImageView) viewInflate.findViewById(R.id.a_4);
            j2Var.f292073b = (TextView) viewInflate.findViewById(R.id.odf);
            j2Var.f292074c = (TextView) viewInflate.findViewById(R.id.cut);
            j2Var.f292075d = (CheckBox) viewInflate.findViewById(R.id.mie);
            j2Var.f292077f = viewInflate.findViewById(R.id.ofy);
            j2Var.f292076e.setOnClickListener(this.f292047h);
            j2Var.f292072a.setOnClickListener(this.f292046g);
            viewInflate.setTag(j2Var);
        } else {
            viewInflate = view;
            j2Var = (j2) view.getTag();
        }
        c item = getItem(i16);
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CleanChattingAdapter", "get item is null. [%d]", Integer.valueOf(i16));
            item = new c("", false);
        }
        j2Var.f292076e.setTag(Integer.valueOf(i16));
        j2Var.f292072a.setTag(item);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(j2Var.f292072a, item.f291856a);
        Set set = item.f291860e;
        boolean z16 = set == null || (item.f291861f != null && ((HashSet) set).size() <= item.f291861f.size());
        long j16 = item.f291857b;
        long j17 = item.f291859d;
        j2Var.f292074c.setText((j17 <= 0 || z16) ? ho1.l0.b(j16) : activity.getString(R.string.n7d, ho1.l0.b(j17)));
        String str = item.f291856a;
        if (com.tencent.mm.storage.d3.E4(str)) {
            TextView textView = j2Var.f292073b;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strD = nt0.x1.d(str, str);
            float textSize = j2Var.f292073b.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, strD, textSize));
        } else {
            TextView textView2 = j2Var.f292073b;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            float textSize2 = j2Var.f292073b.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, strC, textSize2));
        }
        j2Var.f292075d.setChecked(j17 > 0);
        return viewInflate;
    }
}
