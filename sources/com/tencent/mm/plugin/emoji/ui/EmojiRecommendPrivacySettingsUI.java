package com.tencent.mm.plugin.emoji.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CustomEmotionRecognitionSwitchStruct;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmojiRecommendPrivacySettingsUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class EmojiRecommendPrivacySettingsUI extends MMActivity {
    public final void K6(String itemName, View root, MMSwitchBtn mMSwitchBtn) {
        kotlin.jvm.internal.o.g(itemName, "itemName");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(mMSwitchBtn, "switch");
        root.setContentDescription(mMSwitchBtn.f197967x ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.efy, itemName) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.efx, itemName));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a3e;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents == null) {
            return null;
        }
        Set setU0 = ph5.n0.U0(setImportUIComponents);
        setU0.add(m2.class);
        return setU0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle(R.string.bxe);
        setBackBtn(new n2(this));
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(R.id.cot);
        com.tencent.mm.storage.l4 l4Var = com.tencent.mm.storage.l4.f183600d;
        mMSwitchBtn.setCheck(l4Var.da());
        String string = ((TextView) findViewById(R.id.sqi)).getText().toString();
        View viewFindViewById = findViewById(R.id.sqj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        K6(string, viewFindViewById, mMSwitchBtn);
        mMSwitchBtn.setSwitchListener(new o2(this, mMSwitchBtn));
        MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) findViewById(R.id.sqh);
        mMSwitchBtn2.setCheck(l4Var.fa());
        String string2 = ((TextView) findViewById(R.id.sqf)).getText().toString();
        View viewFindViewById2 = findViewById(R.id.sqg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        K6(string2, viewFindViewById2, mMSwitchBtn2);
        mMSwitchBtn2.setSwitchListener(new p2(this, mMSwitchBtn2));
        TextView textView = (TextView) findViewById(R.id.tcj);
        ArrayList arrayList = new ArrayList();
        String string3 = getContext().getResources().getString(R.string.d6s);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        arrayList.add(string3);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ((w90.e) xVar).vb(getContext(), arrayList, textView.getText().toString(), ph5.c0.k(textView.getText().toString()), textView);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onEnterAnimationComplete() throws Resources.NotFoundException {
        super.onEnterAnimationComplete();
        if (com.tencent.mm.storage.l4.f183600d.ya()) {
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(R.id.cot);
            MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) findViewById(R.id.sqh);
            mMSwitchBtn2.setCheck(false);
            mMSwitchBtn.setCheck(false);
            CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct = new CustomEmotionRecognitionSwitchStruct();
            customEmotionRecognitionSwitchStruct.f53035d = 3;
            customEmotionRecognitionSwitchStruct.f53036e = 1L;
            customEmotionRecognitionSwitchStruct.k();
            q2 q2Var = new q2(mMSwitchBtn2, mMSwitchBtn);
            r2 r2Var = r2.f92688d;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(this, 0, 0, false);
            o3Var.k(LayoutInflater.from(this).inflate(R.layout.a3d, (ViewGroup) null, false), 0, 0);
            o3Var.f198538g.findViewById(R.id.lss).setOnClickListener(new x3(o3Var, r2Var));
            o3Var.f198538g.findViewById(R.id.bq).setOnClickListener(new y3(o3Var, q2Var));
            try {
                ViewParent parent = o3Var.f198538g.getParent().getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).findViewById(R.id.ohv).setOnClickListener(z3.f93040d);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmotionRecommendPrivacy", "Unable to disable windowCloseOnTouchOutside", null);
            }
            String string = getString(R.string.nb2);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            TextView textView = (TextView) o3Var.f198538g.findViewById(R.id.cus);
            ArrayList arrayList = new ArrayList();
            String string2 = getResources().getString(R.string.d6s);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            arrayList.add(string2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).vb(this, arrayList, textView.getText().toString(), ph5.c0.k(string), textView);
            o3Var.A();
        }
    }
}
