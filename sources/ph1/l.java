package ph1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class l extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public int f327232d;

    public abstract String[] a();

    public abstract void c(int i16, List list);

    @Override // android.widget.Adapter
    public int getCount() {
        return a().length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return a()[i16];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45532dx2, (ViewGroup) null);
        }
        ((TextView) view.findViewById(R.id.o3b)).setText(a()[i16]);
        ((ImageView) view.findViewById(R.id.h5n)).setVisibility(i16 == this.f327232d ? 0 : 8);
        return view;
    }
}
