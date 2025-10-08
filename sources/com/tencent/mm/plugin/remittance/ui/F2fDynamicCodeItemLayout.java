package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class F2fDynamicCodeItemLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f147778d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f147779e;

    public F2fDynamicCodeItemLayout(Context context) {
        super(context);
        a();
    }

    public final void a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ce6, this);
        this.f147778d = (TextView) viewInflate.findViewById(R.id.f42946m31);
        this.f147779e = (TextView) viewInflate.findViewById(R.id.f42947m32);
    }

    public F2fDynamicCodeItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public F2fDynamicCodeItemLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
