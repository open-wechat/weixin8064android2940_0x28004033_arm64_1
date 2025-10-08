package ni3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends BaseAdapter {

    /* renamed from: d */
    public final ArrayList f311586d;

    /* renamed from: e */
    public final /* synthetic */ f f311587e;

    public c(f fVar, ArrayList resourceArray) {
        o.g(resourceArray, "resourceArray");
        this.f311587e = fVar;
        this.f311586d = resourceArray;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f311586d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        Object obj = this.f311586d.get(i16);
        o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        o.d(viewGroup);
        Context context = viewGroup.getContext();
        o.f(context, "getContext(...)");
        a aVar = new a(context, null, true);
        b bVar = (b) getItem(i16);
        aVar.setDrawColor(bVar.f311584a);
        aVar.setType(bVar.f311585b);
        f fVar = this.f311587e;
        GridView gridView = fVar.f311594h;
        int iB = is4.a.b(gridView != null ? gridView.getContext() : null, fVar.f311590d);
        aVar.setLayoutParams(new AbsListView.LayoutParams(iB, iB));
        if (aVar.getType() == fVar.f311595i) {
            aVar.setHasSelected(true);
        } else {
            aVar.setHasSelected(false);
        }
        return aVar;
    }
}
