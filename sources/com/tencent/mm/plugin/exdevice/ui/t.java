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

/* loaded from: classes10.dex */
public final class t extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f94117d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final wu0.g f94118e;

    public t() {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.c1o;
        this.f94118e = fVar.a();
    }

    public u a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        for (u uVar : this.f94117d) {
            if (str.equalsIgnoreCase(uVar.f94137b)) {
                return uVar;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f94117d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (u) ((LinkedList) this.f94117d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        s sVar;
        u uVar = (u) ((LinkedList) this.f94117d).get(i16);
        if (view == null) {
            sVar = new s(null);
            viewInflate = View.inflate(viewGroup.getContext(), R.layout.a9d, null);
            sVar.f94099a = (ImageView) viewInflate.findViewById(R.id.h5u);
            sVar.f94100b = (TextView) viewInflate.findViewById(R.id.k3h);
            viewInflate.setTag(sVar);
        } else {
            viewInflate = view;
            sVar = (s) view.getTag();
        }
        sVar.f94100b.setText(uVar.f94136a);
        vu0.a.b().h(uVar.f94139d, sVar.f94099a, this.f94118e);
        return viewInflate;
    }
}
