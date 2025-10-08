package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.pm.PackageManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f180533e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f180534f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(t tVar, i1 i1Var, RecyclerView recyclerView) {
        super(1);
        this.f180532d = tVar;
        this.f180533e = i1Var;
        this.f180534f = recyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws PackageManager.NameNotFoundException {
        ((Number) obj).intValue();
        this.f180532d.e(this.f180533e);
        c2 adapter = this.f180534f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
