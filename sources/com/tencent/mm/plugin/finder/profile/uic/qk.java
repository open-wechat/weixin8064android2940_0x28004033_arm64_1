package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class qk implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f117266a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f117267b;

    public qk(g4 g4Var, RecyclerView recyclerView) {
        this.f117266a = g4Var;
        this.f117267b = recyclerView;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) throws JSONException {
        if (Math.min(1.0f, (Math.abs(i16) * 1.0f) / appBarLayout.getTotalScrollRange()) < 1.0d) {
            this.f117266a.G3(this.f117267b, false, 10);
        }
    }
}
