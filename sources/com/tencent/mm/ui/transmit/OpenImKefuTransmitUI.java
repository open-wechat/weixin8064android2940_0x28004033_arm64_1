package com.tencent.mm.ui.transmit;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import b45.k2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class OpenImKefuTransmitUI extends SelectConversationUI {
    @Override // com.tencent.mm.ui.transmit.SelectConversationUI
    public boolean M7() {
        return false;
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new k2(this, null, this.W1, this.f197650y1, this.Z);
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return null;
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getString(R.string.her);
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.Y6(adapterView, view, i16, j16);
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        if (this.f197650y1) {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", x8.c1(this.f197651z1, ","));
            setResult(0, intent);
        }
        super.g7();
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.transmit.SelectConversationUI, com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean booleanExtra = getIntent().getBooleanExtra("KIsMultiSelect", false);
        this.f197650y1 = booleanExtra;
        if (booleanExtra) {
            String stringExtra = getIntent().getStringExtra("Select_Conv_User");
            List linkedList = TextUtils.isEmpty(stringExtra) ? new LinkedList() : x8.P1(stringExtra.split(","));
            this.f197651z1 = linkedList;
            if (linkedList == null) {
                this.f197651z1 = new ArrayList();
            }
            this.A1 = new HashMap();
        }
        super.onCreate(bundle);
    }
}
