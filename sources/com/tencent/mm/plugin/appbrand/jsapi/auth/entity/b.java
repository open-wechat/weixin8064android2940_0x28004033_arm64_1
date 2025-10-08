package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wd1.h1;
import wq4.ri6;
import wq4.si6;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class b implements p {

    /* renamed from: a, reason: collision with root package name */
    public final ri6 f75020a;

    /* renamed from: b, reason: collision with root package name */
    public final vi5 f75021b;

    public b(ri6 userAvatarInfo, vi5 scopeInfo, n nVar) {
        kotlin.jvm.internal.o.g(userAvatarInfo, "userAvatarInfo");
        kotlin.jvm.internal.o.g(scopeInfo, "scopeInfo");
        this.f75020a = userAvatarInfo;
        this.f75021b = scopeInfo;
        if (nVar != null) {
            LinkedList<si6> avatar_list = userAvatarInfo.f409084d;
            kotlin.jvm.internal.o.f(avatar_list, "avatar_list");
            ArrayList arrayList = new ArrayList(ph5.d0.q(avatar_list, 10));
            for (si6 si6Var : avatar_list) {
                String str = si6Var.f409892e;
                String str2 = si6Var.f409894g;
                String str3 = this.f75021b.f412557d;
                boolean z16 = this.f75020a.f409087g == si6Var.f409891d;
                String avatarurl = si6Var.f409893f;
                kotlin.jvm.internal.o.f(avatarurl, "avatarurl");
                arrayList.add(new h1(0, str, str2, str3, z16, avatarurl, si6Var.f409891d));
            }
            nVar.b(arrayList);
        }
        if (nVar != null) {
            String str4 = this.f75020a.f409090m;
            nVar.c(true, true, "", str4 == null ? "" : str4, a.f75017a);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p
    public void a(h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p
    public void b(View view, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
    }
}
