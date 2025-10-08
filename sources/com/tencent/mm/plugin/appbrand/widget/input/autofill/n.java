package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListView;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.s4;

/* loaded from: classes12.dex */
public class n implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ ListView f86082d;

    /* renamed from: e */
    public final /* synthetic */ o f86083e;

    public n(o oVar, ListView listView, int i16) {
        this.f86083e = oVar;
        this.f86082d = listView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        v vVar;
        s4 s4Var;
        View inputPanel;
        int i16;
        this.f86082d.getViewTreeObserver().removeOnPreDrawListener(this);
        o oVar = this.f86083e;
        s sVar = oVar.f86085b;
        if (sVar.b() && (vVar = sVar.f86028d) != null && vVar.getAdapter() != null && sVar.f86028d.getAdapter().getCount() > 0 && (inputPanel = (s4Var = oVar.f86084a).getInputPanel()) != null) {
            int iB = is4.a.b(s4Var.getContext(), 8);
            int height = sVar.f86028d.getChildAt(0).getHeight();
            int count = sVar.f86028d.getAdapter().getCount() * height;
            int i17 = iB * 2;
            int i18 = count + i17;
            int i19 = (height * 3) + i17;
            if (i18 > i19) {
                i16 = i19 - i17;
                i18 = i19;
            } else {
                i16 = count;
            }
            sVar.f86029e = i18;
            int[] iArr = new int[2];
            d4 d4Var = (d4) s4Var;
            d4Var.getView().getLocationInWindow(iArr);
            int height2 = iArr[1] + d4Var.getView().getHeight();
            inputPanel.getLocationInWindow(iArr);
            oVar.a(height2, iArr[1], height, i16, iB);
            sVar.c();
            oVar.f86088e = sVar.f86032h ? sVar.f86031g : 0;
        }
        return true;
    }
}
