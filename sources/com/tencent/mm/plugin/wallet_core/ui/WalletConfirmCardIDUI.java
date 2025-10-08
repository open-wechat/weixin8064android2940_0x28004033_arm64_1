package com.tencent.mm.plugin.wallet_core.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.bankcard.TenpaySegmentEditText;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class WalletConfirmCardIDUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Button f169966e;

    /* renamed from: f, reason: collision with root package name */
    public TenpaySegmentEditText f169967f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f169968g = true;

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.wallet_core.model.i1.a();
        getInput().remove("key_bankcard_cropimg");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45600d65;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String string = getInput().getString("key_bankcard_id");
        String string2 = getInput().getString("key_bankcard_des");
        Bitmap bitmap = (Bitmap) getInput().getParcelable("key_bankcard_cropimg");
        if (TextUtils.isEmpty(string)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletConfirmCardIDUI", "cardID is empty", null);
            finish();
            return;
        }
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletConfirmCardIDUI", "cardID bitmap is null", null);
            finish();
            return;
        }
        setMMTitle(R.string.kkd);
        this.f169966e = (Button) findViewById(R.id.kao);
        TenpaySegmentEditText tenpaySegmentEditText = (TenpaySegmentEditText) findViewById(R.id.f40746d60);
        this.f169967f = tenpaySegmentEditText;
        tenpaySegmentEditText.setText(string, string2);
        this.mKeyboard = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.mKBLayout = findViewById(R.id.o1v);
        ((ImageView) findViewById(R.id.b_v)).setImageBitmap(bitmap);
        this.f169967f.setKeyboard(this.mKeyboard);
        this.mKeyboard.setXMode(0);
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f169967f.getWindowToken(), 0);
        View view = this.mKBLayout;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f169967f.setOnClickListener(new d4(this));
        this.f169966e.setOnClickListener(new e4(this, this.f169967f.get3DesEncrptData()));
        this.mKeyboard = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.mKBLayout = findViewById(R.id.o1v);
        View viewFindViewById = findViewById(R.id.tenpay_push_down);
        if (this.mKeyboard != null && this.mKBLayout != null) {
            viewFindViewById.setOnClickListener(new f4(this));
        }
        this.f169967f.setFocusable(false);
        this.f169967f.setFocusableInTouchMode(true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        initView();
        setBackBtn(new c4(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Bundle bundle = new Bundle();
        boolean z16 = getInput().getBoolean("key_is_reset_with_new_card", false);
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.z) {
                jf4.z zVar = (jf4.z) n1Var;
                bundle.putBoolean("key_need_area", zVar.f279767i == 1);
                bundle.putBoolean("key_need_profession", zVar.f279768m == 1);
                bundle.putParcelableArray("key_profession_list", zVar.f279769n);
                bundle.putBoolean("key_need_country", zVar.f279770o == 1);
                bundle.putStringArray("key_country_excludes", zVar.f279771p);
                ElementQuery elementQuery = zVar.f279763e;
                if (elementQuery != null) {
                    if (elementQuery.f169624p && elementQuery.c()) {
                        tw4.e1.i(this, R.string.kfs, R.string.f46545yv);
                        return true;
                    }
                    bundle.putBoolean("key_is_reset_with_new_card", z16);
                    bundle.putString("bank_name", zVar.f279763e.f169616e);
                    bundle.putParcelable("elemt_query", zVar.f279763e);
                    bundle.putString("key_card_id", this.f169967f.getEncryptDataWithHash(false));
                    com.tencent.mm.wallet_core.a.d(this, bundle);
                    return true;
                }
                bundle.putBoolean("key_is_reset_with_new_card", z16);
                bundle.putString("bank_name", "");
                bundle.putParcelable("elemt_query", new ElementQuery());
                bundle.putString("key_card_id", this.f169967f.getEncryptDataWithHash(false));
                com.tencent.mm.wallet_core.a.d(this, bundle);
            }
        } else if (i17 == 1 && (n1Var instanceof jf4.z)) {
            bundle.putString("bank_name", "");
            bundle.putBoolean("key_is_reset_with_new_card", z16);
            bundle.putParcelable("elemt_query", new ElementQuery());
            bundle.putString("key_card_id", this.f169967f.getEncryptDataWithHash(false));
            com.tencent.mm.wallet_core.a.d(this, bundle);
            return true;
        }
        return false;
    }
}
