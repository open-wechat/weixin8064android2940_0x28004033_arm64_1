package o80;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.chatting.q5;
import d05.j0;
import java.util.Objects;
import kotlin.jvm.internal.o;
import tw4.e1;

/* loaded from: classes4.dex */
public final class b extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        if (intent != null) {
            intent.getFlags();
        }
        super.onNewIntent(intent);
        if (intent != null ? intent.getBooleanExtra("KEY_START_FROM_LANDING_UIC", false) : false) {
            e1.x(getActivity(), getActivity().getResources().getString(R.string.b5p), "", getActivity().getResources().getString(R.string.b5m), a.f317290d);
            if (!(getActivity() instanceof LauncherUI) || intent == null) {
                return;
            }
            intent.setFlags(intent.getFlags() & (-67108865));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        super.onStartActivityForResult(intent, i16, bundle);
        i8 i8Var = (i8) q5.f190061f.get();
        if (m2.k()) {
            Objects.toString(intent != null ? intent.getExtras() : null);
            Objects.toString(bundle);
            Objects.toString(intent != null ? intent.getComponent() : null);
        } else {
            StringBuilder sb6 = new StringBuilder("onStartActivityForResult() click MsgId:");
            sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
            sb6.append(" msgSrvId:");
            sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
            m2.j("MRevokeChat.HomePageUIC", sb6.toString(), null);
        }
        if (i8Var != null) {
            if (intent != null) {
                intent.putExtra("KEY_CLICK_MSG_ID", i8Var.getMsgId());
            }
            if (intent != null) {
                intent.putExtra("KEY_CLICK_MSG_TALKER", i8Var.V0());
            }
            if (intent != null) {
                intent.putExtra("KEY_CLICK_MSG_SRV_ID", i8Var.P0());
            }
        }
        if (intent != null) {
            j0.a(intent, RevokeChattingLandingPageUIC.class);
        }
        if (intent != null) {
            intent.putExtra("KEY_HOME_PAGE_CLS", getActivity().getClass().getName());
        }
    }
}
