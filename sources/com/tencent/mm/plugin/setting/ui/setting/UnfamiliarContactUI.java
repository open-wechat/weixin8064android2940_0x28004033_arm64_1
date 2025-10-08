package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.TextButtonPreference;

/* loaded from: classes.dex */
public class UnfamiliarContactUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public boolean f151367e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f151368f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f151369g;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50472ck;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(R.string.j0i);
        setBackBtn(new hp(this));
        ((CheckPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_half_year_not_chat")).R = 0;
        ((CheckPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_has_not_same_chatroom")).R = 0;
        ((CheckPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_half_year_not_response")).R = 0;
        ((TextButtonPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_next_step")).H(false);
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        if (preference instanceof CheckPreference) {
            CheckPreference checkPreference = (CheckPreference) preference;
            if (preference.f186190q.equals("settings_half_year_not_chat")) {
                boolean z16 = this.f151367e;
                checkPreference.K = !z16;
                this.f151367e = !z16;
            } else if (preference.f186190q.equals("settings_has_not_same_chatroom")) {
                boolean z17 = this.f151369g;
                checkPreference.K = !z17;
                this.f151369g = !z17;
            } else if (preference.f186190q.equals("settings_half_year_not_response")) {
                boolean z18 = this.f151368f;
                checkPreference.K = !z18;
                this.f151368f = !z18;
            }
            ((TextButtonPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_next_step")).H(this.f151367e || this.f151369g || this.f151368f);
        } else if (preference.f186190q.equals("settings_next_step")) {
            Intent intent = new Intent(this, (Class<?>) UnfamiliarContactDetailUI.class);
            intent.putExtra("half_year_not_chat", this.f151367e);
            intent.putExtra("half_year_not_response", this.f151368f);
            intent.putExtra("has_not_same_chatroom", this.f151369g);
            startActivityForResult(intent, 291);
        }
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        return true;
    }
}
