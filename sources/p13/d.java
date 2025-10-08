package p13;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.LinkedList;
import java.util.List;
import wq4.bl3;

/* loaded from: classes10.dex */
public class d extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public final Context f323678e;

    /* renamed from: f, reason: collision with root package name */
    public final LayoutInflater f323679f;

    /* renamed from: d, reason: collision with root package name */
    public List f323677d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final int f323680g = 1;

    public d(Context context) {
        this.f323678e = context;
        this.f323679f = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f323677d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (bl3) this.f323677d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        c cVar;
        if (view == null) {
            view = this.f323679f.inflate(R.layout.bv7, viewGroup, false);
            cVar = new c(this);
            cVar.f323668a = view.findViewById(R.id.m7g);
            cVar.f323669b = (ImageView) view.findViewById(R.id.j6l);
            cVar.f323670c = (TextView) view.findViewById(R.id.j6p);
            cVar.f323671d = (TextView) view.findViewById(R.id.j6q);
            cVar.f323672e = (TextView) view.findViewById(R.id.j6j);
            cVar.f323673f = (TextView) view.findViewById(R.id.j6k);
            cVar.f323674g = (TextView) view.findViewById(R.id.j6r);
            cVar.f323675h = (ImageView) view.findViewById(R.id.j6m);
            cVar.f323676i = (TextView) view.findViewById(R.id.j6n);
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        bl3 bl3Var = (bl3) this.f323677d.get(i16);
        z4.b(cVar.f323669b, bl3Var.f395691g, bl3Var.f395693i);
        cVar.f323673f.setVisibility(8);
        TextView textView = cVar.f323670c;
        String str = bl3Var.f395690f;
        Context context = this.f323678e;
        z4.E(context, textView, str);
        cVar.f323672e.setText(context.getString(R.string.gna, r1.o(bl3Var.f395688d / 100.0d)));
        cVar.f323671d.setText(z4.f(context, bl3Var.f395689e * 1000));
        cVar.f323671d.setVisibility(0);
        cVar.f323674g.setVisibility(8);
        if (x8.K0(bl3Var.f395694m)) {
            cVar.f323675h.setVisibility(8);
            cVar.f323676i.setVisibility(8);
        } else {
            cVar.f323676i.setText(bl3Var.f395694m);
            if (this.f323680g == 2) {
                cVar.f323675h.setImageResource(R.drawable.c_a);
            } else {
                cVar.f323675h.setImageResource(R.drawable.c99);
            }
            cVar.f323675h.setVisibility(0);
            cVar.f323676i.setVisibility(0);
        }
        return view;
    }
}
