package w24;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import ds.i0;
import ht4.o0;
import ht4.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class l extends BaseAdapter implements o0 {

    /* renamed from: d */
    public final Context f388654d;

    /* renamed from: e */
    public boolean f388655e = false;

    /* renamed from: f */
    public final List f388656f;

    public l(Context context, List list) {
        this.f388654d = context;
        this.f388656f = list;
    }

    public boolean a(int i16) {
        List list = this.f388656f;
        int size = list.size();
        return i16 >= size && i16 < size + ((4 - (list.size() % 4)) % 4);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f388656f;
        return list.size() + ((4 - (list.size() % 4)) % 4);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (a(i16)) {
            return null;
        }
        return this.f388656f.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        p pVar;
        View viewInflate;
        Context context = this.f388654d;
        if (view == null) {
            pVar = new p();
            viewInflate = View.inflate(context, R.layout.hx, null);
            pVar.f388660a = (ImageView) viewInflate.findViewById(R.id.a3c);
            pVar.f388661b = (TextView) viewInflate.findViewById(R.id.a3b);
            pVar.f388662c = (TextView) viewInflate.findViewById(R.id.a3d);
            pVar.f388663d = viewInflate.findViewById(R.id.a3e);
            viewInflate.setTag(pVar);
        } else {
            pVar = (p) view.getTag();
            viewInflate = view;
        }
        View view2 = pVar.f388663d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/subapp/ui/openapi/ServiceAppAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (a(i16)) {
            pVar.f388660a.setVisibility(4);
            pVar.f388661b.setVisibility(4);
            pVar.f388662c.setVisibility(4);
            return viewInflate;
        }
        com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) getItem(i16);
        pVar.f388660a.setVisibility(0);
        Bitmap bitmapGa = ((cs.c) ((i0) n0.c(i0.class))).ga(mVar.field_appId, 5, is4.a.g(context));
        if (bitmapGa == null) {
            pVar.f388660a.setBackgroundResource(R.drawable.bg4);
        } else {
            pVar.f388660a.setBackgroundDrawable(new BitmapDrawable(bitmapGa));
        }
        pVar.f388662c.setVisibility(0);
        pVar.f388662c.setText(((cs.c) ((i0) n0.c(i0.class))).ya(context, mVar));
        if (this.f388655e) {
            pVar.f388661b.setVisibility(0);
        } else {
            pVar.f388661b.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        notifyDataSetChanged();
    }
}
