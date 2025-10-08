package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;
import java.io.UnsupportedEncodingException;

/* loaded from: classes7.dex */
public final class f4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145220d;

    public f4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145220d = contactWidgetTabBizInfo;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(it, "it");
        v vVar = this.f145220d.f145160w;
        if (vVar == null) {
            return true;
        }
        vVar.e();
        return true;
    }
}
