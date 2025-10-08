package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(g4 g4Var) {
        super(0);
        this.f117159d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f117159d.getActivity().findViewById(R.id.fz8);
        if (viewFindViewById == null) {
            return null;
        }
        viewFindViewById.setOnClickListener(new m3(viewFindViewById));
        return viewFindViewById;
    }
}
