package bh3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class q2 extends BaseAdapter implements Filterable {

    /* renamed from: d, reason: collision with root package name */
    public List f16091d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f16092e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Context f16093f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f16094g;

    /* renamed from: h, reason: collision with root package name */
    public o2 f16095h;

    public q2(Context context, List list) {
        this.f16093f = context;
        this.f16091d = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f16091d.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f16095h == null) {
            this.f16095h = new o2(this, null);
        }
        return this.f16095h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (xg3.u) this.f16091d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        Context context = this.f16093f;
        if (view == null) {
            viewInflate = View.inflate(context, R.layout.cbh, null);
            p2 p2Var = new p2(this, null);
            p2Var.f16076a = (TextView) viewInflate.findViewById(R.id.ldx);
            p2Var.f16077b = (TextView) viewInflate.findViewById(R.id.ldu);
            p2Var.f16078c = (CheckBox) viewInflate.findViewById(R.id.ldy);
            viewInflate.setTag(p2Var);
        } else {
            viewInflate = (ViewGroup) view;
        }
        xg3.u uVar = (xg3.u) this.f16091d.get(i16);
        p2 p2Var2 = (p2) viewInflate.getTag();
        p2Var2.f16076a.setText(uVar.f423518e);
        p2Var2.f16077b.setText(uVar.f423519f);
        p2Var2.f16078c.setVisibility(8);
        viewInflate.setBackgroundColor(context.getResources().getColor(R.color.aaw));
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
