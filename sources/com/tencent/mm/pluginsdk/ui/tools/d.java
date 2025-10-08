package com.tencent.mm.pluginsdk.ui.tools;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppChooseItemCheckedView f181114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppChooseItemCheckedView appChooseItemCheckedView) {
        super(0);
        this.f181114d = appChooseItemCheckedView;
    }

    @Override // di5.a
    public Object invoke() {
        AppChooseItemCheckedView appChooseItemCheckedView = this.f181114d;
        return ad.b(appChooseItemCheckedView.getContext()).inflate(R.layout.acs, (ViewGroup) appChooseItemCheckedView, false);
    }
}
