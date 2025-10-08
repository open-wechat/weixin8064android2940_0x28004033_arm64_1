package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.ListViewInScrollView;

/* loaded from: classes6.dex */
public class d0 {

    /* renamed from: a */
    public final Context f181115a;

    /* renamed from: b */
    public com.tencent.mm.ui.widget.dialog.g0 f181116b;

    /* renamed from: c */
    public ListViewInScrollView f181117c;

    /* renamed from: d */
    public String f181118d;

    /* renamed from: e */
    public BaseAdapter f181119e;

    /* renamed from: f */
    public AdapterView.OnItemClickListener f181120f;

    /* renamed from: g */
    public DialogInterface.OnClickListener f181121g;

    /* renamed from: h */
    public DialogInterface.OnClickListener f181122h;

    /* renamed from: i */
    public DialogInterface.OnDismissListener f181123i;

    public d0(AppChooserUI appChooserUI, Context context) {
        this.f181115a = context;
        this.f181117c = (ListViewInScrollView) View.inflate(context, R.layout.hs, null);
    }

    public void a(boolean z16) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f181116b;
        if (g0Var != null) {
            if (z16) {
                g0Var.w(R.string.zd, this.f181122h);
                this.f181116b.t(R.string.zc, this.f181121g);
            } else {
                g0Var.w(R.string.zd, null);
                this.f181116b.t(R.string.zc, null);
            }
        }
    }
}
