package ck1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class a0 extends vw4.b {
    public a0(c0 c0Var) {
    }

    @Override // vw4.b
    public void a(View view, vw4.a aVar) {
        if (view == null || aVar == null || !(aVar instanceof b0)) {
            return;
        }
        ((b0) aVar).f24433a = (TextView) view.findViewById(R.id.bdd);
    }

    @Override // vw4.b
    public void b(Context context, vw4.a aVar, vw4.c cVar, Object... objArr) {
        if (context == null || aVar == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CatalogDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof b0)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CatalogDataItem", "The ViewHolder is not a instance of CatalogViewHolder.", null);
        } else if (cVar instanceof c0) {
            bk1.j.b(((b0) aVar).f24433a, ((c0) cVar).f24444d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CatalogDataItem", "The DataItem is not a instance of CatalogDataItem.", null);
        }
    }

    @Override // vw4.b
    public View c(Context context, ViewGroup viewGroup, View view) {
        return view == null ? View.inflate(context, R.layout.ciz, null) : view;
    }

    @Override // vw4.b
    public boolean d(Context context, View view, vw4.c cVar, Object... objArr) {
        return true;
    }
}
