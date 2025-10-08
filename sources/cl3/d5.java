package cl3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class d5 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f24795d;

    /* renamed from: e, reason: collision with root package name */
    public final List f24796e;

    /* renamed from: f, reason: collision with root package name */
    public final Activity f24797f;

    public d5(List list, List projects, Activity context) {
        kotlin.jvm.internal.o.g(projects, "projects");
        kotlin.jvm.internal.o.g(context, "context");
        this.f24795d = list;
        this.f24796e = ph5.n0.Q0(projects);
        this.f24797f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f24796e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f24796e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null) {
            view = View.inflate(parent.getContext(), R.layout.dpa, null);
            view.setTag(new c5(this, view));
        }
        Object tag = view.getTag();
        c5 c5Var = tag instanceof c5 ? (c5) tag : null;
        if (c5Var != null) {
            String str = (String) this.f24796e.get(i16);
            c5Var.f24783d.setText(str);
            List list = this.f24795d;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WxUdrResource wxUdrResource = (WxUdrResource) it.next();
                    boolean zB = kotlin.jvm.internal.o.b(wxUdrResource.g(), str);
                    TextView textView = c5Var.f24786g;
                    TextView textView2 = c5Var.f24785f;
                    TextView textView3 = c5Var.f24784e;
                    if (zB) {
                        textView3.setText(wxUdrResource.getName());
                        textView2.setText(wxUdrResource.getMd5());
                        textView.setText(String.valueOf(wxUdrResource.version));
                        break;
                    }
                    textView3.setText("");
                    textView2.setText("");
                    textView.setText("");
                }
            }
        }
        return view;
    }
}
