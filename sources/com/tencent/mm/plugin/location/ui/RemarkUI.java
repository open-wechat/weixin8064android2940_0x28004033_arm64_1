package com.tencent.mm.plugin.location.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.MMTextInputUI;
import dl.d4;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes9.dex */
public class RemarkUI extends MMTextInputUI {
    @Override // com.tencent.mm.ui.tools.MMTextInputUI
    public void L6(CharSequence charSequence) {
        long longExtra = getIntent().getLongExtra("kFavInfoLocalId", -1L);
        if (longExtra > 0) {
            String string = charSequence == null ? "" : charSequence.toString();
            m2.j("MicroMsg.MMTextInputUI", "same remark[%s]", string);
            if (string.equals(getIntent().getStringExtra("kRemark"))) {
                return;
            }
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212559c = -2;
            d4Var.f212562f = Long.toString(longExtra);
            d4Var.f212561e = string;
            String str = d4Var.f212562f;
            doFavoriteEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.tools.MMTextInputUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdu;
    }

    @Override // com.tencent.mm.ui.tools.MMTextInputUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.ggs);
        String stringExtra = getIntent().getStringExtra("Kwebmap_locaion");
        if (!x8.K0(stringExtra)) {
            ((TextView) findViewById(R.id.inw)).setText(stringExtra);
            return;
        }
        View viewFindViewById = findViewById(R.id.ina);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/RemarkUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/location/ui/RemarkUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
