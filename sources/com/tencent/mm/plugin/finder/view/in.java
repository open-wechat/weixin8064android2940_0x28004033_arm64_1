package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.Map;

/* loaded from: classes2.dex */
public final class in implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f124388a;

    public in(FinderVideoLayout finderVideoLayout) {
        this.f124388a = finderVideoLayout;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return ph5.b1.d(new oh5.l("playpercent", Integer.valueOf(this.f124388a.getPlayPercent() * 100)));
    }
}
