package b13;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class s extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f11053d;

    public s(w wVar, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f11053d = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public u a(String str) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f11053d;
            if (i16 >= arrayList.size()) {
                return null;
            }
            if (((u) arrayList.get(i16)).f11059a.equals(str)) {
                return (u) arrayList.get(i16);
            }
            i16++;
        }
    }

    public boolean c(String str) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f11053d;
            if (i16 >= arrayList.size()) {
                return false;
            }
            if (((u) arrayList.get(i16)).f11059a.equals(str)) {
                return true;
            }
            i16++;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f11053d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f11053d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return ((u) this.f11053d.get(i16)).f11062d.f11054a;
    }
}
