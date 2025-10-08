package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import wq4.qj6;

/* loaded from: classes10.dex */
public final class q5 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f94086d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final wu0.g f94087e;

    public q5() {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.c1o;
        this.f94087e = fVar.a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f94086d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (o5) ((LinkedList) this.f94086d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        p5 p5Var;
        qj6 qj6Var;
        o5 o5Var = (o5) ((LinkedList) this.f94086d).get(i16);
        String strF = null;
        if (view == null) {
            p5Var = new p5(null);
            viewInflate = View.inflate(viewGroup.getContext(), R.layout.a__, null);
            p5Var.f94074a = (TextView) viewInflate.findViewById(R.id.k3h);
            p5Var.f94075b = (ImageView) viewInflate.findViewById(R.id.h5u);
            viewInflate.setTag(p5Var);
        } else {
            viewInflate = view;
            p5Var = (p5) view.getTag();
        }
        int i17 = ExdeviceRankDataSourceUI.f93785g;
        String str = "";
        if (o5Var != null && (qj6Var = o5Var.f94062a) != null) {
            if (x8.K0(qj6Var.f408336h)) {
                zv1.b bVar = o5Var.f94063b;
                if (bVar != null) {
                    if (!x8.K0(bVar.f248198y)) {
                        strF = bVar.f248198y;
                    } else if (x8.K0(bVar.B)) {
                        long j16 = bVar.field_mac;
                        if (j16 != 0) {
                            strF = ew1.i.f(j16);
                        } else if (!x8.K0(bVar.field_deviceID)) {
                            strF = bVar.field_deviceID;
                        }
                    } else {
                        strF = bVar.B;
                    }
                    if (strF != null) {
                        str = strF;
                    }
                }
            } else {
                str = o5Var.f94062a.f408336h;
            }
        }
        o5Var.getClass();
        p5Var.f94074a.setText(str);
        vu0.a.b().h(o5Var.f94062a.f408337i, p5Var.f94075b, this.f94087e);
        return viewInflate;
    }
}
