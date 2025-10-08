package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class n60 implements com.tencent.mm.plugin.finder.view.hq {

    /* renamed from: a */
    public final /* synthetic */ p60 f127169a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f127170b;

    /* renamed from: c */
    public final /* synthetic */ List f127171c;

    /* renamed from: d */
    public final /* synthetic */ long f127172d;

    public n60(p60 p60Var, BaseFinderFeed baseFinderFeed, List list, long j16) {
        this.f127169a = p60Var;
        this.f127170b = baseFinderFeed;
        this.f127171c = list;
        this.f127172d = j16;
    }

    @Override // com.tencent.mm.plugin.finder.view.hq
    public void a(com.tencent.mm.plugin.finder.view.iq optionItem, Context context) {
        kotlin.jvm.internal.o.g(optionItem, "optionItem");
        kotlin.jvm.internal.o.g(context, "context");
        long j16 = this.f127172d;
        List list = optionItem.f124411d;
        if (list != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            s60 s60Var = (s60) zVar.a((AppCompatActivity) context).e(s60.class);
            if (s60Var != null) {
                s60Var.G3(j16, list);
            }
        } else {
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            s60 s60Var2 = (s60) zVar2.a((AppCompatActivity) context).e(s60.class);
            if (s60Var2 != null) {
                s60Var2.G3(j16, new ArrayList());
            }
        }
        p60 p60Var = this.f127169a;
        BaseFinderFeed baseFinderFeed = this.f127170b;
        int size = this.f127171c.size();
        d05.z zVar3 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s60 s60Var3 = (s60) zVar3.a((AppCompatActivity) context).e(s60.class);
        p60Var.E3(context, baseFinderFeed, "view_clk", size, s60Var3 != null ? s60Var3.C3(j16) : null);
    }
}
