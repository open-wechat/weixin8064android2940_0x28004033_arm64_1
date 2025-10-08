package od0;

import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tenpay.android.wechat.OnPasswdInputListener;
import com.tenpay.android.wechat.TenpaySecureEditText;
import xc3.r;

/* loaded from: classes10.dex */
public class e implements OnPasswdInputListener {

    /* renamed from: a */
    public final /* synthetic */ TenpaySecureEditText f317960a;

    /* renamed from: b */
    public final /* synthetic */ UIPageFragmentActivity f317961b;

    public e(UIPageFragmentActivity uIPageFragmentActivity, TenpaySecureEditText tenpaySecureEditText) {
        this.f317961b = uIPageFragmentActivity;
        this.f317960a = tenpaySecureEditText;
    }

    @Override // com.tenpay.android.wechat.OnPasswdInputListener
    public void onDone() {
        TenpaySecureEditText.EditState editState = this.f317960a.getEditState();
        TenpaySecureEditText.EditState editState2 = TenpaySecureEditText.EditState.PASSWORD;
        r rVar = r.INSTANCE;
        UIPageFragmentActivity uIPageFragmentActivity = this.f317961b;
        if (editState == editState2) {
            int i16 = UIPageFragmentActivity.f64153v;
            uIPageFragmentActivity.getClass();
            rVar.la(true);
        } else {
            int i17 = UIPageFragmentActivity.f64153v;
            uIPageFragmentActivity.getClass();
            rVar.la(false);
        }
    }
}
