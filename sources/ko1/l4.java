package ko1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class l4 extends BaseAdapter {

    /* renamed from: d */
    public final CleanChattingOldUI f292206d;

    /* renamed from: e */
    public final HashSet f292207e = new HashSet();

    /* renamed from: f */
    public List f292208f = Collections.emptyList();

    /* renamed from: g */
    public AdapterView.OnItemClickListener f292209g;

    /* renamed from: h */
    public int f292210h;

    public l4(CleanChattingOldUI cleanChattingOldUI) {
        this.f292206d = cleanChattingOldUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public a getItem(int i16) {
        if (i16 < 0 || i16 >= this.f292208f.size()) {
            return null;
        }
        return (a) this.f292208f.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f292208f.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return -1L;
    }

    @Override // android.widget.Adapter
    public View getView(final int i16, View view, ViewGroup viewGroup) {
        final m4 m4Var;
        CleanChattingOldUI cleanChattingOldUI = this.f292206d;
        if (view == null) {
            view = cleanChattingOldUI.getLayoutInflater().inflate(R.layout.awt, viewGroup, false);
            m4Var = new m4();
            m4Var.f292234a = (ImageView) view.findViewById(R.id.a_4);
            m4Var.f292235b = (TextView) view.findViewById(R.id.odf);
            m4Var.f292236c = (TextView) view.findViewById(R.id.cut);
            m4Var.f292237d = (CheckBox) view.findViewById(R.id.mie);
            m4Var.f292238e = view.findViewById(R.id.bxc);
            m4Var.f292239f = view.findViewById(R.id.ofy);
            view.setTag(m4Var);
        } else {
            m4Var = (m4) view.getTag();
        }
        m4Var.f292238e.setOnClickListener(new View.OnClickListener() { // from class: ko1.l4$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i17 = i16;
                l4 l4Var = this.f292211d;
                l4Var.getClass();
                ArrayList arrayList = new ArrayList();
                m4 m4Var2 = m4Var;
                arrayList.add(m4Var2);
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", l4Var, array);
                AdapterView.OnItemClickListener onItemClickListener = l4Var.f292209g;
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(null, m4Var2.f292238e, i17, -1L);
                }
                ie0.a.h(l4Var, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        a item = getItem(i16);
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CleanChattingAdapter", "get item is null. [%d]", Integer.valueOf(i16));
            item = new a("", 5);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(m4Var.f292234a, item.f291818a);
        m4Var.f292236c.setText(ho1.l0.b(item.f291819b[this.f292210h]));
        String str = item.f291818a;
        if (com.tencent.mm.storage.d3.E4(str)) {
            TextView textView = m4Var.f292235b;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strD = nt0.x1.d(str, str);
            float textSize = m4Var.f292235b.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(cleanChattingOldUI, strD, textSize));
        } else {
            TextView textView2 = m4Var.f292235b;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            float textSize2 = m4Var.f292235b.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(cleanChattingOldUI, strC, textSize2));
        }
        m4Var.f292237d.setChecked(this.f292207e.contains(Integer.valueOf(i16)));
        View view2 = m4Var.f292239f;
        int i17 = i16 == 0 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return view;
    }
}
