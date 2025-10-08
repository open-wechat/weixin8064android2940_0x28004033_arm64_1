package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public class n9 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197302d;

    public n9(ShowImageUI showImageUI) {
        this.f197302d = showImageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        float fB = is4.a.b(this.f197302d.getContext(), 12);
        if (view != null) {
            view.setOutlineProvider(new t55.a(true, false, fB));
        }
        if (view == null) {
            return null;
        }
        view.setClipToOutline(true);
        return null;
    }
}
