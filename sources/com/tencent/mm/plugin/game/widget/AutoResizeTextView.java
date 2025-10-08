package com.tencent.mm.plugin.game.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import bw2.d;
import bw2.e;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class AutoResizeTextView extends TextView implements d {

    /* renamed from: d, reason: collision with root package name */
    public e f133474d;

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        e eVar = new e(this);
        if (attributeSet != null) {
            int i17 = (int) eVar.f18590e;
            float f16 = eVar.f18592g;
            eVar.d(0, i17);
            if (eVar.f18592g != f16) {
                eVar.f18592g = f16;
                eVar.a();
            }
        }
        eVar.c(true);
        if (eVar.f18595j == null) {
            eVar.f18595j = new ArrayList();
        }
        eVar.f18595j.add(this);
        this.f133474d = eVar;
    }

    public e getAutofitHelper() {
        return this.f133474d;
    }

    public float getMaxTextSize() {
        return this.f133474d.f18591f;
    }

    public float getMinTextSize() {
        return this.f133474d.f18590e;
    }

    public float getPrecision() {
        return this.f133474d.f18592g;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        e eVar = this.f133474d;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i16) {
        super.setLines(i16);
        e eVar = this.f133474d;
        if (eVar == null || eVar.f18589d == i16) {
            return;
        }
        eVar.f18589d = i16;
        eVar.a();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i16) {
        super.setMaxLines(i16);
        e eVar = this.f133474d;
        if (eVar == null || eVar.f18589d == i16) {
            return;
        }
        eVar.f18589d = i16;
        eVar.a();
    }

    public void setMaxTextSize(float f16) {
        e eVar = this.f133474d;
        Context context = eVar.f18586a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        float fApplyDimension = TypedValue.applyDimension(2, f16, system.getDisplayMetrics());
        if (fApplyDimension != eVar.f18591f) {
            eVar.f18591f = fApplyDimension;
            eVar.a();
        }
    }

    public void setMinTextSize(int i16) {
        this.f133474d.d(2, i16);
    }

    public void setPrecision(float f16) {
        e eVar = this.f133474d;
        if (eVar.f18592g != f16) {
            eVar.f18592g = f16;
            eVar.a();
        }
    }

    public void setSizeToFit(boolean z16) {
        this.f133474d.c(z16);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i16, float f16) {
        super.setTextSize(i16, f16);
        e eVar = this.f133474d;
        if (eVar == null || eVar.f18594i) {
            return;
        }
        Context context = eVar.f18586a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        float fApplyDimension = TypedValue.applyDimension(i16, f16, system.getDisplayMetrics());
        if (eVar.f18588c != fApplyDimension) {
            eVar.f18588c = fApplyDimension;
        }
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet, i16);
    }
}
