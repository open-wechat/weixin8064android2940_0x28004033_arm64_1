package com.tencent.mm.plugin.webview.model;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class t2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f173052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vi5 f173053e;

    public t2(u2 u2Var, vi5 vi5Var) {
        this.f173052d = u2Var;
        this.f173053e = vi5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws Resources.NotFoundException {
        Bundle bundle = (Bundle) obj;
        u2 u2Var = this.f173052d;
        wd1.o oVar = u2Var.f173066c;
        ArrayList arrayList = new ArrayList();
        String string = bundle.getString("userName", "");
        String string2 = u2Var.f173064a.getResources().getString(R.string.a07);
        String str = this.f173053e.f412557d;
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String string3 = bundle.getString("userIcon", "");
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        arrayList.add(new wd1.h1(0, string, string2, str, true, com.tencent.mm.modelavatar.y.e(string3, null, false), 0));
        oVar.setSelectListItem(arrayList);
        u2Var.f173065b.b(u2Var.f173066c);
    }
}
