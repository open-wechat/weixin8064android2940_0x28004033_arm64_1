package od0;

import com.tencent.kinda.framework.widget.base.BaseFrActivity;
import com.tencent.kinda.framework.widget.base.BaseFragment;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TenpaySecureEditText;
import xc3.r;

/* loaded from: classes10.dex */
public class c implements BaseFrActivity.IWalletTenpayKBStateCallBackListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UIPageFragmentActivity f317959a;

    public c(UIPageFragmentActivity uIPageFragmentActivity) {
        this.f317959a = uIPageFragmentActivity;
    }

    @Override // com.tencent.kinda.framework.widget.base.BaseFrActivity.IWalletTenpayKBStateCallBackListener
    public void onCallBackKinda(boolean z16, float f16, BaseFragment baseFragment) {
        UIPageFragmentActivity uIPageFragmentActivity = this.f317959a;
        if (baseFragment == null) {
            baseFragment = uIPageFragmentActivity.f64156g.getCurrent();
        }
        float fC = f16 <= 0.0f ? 230.0f : is4.a.c(uIPageFragmentActivity.getContext(), (int) f16);
        if (baseFragment != null) {
            boolean z17 = false;
            if (!z16) {
                baseFragment.onKeyboardShow(false, (int) fC);
                return;
            }
            baseFragment.onKeyboardShow(true, (int) fC);
            if (uIPageFragmentActivity.f64164r) {
                return;
            }
            MyKeyboardWindow keyboard = uIPageFragmentActivity.getKeyboard();
            TenpaySecureEditText tenpaySecureEditText = uIPageFragmentActivity.getTenpaySecureEditText();
            if (keyboard == null || tenpaySecureEditText == null) {
                m2.j("MicroMsg.UIPageFragmentActivity", "Keyboard or EditText not found", null);
            } else {
                g gVar = new g(null);
                keyboard.setOnTouchListener(gVar);
                r.INSTANCE.jg(new d(uIPageFragmentActivity, gVar));
                tenpaySecureEditText.setOnPasswdInputListener(new e(uIPageFragmentActivity, tenpaySecureEditText));
                z17 = true;
            }
            uIPageFragmentActivity.f64164r = z17;
        }
    }
}
