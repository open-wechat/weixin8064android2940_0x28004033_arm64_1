package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class b60 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public View f125818d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f125819e;

    /* renamed from: f, reason: collision with root package name */
    public final int f125820f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f125821g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b60(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125820f = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119077j3).getValue()).p()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.b60.B3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getIntent().getIntExtra("report_scene", 0) == 22) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpeedGuideUIC", "FinderScanPreviewLogic hide speedGuide", null);
        }
    }
}
