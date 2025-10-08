package com.tencent.mm.plugin.profile;

import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.ButtonPreference;
import nt0.y7;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class j0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f144790a;

    public j0(l lVar) {
        this.f144790a = lVar;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws JSONException {
        l lVar = this.f144790a;
        MMActivity mMActivity = lVar.f144801d;
        if (mMActivity == null || mMActivity.isFinishing()) {
            return;
        }
        lVar.k(lVar.f144803f, (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) lVar.f144803f).h("contact_profile_header_normal"), (ButtonPreference) ((com.tencent.mm.ui.base.preference.h0) lVar.f144803f).h("contact_profile_send"), (ButtonPreference) ((com.tencent.mm.ui.base.preference.h0) lVar.f144803f).h("contact_profile_add_contact"));
        lVar.j();
    }
}
