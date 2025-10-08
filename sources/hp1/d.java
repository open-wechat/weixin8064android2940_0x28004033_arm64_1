package hp1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class d extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f263887d;

    /* renamed from: e, reason: collision with root package name */
    public final List f263888e = new ArrayList();

    public d(Context context) {
        this.f263887d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f263888e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (ep1.n1) ((ArrayList) this.f263888e).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f263887d;
        if (view == null) {
            view = ad.b(context).inflate(R.layout.f44744z3, viewGroup, false);
            view.setTag(new c(view));
        }
        c cVar = (c) view.getTag();
        ep1.n1 n1Var = (ep1.n1) ((ArrayList) this.f263888e).get(i16);
        cVar.f263876a.setText(ep1.d0.a(context, n1Var.f222807b, n1Var.f222806a));
        cVar.f263877b.setText(ep1.d0.b(n1Var.f222809d));
        cVar.f263878c.setText(context.getString(R.string.b9s, Integer.valueOf(n1Var.f222808c)));
        return view;
    }
}
