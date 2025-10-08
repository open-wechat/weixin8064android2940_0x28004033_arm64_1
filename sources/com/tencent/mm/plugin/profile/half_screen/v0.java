package com.tencent.mm.plugin.profile.half_screen;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.pluginsdk.ui.n2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;
import dv0.f2;
import dv0.y1;
import nt0.b2;

/* loaded from: classes.dex */
public final class v0 implements n2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ModPhoneUI f144774a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f144775b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f144776c;

    public v0(ModPhoneUI modPhoneUI, d3 d3Var, ProfileEditPhoneNumberView profileEditPhoneNumberView) {
        this.f144774a = modPhoneUI;
        this.f144775b = d3Var;
        this.f144776c = profileEditPhoneNumberView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        view.requestFocus();
        MMActivity mMActivity = this instanceof MMActivity ? (MMActivity) this : null;
        if (mMActivity != null) {
            mMActivity.showVKB();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void b() {
        b2.c0(this.f144775b);
        f2 f2VarAa = y1.aa();
        if (f2VarAa != null) {
            f2VarAa.h(7);
            return;
        }
        m2.e("MicroMsg.ModPhoneUIC", "onCancelMatchPhoneMD5() SubCoreSync.getSyncService() is [" + y1.aa() + ']', null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void c() {
        boolean zF = this.f144776c.f();
        ModPhoneUI modPhoneUI = this.f144774a;
        if (zF) {
            TextView textView = modPhoneUI.f144628h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            FlowLayout flowLayout = modPhoneUI.f144627g;
            if (flowLayout != null) {
                flowLayout.setVisibility(0);
            }
        } else {
            TextView textView2 = modPhoneUI.f144628h;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            FlowLayout flowLayout2 = modPhoneUI.f144627g;
            if (flowLayout2 != null) {
                flowLayout2.setVisibility(8);
            }
        }
        onChange();
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void onChange() {
        this.f144774a.onChange();
    }
}
