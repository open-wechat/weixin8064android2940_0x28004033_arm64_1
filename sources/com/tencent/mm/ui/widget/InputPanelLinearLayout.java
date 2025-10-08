package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.LinkedList;
import java.util.List;
import y45.v;
import y45.w;

/* loaded from: classes4.dex */
public class InputPanelLinearLayout extends LinearLayout implements v {

    /* renamed from: d */
    public w f197874d;

    /* renamed from: e */
    public final List f197875e;

    public InputPanelLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void C2(boolean z16, int i16) {
        int i17 = 0;
        while (true) {
            List list = this.f197875e;
            if (i17 >= ((LinkedList) list).size()) {
                return;
            }
            v vVar = (v) ((LinkedList) list).get(i17);
            if (vVar != null) {
                vVar.C2(z16, i16);
            }
            i17++;
        }
    }

    public void a(v vVar) {
        ((LinkedList) this.f197875e).add(vVar);
    }

    public w getInputPanelHelper() {
        return this.f197874d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f197874d.c();
        ((LinkedList) this.f197875e).clear();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f197874d.d(i17);
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f197874d.g();
        } else {
            this.f197874d.c();
            ((LinkedList) this.f197875e).clear();
        }
    }

    public InputPanelLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197875e = new LinkedList();
        this.f197874d = new w(this, this);
    }
}
