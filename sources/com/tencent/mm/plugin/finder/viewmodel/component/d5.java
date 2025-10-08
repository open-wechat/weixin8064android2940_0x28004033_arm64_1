package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class d5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public xm2.j7 f126064d;

    /* renamed from: e, reason: collision with root package name */
    public Long f126065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderAudioPlayStateMgrUIC", "[FinderAudioPlayStateMgrUIC] onCreate " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderAudioPlayStateMgrUIC", "[FinderAudioPlayStateMgrUIC] onStart " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderAudioPlayStateMgrUIC", "[FinderAudioPlayStateMgrUIC] onStop " + hashCode(), null);
    }
}
