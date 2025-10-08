package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes8.dex */
final class f4 extends e6 {
    public f4(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo) {
        super(context, k6Var, wxaAttributes$WxaVersionInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.e6
    public void J() throws Resources.NotFoundException {
        super.J();
        String string = getContext().getString(R.string.it);
        int iD = is4.a.d(getContext(), R.color.u);
        int iD2 = is4.a.d(getContext(), R.color.aaw);
        this.f84452y.setMainTitle(string);
        this.f84452y.setForegroundStyle("white");
        this.f84452y.setForegroundColor(iD2);
        F(iD, false, true);
        setBackgroundResource(R.color.u);
    }
}
