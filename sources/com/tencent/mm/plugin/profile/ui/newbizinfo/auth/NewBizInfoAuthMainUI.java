package com.tencent.mm.plugin.profile.ui.newbizinfo.auth;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.component.UIComponent;
import dg3.k;
import dg3.l;
import gl.d4;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.q1;
import ph5.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/newbizinfo/auth/NewBizInfoAuthMainUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class NewBizInfoAuthMainUI extends MMSecDataActivity {

    /* renamed from: e */
    public String f145135e;

    /* renamed from: f */
    public String f145136f;

    public final String L6() {
        String str = this.f145135e;
        if (str != null) {
            return str;
        }
        o.o(d4.COL_USERNAME);
        throw null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a1r;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        Set setG = setImportUIComponents != null ? q1.g(setImportUIComponents, z.y0(new Class[]{k.class, dg3.z.class})) : null;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return setG;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("Contact_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f145135e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_add_contact_openim_appid");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f145136f = stringExtra2;
        setTitleDividerVis(false);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.c));
        setBackBtn(new l(this));
    }
}
