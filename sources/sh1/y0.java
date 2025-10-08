package sh1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes7.dex */
public final class y0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final ih1.d f356444d;

    /* renamed from: e, reason: collision with root package name */
    public List f356445e = ph5.p0.f327427d;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f356446f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f356447g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356448h;

    public y0(CreatePackageUI createPackageUI, ih1.d dVar) {
        this.f356448h = createPackageUI;
        this.f356444d = dVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f356445e.size() + 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (ih1.d) this.f356445e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwg, parent, false);
            kotlin.jvm.internal.o.d(view);
            view.setTag(new v0(this, view));
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI.DeviceListAdapter.ViewHolder");
        v0 v0Var = (v0) tag;
        int size = this.f356445e.size();
        TextView textView = v0Var.f356411g;
        View view2 = v0Var.f356405a;
        LinearLayout linearLayout = v0Var.f356410f;
        if (i16 == size) {
            textView.setVisibility(0);
            linearLayout.setVisibility(8);
            view2.setOnClickListener(new w0(this));
            return view;
        }
        textView.setVisibility(8);
        linearLayout.setVisibility(0);
        ih1.d dVar = (ih1.d) this.f356445e.get(i16);
        int iOrdinal = dVar.f270022b.ordinal();
        WeImageView weImageView = v0Var.f356406b;
        TextView textView2 = v0Var.f356408d;
        if (iOrdinal == 0 || iOrdinal == 1) {
            weImageView.setImageResource(R.raw.icons_outlined_display_backup);
            if (dVar.f270028h) {
                textView2.setVisibility(0);
                textView2.setText(R.string.f48655mx4);
            } else {
                textView2.setVisibility(8);
            }
        } else if (iOrdinal != 2) {
            weImageView.setImageResource(R.raw.icons_outlined_usb);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_usb);
            textView2.setVisibility(0);
            textView2.setText(dVar.f270025e);
        }
        v0Var.f356407c.setText(dVar.b());
        ih1.g gVar = dVar.f270022b;
        ih1.g gVar2 = ih1.g.f270036h;
        WeImageView weImageView2 = v0Var.f356409e;
        if (gVar == gVar2 && kh1.v.f289500a.f(dVar)) {
            String str = dVar.f270026f;
            ih1.d dVar2 = this.f356448h.f87409t;
            weImageView2.setVisibility(kotlin.jvm.internal.o.b(str, dVar2 != null ? dVar2.f270026f : null) ? 0 : 8);
        } else {
            String str2 = dVar.f270021a;
            ih1.d dVar3 = this.f356444d;
            weImageView2.setVisibility(kotlin.jvm.internal.o.b(str2, dVar3 != null ? dVar3.f270021a : null) ? 0 : 8);
        }
        view2.setOnClickListener(new x0(this, dVar));
        return view;
    }
}
