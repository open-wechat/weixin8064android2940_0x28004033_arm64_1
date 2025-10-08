package w34;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class g extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f388849d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final Context f388850e;

    /* renamed from: f, reason: collision with root package name */
    public String f388851f;

    public g(Context context) {
        this.f388850e = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f388849d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f388849d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        f fVar;
        String str = (String) this.f388849d.get(i16);
        if (view == null) {
            view = View.inflate(this.f388850e, R.layout.cxp, null);
            fVar = new f(this);
            fVar.f388847a = (ImageView) view.findViewById(R.id.hke);
            fVar.f388848b = (TextView) view.findViewById(R.id.oog);
            view.setTag(fVar);
        } else {
            fVar = (f) view.getTag();
        }
        fVar.f388847a.setBackgroundResource(str.equals(this.f388851f) ? R.drawable.bnl : 0);
        fVar.f388848b.setVisibility(8);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).da(fVar.f388847a, str, true);
        return view;
    }
}
