package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
public class d0 extends Preference {
    public View K;
    public final Context L;
    public List M;

    public d0(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.M = null;
        this.L = context;
        this.G = R.layout.ca9;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        GridView gridView = (GridView) this.K.findViewById(R.id.j8r);
        c0 c0Var = new c0(this);
        gridView.setAdapter((ListAdapter) c0Var);
        List list = this.M;
        if (list != null) {
            ((HashMap) c0Var.f150182f).clear();
            c0Var.f150181e.clear();
            c0Var.f150181e = list;
            c0Var.notifyDataSetChanged();
        }
    }
}
