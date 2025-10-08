package p62;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveWecoinHotLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class c3 extends UIComponent {

    /* renamed from: d */
    public final String f324669d;

    /* renamed from: e */
    public FinderLiveChargeIncomeContract.Presenter f324670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324669d = "FinderLiveChargeAnchorIncomeUIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ap4;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String str = this.f324669d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onCreate", null);
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setSelfNavigationBarVisible(8);
        }
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
        long longExtra = getActivity().getIntent().getLongExtra("KEY_LIVE_ID", 0L);
        long longExtra2 = getActivity().getIntent().getLongExtra("KEY_OBJECT_ID", 0L);
        String stringExtra = getActivity().getIntent().getStringExtra("KEY_OBJECT_NONCE_ID");
        String str2 = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getActivity().getIntent().getStringExtra("KEY_SESSION_ID");
        String str3 = stringExtra2 != null ? stringExtra2 : "";
        boolean booleanExtra = getActivity().getIntent().getBooleanExtra("KEY_IF_USE_NEW_VALUE", false);
        if (longExtra == 0 || longExtra2 == 0 || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "onCreate: error parameter liveId = " + longExtra + ", objectId = " + longExtra2 + ", objectNonceId = " + str2 + ", sessionId:" + str3, null);
            getActivity().finish();
            return;
        }
        this.f324670e = new FinderLiveChargeIncomeContract.Presenter(new FinderLiveWecoinHotLoader(longExtra, longExtra2, str2, 1, Boolean.valueOf(booleanExtra)));
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        FinderLiveChargeIncomeContract.Presenter presenter = this.f324670e;
        if (presenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderLiveChargeIncomeContract.ViewCallback viewCallback = new FinderLiveChargeIncomeContract.ViewCallback(mMActivity, presenter);
        FinderLiveChargeIncomeContract.Presenter presenter2 = this.f324670e;
        if (presenter2 != null) {
            presenter2.c(viewCallback);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324669d, "onDestroy", null);
        FinderLiveChargeIncomeContract.Presenter presenter = this.f324670e;
        if (presenter != null) {
            if (presenter != null) {
                presenter.onDetach();
            } else {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }
    }
}
