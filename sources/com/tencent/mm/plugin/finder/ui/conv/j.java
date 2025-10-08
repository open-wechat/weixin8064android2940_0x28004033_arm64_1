package com.tencent.mm.plugin.finder.ui.conv;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.y;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.tools.m5;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j implements y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f121344d;

    public j(k kVar) {
        this.f121344d = kVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return false;
        }
        k kVar = this.f121344d;
        new m5(kVar.f121345a).a(view, new h(kVar), new i(baseFinderFeed, kVar), null);
        return true;
    }
}
