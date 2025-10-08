package com.tencent.mm.plugin.exdevice.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f3 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceLikeUI f93909d;

    public f3(ExdeviceLikeUI exdeviceLikeUI) {
        this.f93909d = exdeviceLikeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f93909d.f93740e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f93909d.f93740e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        e3 e3Var;
        TextView textView;
        ExdeviceLikeUI exdeviceLikeUI = this.f93909d;
        vv1.e eVar = (vv1.e) exdeviceLikeUI.f93740e.get(i16);
        if (view == null) {
            view = exdeviceLikeUI.f93742g ? LayoutInflater.from(exdeviceLikeUI).inflate(R.layout.a9v, viewGroup, false) : LayoutInflater.from(exdeviceLikeUI).inflate(R.layout.a9u, viewGroup, false);
            e3Var = new e3(this);
            e3Var.f93895a = (ImageView) view.findViewById(R.id.diu);
            e3Var.f93896b = (NoMeasuredTextView) view.findViewById(R.id.djl);
            e3Var.f93897c = (TextView) view.findViewById(R.id.djf);
            e3Var.f93898d = (TextView) view.findViewById(R.id.dje);
            e3Var.f93896b.i(0, exdeviceLikeUI.getResources().getDimension(R.dimen.f36708ia));
            e3Var.f93896b.setTextColor(exdeviceLikeUI.getResources().getColor(R.color.a0c));
            e3Var.f93896b.setSingleLine(true);
            e3Var.f93896b.setShouldEllipsize(true);
            view.setTag(e3Var);
        } else {
            e3Var = (e3) view.getTag();
        }
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = e3Var.f93895a;
        String str = eVar.field_username;
        ((com.tencent.mm.feature.avatar.w) zVar).getClass();
        com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.5f, true);
        NoMeasuredTextView noMeasuredTextView = e3Var.f93896b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str2 = eVar.field_username;
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(str2);
        float textSize = e3Var.f93896b.getTextSize();
        ((w90.e) xVar).getClass();
        noMeasuredTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(exdeviceLikeUI, strC, textSize));
        if (x8.K0(eVar.field_liketips) || (textView = e3Var.f93897c) == null) {
            TextView textView2 = e3Var.f93897c;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setVisibility(0);
            e3Var.f93897c.setText(eVar.field_liketips);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j16 = eVar.field_timestamp;
        int i17 = (int) (((jCurrentTimeMillis - j16) / 60) + 1);
        if (i17 <= 30) {
            e3Var.f93898d.setText(exdeviceLikeUI.getString(R.string.c3p, Integer.valueOf(i17)));
        } else {
            e3Var.f93898d.setText(qp4.m1.f(exdeviceLikeUI, j16 * 1000, true));
        }
        return view;
    }
}
