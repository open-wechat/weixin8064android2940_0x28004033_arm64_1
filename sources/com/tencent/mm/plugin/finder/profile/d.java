package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonFinderProfileIsAuthor;
import com.tencent.mm.ui.MMActivity;
import java.util.HashSet;
import v55.c1;

/* loaded from: classes2.dex */
public final class d extends jd0 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f116408a;

    /* renamed from: b, reason: collision with root package name */
    public final int f116409b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f116410c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f116411d;

    public d(Activity context, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f116408a = context;
        this.f116409b = i16;
        this.f116410c = z16;
        oh5.h.a(c.f116404d);
        this.f116411d = new HashSet();
    }

    public static final boolean f(d dVar) {
        Activity context = dVar.f116408a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return kotlin.jvm.internal.o.b(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername(), np2.c.e(context)) || c1.f378898a.g(new RepairerConfigEmoticonFinderProfileIsAuthor()) == 1;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderProfileAllLayoutConfig$getItemConvertFactory$1(this, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public m2 c() {
        return new b(this);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, this.f116409b);
        gridLayoutManager.setItemPrefetchEnabled(true);
        return gridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }
}
