package com.tencent.mm.ui.transmit;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.n9;
import java.lang.reflect.InvocationTargetException;
import rg0.a2;
import tw4.a;

@a2
@a(7)
/* loaded from: classes7.dex */
public class SelectConversationDirectSelectUI extends SelectConversationUI {
    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        this.f197620e2 = true;
        String stringExtra = getIntent().getStringExtra("Select_Conv_User");
        if (x8.K0(stringExtra)) {
            throw new IllegalArgumentException("not provide username for share. please use pure SelectConversationUI");
        }
        setContentViewVisibility(8);
        overridePendingTransition(0, 0);
        n9.e(getWindow());
        n9.c(getWindow(), false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setBackGroundColorResource(R.color.f36036su);
        x7(stringExtra);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
    }
}
