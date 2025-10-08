package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public class a9 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ View f197032d;

    /* renamed from: e */
    public final /* synthetic */ ShowImageUI f197033e;

    public a9(ShowImageUI showImageUI, View view) {
        this.f197033e = showImageUI;
        this.f197032d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        if (motionEvent.getAction() == 0) {
            s65.n6.a(this.f197032d, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            int i16 = ShowImageUI.f196944u;
            this.f197033e.getClass();
        }
        return Boolean.TRUE;
    }
}
