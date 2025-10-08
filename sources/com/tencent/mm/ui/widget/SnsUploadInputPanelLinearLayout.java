package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.LinkedList;
import java.util.List;
import y45.v;
import y45.w;

/* loaded from: classes4.dex */
public abstract class SnsUploadInputPanelLinearLayout extends LinearLayout implements v {

    /* renamed from: d, reason: collision with root package name */
    public w f198025d;

    /* renamed from: e, reason: collision with root package name */
    public final List f198026e;

    public SnsUploadInputPanelLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void C2(boolean z16, int i16) {
        int i17 = 0;
        while (true) {
            List list = this.f198026e;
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

    public w getInputPanelHelper() {
        return this.f198025d;
    }

    public abstract int getSoftInputMode();

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f198025d.c();
        ((LinkedList) this.f198026e).clear();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f198025d.d(i17);
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f198025d.g();
        } else {
            this.f198025d.c();
            ((LinkedList) this.f198026e).clear();
        }
    }

    public SnsUploadInputPanelLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198026e = new LinkedList();
        this.f198025d = new w(this, this);
        int softInputMode = getSoftInputMode();
        if ((softInputMode & 32) > 0) {
            this.f198025d.f429951n = true;
        } else if ((softInputMode & 16) > 0) {
            this.f198025d.f429951n = false;
        }
    }
}
