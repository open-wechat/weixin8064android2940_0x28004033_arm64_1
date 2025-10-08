package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public class bb implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197052d;

    public bb(ShowVideoUI showVideoUI) {
        this.f197052d = showVideoUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        float fB = is4.a.b(this.f197052d.getContext(), 0);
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
