package l0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class o extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final r f294939d;

    /* renamed from: e, reason: collision with root package name */
    public int f294940e = -1;

    /* renamed from: f, reason: collision with root package name */
    public boolean f294941f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f294942g;

    /* renamed from: h, reason: collision with root package name */
    public final LayoutInflater f294943h;

    /* renamed from: i, reason: collision with root package name */
    public final int f294944i;

    public o(r rVar, LayoutInflater layoutInflater, boolean z16, int i16) {
        this.f294942g = z16;
        this.f294943h = layoutInflater;
        this.f294939d = rVar;
        this.f294944i = i16;
        a();
    }

    public void a() {
        r rVar = this.f294939d;
        u uVar = rVar.B;
        if (uVar != null) {
            rVar.i();
            ArrayList arrayList = rVar.f294954p;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (((u) arrayList.get(i16)) == uVar) {
                    this.f294940e = i16;
                    return;
                }
            }
        }
        this.f294940e = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public u getItem(int i16) {
        ArrayList arrayListL;
        boolean z16 = this.f294942g;
        r rVar = this.f294939d;
        if (z16) {
            rVar.i();
            arrayListL = rVar.f294954p;
        } else {
            arrayListL = rVar.l();
        }
        int i17 = this.f294940e;
        if (i17 >= 0 && i16 >= i17) {
            i16++;
        }
        return (u) arrayListL.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListL;
        boolean z16 = this.f294942g;
        r rVar = this.f294939d;
        if (z16) {
            rVar.i();
            arrayListL = rVar.f294954p;
        } else {
            arrayListL = rVar.l();
        }
        return this.f294940e < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f294943h.inflate(this.f294944i, viewGroup, false);
        }
        int i17 = getItem(i16).f294970e;
        int i18 = i16 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f294939d.m() && i17 != (i18 >= 0 ? getItem(i18).f294970e : i17));
        h0 h0Var = (h0) view;
        if (this.f294941f) {
            listMenuItemView.setForceShowIcon(true);
        }
        h0Var.b(getItem(i16), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
