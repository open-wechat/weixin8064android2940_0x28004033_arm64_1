package com.tencent.mm.plugin.aa.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tenpay.android.wechat.MyKeyboardWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class BaseAAPresenterActivity extends WalletBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public static final int f68291g = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 300);

    /* renamed from: e, reason: collision with root package name */
    public View f68292e;

    /* renamed from: f, reason: collision with root package name */
    public final y55.i f68293f = new y55.i();

    public static void Q6(BaseAAPresenterActivity baseAAPresenterActivity, EditText editText) {
        if (baseAAPresenterActivity.f68292e != null) {
            int[] iArr = new int[2];
            editText.getLocationInWindow(iArr);
            int height = iArr[1] + editText.getHeight();
            int height2 = baseAAPresenterActivity.getWindow().getDecorView().getHeight() - baseAAPresenterActivity.getSupportActionBar().l();
            int i16 = height2 - height;
            Integer numValueOf = Integer.valueOf(height);
            Integer numValueOf2 = Integer.valueOf(height2);
            Integer numValueOf3 = Integer.valueOf(i16);
            int i17 = f68291g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseAAPresenterActivity", "scrollToFormEditPosAfterShowTenPay, editText locationY: %s, height: %s, diff: %s, hardcodeKeyboardHeight: %s", numValueOf, numValueOf2, numValueOf3, Integer.valueOf(i17));
            if (i16 <= 0 || i16 >= i17) {
                return;
            }
            int iB = (i17 - i16) + is4.a.b(baseAAPresenterActivity, 10);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseAAPresenterActivity", "scrollToFormEditPosAfterShowTenPay, scrollDistance: %s", Integer.valueOf(iB));
            baseAAPresenterActivity.f68292e.scrollBy(0, iB);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideTenpayKB() {
        super.hideTenpayKB();
        View view = this.f68292e;
        if (view != null) {
            view.scrollTo(0, 0);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68293f.c(getIntent(), this);
        this.isVKBFirstTimeShown = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        y55.i iVar = this.f68293f;
        iVar.f430125g.dead();
        iVar.e(4);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f68293f.e(3);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f68293f.e(2);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void setEditFocusListener(View view, int i16, boolean z16, boolean z17) {
        View view2;
        this.mKeyboard = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.mKBLayout = findViewById(R.id.o1v);
        View viewFindViewById = findViewById(R.id.tenpay_push_down);
        EditText editText = (EditText) view.findViewById(R.id.pbn);
        if (this.mKeyboard == null || editText == null || (view2 = this.mKBLayout) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/BaseAAPresenterActivity", "setEditFocusListener", "(Landroid/view/View;IZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/aa/ui/BaseAAPresenterActivity", "setEditFocusListener", "(Landroid/view/View;IZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        editText.setOnFocusChangeListener(new z1(this, z16, z17, editText, view, i16));
        editText.setOnClickListener(new a2(this, z16, editText, i16));
        viewFindViewById.setOnClickListener(new b2(this));
    }
}
