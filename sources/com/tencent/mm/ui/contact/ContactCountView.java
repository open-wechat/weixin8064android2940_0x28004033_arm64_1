package com.tencent.mm.ui.contact;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ContactCountView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f193423d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f193424e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f193425f;

    /* renamed from: g, reason: collision with root package name */
    public int f193426g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f193427h;

    /* renamed from: i, reason: collision with root package name */
    public int f193428i;

    public ContactCountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f193425f = false;
        this.f193426g = 0;
        this.f193427h = true;
        this.f193428i = 1;
        View.inflate(getContext(), R.layout.a0a, this);
    }

    public void a() {
        ((rd5.t0) rd5.t0.f344539d).g(new e1(this));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f193423d == null) {
            this.f193423d = (FrameLayout) findViewById(R.id.cak);
            this.f193424e = (TextView) findViewById(R.id.caj);
        }
        a();
        super.onMeasure(i16, i17);
    }

    public void setContactType(int i16) {
        this.f193428i = i16;
    }

    public void setFixedContactCount(int i16) {
        this.f193425f = true;
        this.f193426g = i16;
        a();
    }

    public void setVisible(boolean z16) {
        this.f193427h = z16;
        View view = this.f193423d;
        if (view != null) {
            int i16 = (!z16 || this.f193426g <= 0) ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/ContactCountView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/ContactCountView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public ContactCountView(Context context) {
        super(context);
        this.f193425f = false;
        this.f193426g = 0;
        this.f193427h = true;
        this.f193428i = 1;
        View.inflate(getContext(), R.layout.a0a, this);
    }
}
