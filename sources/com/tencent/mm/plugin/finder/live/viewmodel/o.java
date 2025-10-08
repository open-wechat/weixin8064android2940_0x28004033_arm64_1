package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class o extends com.tencent.mm.plugin.finder.live.view.t1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f110834n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity appCompatActivity, u uVar) {
        super((MMActivity) appCompatActivity, null, null);
        this.f110834n = uVar;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.t1, td2.a, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public int getLiveRole() {
        ((s) this.f110834n.f110976r).getClass();
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.t1, com.tencent.mm.live.view.BaseLivePluginLayout
    public int getRelativeLayoutId() {
        return R.layout.anh;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.t1, com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public void statusChange(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        ((s) this.f110834n.f110976r).statusChange(status, bundle);
    }
}
