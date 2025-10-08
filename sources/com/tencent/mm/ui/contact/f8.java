package com.tencent.mm.ui.contact;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.List;

/* loaded from: classes7.dex */
public class f8 extends LinearLayout {

    /* renamed from: d */
    public final Context f193776d;

    /* renamed from: e */
    public LinearLayout f193777e;

    /* renamed from: f */
    public List f193778f;

    /* renamed from: g */
    public final d8 f193779g;

    /* renamed from: h */
    public e8 f193780h;

    public f8(Context context, d8 d8Var) {
        super(context);
        this.f193777e = null;
        this.f193776d = context;
        this.f193779g = d8Var;
        ((rd5.t0) rd5.t0.f344539d).g(new c8(this));
    }

    public int getOpenIMCount() {
        List list = this.f193778f;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnVisibilityChangeListener(e8 e8Var) {
        this.f193780h = e8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (this.f193780h != null && i16 != getVisibility()) {
            this.f193780h.a(i16 == 0);
        }
        super.setVisibility(i16);
    }
}
