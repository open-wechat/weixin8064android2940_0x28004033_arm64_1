package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import java.util.LinkedList;
import java.util.List;
import y45.v;
import y45.w;

/* loaded from: classes12.dex */
public class InputPanelRelativeLayout extends RelativeLayout implements v {

    /* renamed from: d, reason: collision with root package name */
    public w f197876d;

    /* renamed from: e, reason: collision with root package name */
    public final List f197877e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f197878f;

    public InputPanelRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void C2(boolean z16, int i16) {
        int i17 = 0;
        while (true) {
            List list = this.f197877e;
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
        return this.f197876d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f197876d.c();
        ((LinkedList) this.f197877e).clear();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f197876d.d(i17);
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (!z16) {
            this.f197876d.c();
            ((LinkedList) this.f197877e).clear();
            this.f197878f = false;
        } else {
            if (this.f197878f) {
                return;
            }
            this.f197876d.g();
            this.f197878f = true;
        }
    }

    public InputPanelRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197877e = new LinkedList();
        this.f197878f = false;
        this.f197876d = new w(this, this);
    }
}
