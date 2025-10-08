package p62;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveWecoinHotLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class jb extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderLiveWeCoinHotConstract.Presenter f324870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b1y;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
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
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getActivity().getIntent().getStringExtra("KEY_SESSION_ID");
        String str2 = stringExtra2 != null ? stringExtra2 : "";
        boolean booleanExtra = getActivity().getIntent().getBooleanExtra("KEY_IF_USE_NEW_VALUE", false);
        if (longExtra == 0 || longExtra2 == 0 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e(d05.o.TAG, "onCreate: error parameter liveId = " + longExtra + ", objectId = " + longExtra2 + ", objectNonceId = " + str + ", sessionId:" + str2, null);
            getActivity().finish();
            return;
        }
        this.f324870d = new FinderLiveWeCoinHotConstract.Presenter(new FinderLiveWecoinHotLoader(longExtra, longExtra2, str, 0, Boolean.valueOf(booleanExtra)));
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        FinderLiveWeCoinHotConstract.Presenter presenter = this.f324870d;
        if (presenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderLiveWeCoinHotConstract.ViewCallback viewCallback = new FinderLiveWeCoinHotConstract.ViewCallback(mMActivity, presenter);
        FinderLiveWeCoinHotConstract.Presenter presenter2 = this.f324870d;
        if (presenter2 != null) {
            presenter2.c(viewCallback);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderLiveWeCoinHotConstract.Presenter presenter = this.f324870d;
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
