package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class s extends AutoFillListPopupWindowBase {

    /* renamed from: u, reason: collision with root package name */
    public final Context f86092u;

    public s(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        this.f86092u = context;
        this.f86026b.setInputMethodMode(2);
        this.f86026b.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.ber));
        this.f86044t = true;
        this.f86026b.setFocusable(false);
        this.f86033i = false;
        this.f86034j = true;
        this.f86026b.setAnimationStyle(R.anim.f34586a2);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.autofill.AutoFillListPopupWindowBase
    public void c() {
        super.c();
    }
}
