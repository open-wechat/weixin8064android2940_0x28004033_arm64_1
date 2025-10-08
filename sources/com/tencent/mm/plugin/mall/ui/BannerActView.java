package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public class BannerActView extends LinearLayout {

    /* renamed from: d */
    public List f139457d;

    /* renamed from: e */
    public TextView f139458e;

    public BannerActView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f139458e = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.k3, (ViewGroup) this, true).findViewById(R.id.j9g);
        setOnClickListener(new a(this));
    }

    public void setActivityList(List<sf4.a> list) {
        this.f139457d = list;
        if (list != null) {
            boolean z16 = true;
            if (list.size() >= 1) {
                List list2 = this.f139457d;
                rg0.j1.i();
                int iIntValue = ((Integer) rg0.j1.u().d().l(270342, 0)).intValue();
                if (list2 != null) {
                    for (int size = list2.size() - 1; size >= 0; size--) {
                        int i16 = ((sf4.a) list2.get(size)).f355717a;
                        if (((sf4.a) list2.get(size)).f355717a > iIntValue) {
                            break;
                        }
                    }
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (!z16) {
                    setVisibility(8);
                    return;
                } else {
                    this.f139458e.setText(((sf4.a) this.f139457d.get(0)).f355718b);
                    setVisibility(0);
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerActivityView", "func[setActivityList] actList null", null);
        setVisibility(8);
    }

    public void setData(rf4.c1 c1Var) {
        if (c1Var == null) {
            setVisibility(8);
        } else {
            this.f139458e.setText(c1Var.field_bulletin_content);
            setVisibility(0);
        }
    }
}
