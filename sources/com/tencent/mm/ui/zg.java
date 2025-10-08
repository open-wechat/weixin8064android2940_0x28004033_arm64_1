package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class zg extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final zg f199317d = new zg();

    public zg() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) it;
        String string = mMSwitchBtn.getContext().getResources().getString(R.string.hca);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = mMSwitchBtn.getContext().getResources().getString(R.string.hc_);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return mMSwitchBtn.f197967x ? string : string2;
    }
}
