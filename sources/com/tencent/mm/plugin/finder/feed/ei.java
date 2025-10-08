package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import wq4.th1;

/* loaded from: classes3.dex */
public final class ei extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.zm f100800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getIntent().hasExtra("liveContact")) {
            boolean booleanExtra = getIntent().getBooleanExtra("isDarkMode", false);
            String stringExtra = getIntent().getStringExtra("fromUsername");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            th1 th1Var = new th1();
            th1Var.parseFrom(getIntent().getByteArrayExtra("liveContact"));
            h0Var.f292782d = th1Var;
            String stringExtra2 = getIntent().getStringExtra("liveId");
            String stringExtra3 = getIntent().getStringExtra("objectId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveProfileWidgetJumpEmptyUIC", "liveIdStr:" + stringExtra2 + ", objectIdStr:" + stringExtra3, null);
            ah0.v.V(new ci(booleanExtra, this, stringExtra, stringExtra2, stringExtra3, h0Var));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.f100800d;
        if (zmVar != null) {
            zmVar.T();
        }
    }
}
