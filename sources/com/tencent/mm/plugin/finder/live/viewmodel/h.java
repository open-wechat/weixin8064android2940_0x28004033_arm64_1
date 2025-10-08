package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class h extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f110671d;

    /* renamed from: e, reason: collision with root package name */
    public String f110672e;

    /* renamed from: f, reason: collision with root package name */
    public String f110673f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110671d = "Finder.FinderGameLiveAuthPostLiveUIC";
        this.f110672e = "";
        this.f110673f = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("KEY_POST_LIVE_APPID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f110672e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_POST_LIVE_JSON");
        this.f110673f = stringExtra2 != null ? stringExtra2 : "";
        com.tencent.mm.sdk.platformtools.m2.j(this.f110671d, "appid:" + this.f110672e + ", json:" + this.f110673f, null);
    }
}
