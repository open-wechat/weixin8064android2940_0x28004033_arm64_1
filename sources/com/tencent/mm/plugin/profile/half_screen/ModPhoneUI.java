package com.tencent.mm.plugin.profile.half_screen;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.FlowLayout;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import u70.k2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/ModPhoneUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Lcom/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView;", "<init>", "()V", "com/tencent/mm/plugin/profile/half_screen/q0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ModPhoneUI extends BaseRemarkUI<ProfileEditPhoneNumberView> {

    /* renamed from: r */
    public static final q0 f144648r = new q0(null);

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) this.f144629i;
        if (profileEditPhoneNumberView != null) {
            return profileEditPhoneNumberView.e();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) throws Resources.NotFoundException {
        int i16;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        com.tencent.mm.plugin.profile.j1 j1Var = com.tencent.mm.plugin.profile.j1.f144791a;
        j1Var.h(contact, getIntent());
        ProfileEditPhoneNumberView profileEditPhoneNumberView = new ProfileEditPhoneNumberView(this);
        profileEditPhoneNumberView.setBackgroundResource(R.drawable.aih);
        profileEditPhoneNumberView.f179525d = contact;
        String stringExtra = getIntent().getStringExtra("contact_phone_number_by_md5");
        if (stringExtra == null) {
            stringExtra = j1Var.i(contact, getIntent());
        }
        String stringExtra2 = getIntent().getStringExtra("contact_phone_number_list");
        if (stringExtra2 == null) {
            stringExtra2 = contact.f248423x1;
            m2.j("MicroMsg.ModPhoneUIC", "is null phone, mContactPhoneNumberList: %s, mContactPhoneNumberByMD5: %s, ", stringExtra2, stringExtra);
        }
        profileEditPhoneNumberView.f179512e = stringExtra;
        profileEditPhoneNumberView.f179513f = stringExtra2;
        if (x8.K0(stringExtra)) {
            i16 = 0;
        } else {
            profileEditPhoneNumberView.b(profileEditPhoneNumberView.f179512e, true, false);
            i16 = 1;
        }
        if (!x8.K0(profileEditPhoneNumberView.f179513f)) {
            String[] strArrC = com.tencent.mm.contact.a.c(profileEditPhoneNumberView.f179525d, profileEditPhoneNumberView.f179513f);
            profileEditPhoneNumberView.f179514g = strArrC;
            if (strArrC != null) {
                int i17 = i16;
                while (true) {
                    String[] strArr = profileEditPhoneNumberView.f179514g;
                    if (i17 >= strArr.length + i16) {
                        break;
                    }
                    profileEditPhoneNumberView.b(strArr[i17 - i16].trim(), false, false);
                    i17++;
                }
                i16 = i17;
            }
        }
        if (i16 < 5) {
            profileEditPhoneNumberView.g();
        } else {
            profileEditPhoneNumberView.d();
        }
        profileEditPhoneNumberView.f179517m = new v0(this, contact, profileEditPhoneNumberView);
        ArrayList<String> phoneNumberList = profileEditPhoneNumberView.getPhoneNumberList();
        if (phoneNumberList == null || phoneNumberList.isEmpty()) {
            profileEditPhoneNumberView.post(new w0(profileEditPhoneNumberView));
        }
        TextView textView = this.f144628h;
        if (textView != null) {
            textView.setText(is4.a.r(this, R.string.gy4));
        }
        TextView textView2 = this.f144628h;
        if (textView2 != null) {
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = is4.a.f(this, R.dimen.cn);
            }
            textView2.setLayoutParams(marginLayoutParams);
        }
        return profileEditPhoneNumberView;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        q0 q0Var = f144648r;
        ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) this.f144629i;
        q0Var.a(d3Var, profileEditPhoneNumberView != null ? profileEditPhoneNumberView.getPhoneNumberList() : null);
        return true;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return 3L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return R.string.o0k;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        u0 u0Var = new u0(this);
        ProfileEditPhoneNumberView profileEditPhoneNumberView = (ProfileEditPhoneNumberView) this.f144629i;
        if (profileEditPhoneNumberView == null) {
            u0Var.invoke();
            return;
        }
        FlowLayout flowLayout = this.f144627g;
        if (flowLayout == null) {
            u0Var.invoke();
            return;
        }
        String str = this.f144631n;
        if (str == null) {
            u0Var.invoke();
            return;
        }
        flowLayout.setVisibility(0);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(k2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((k2) c1VarA).J3(str, new r0(profileEditPhoneNumberView), new s0(profileEditPhoneNumberView), flowLayout, new t0(profileEditPhoneNumberView, this));
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k2.class);
    }
}
