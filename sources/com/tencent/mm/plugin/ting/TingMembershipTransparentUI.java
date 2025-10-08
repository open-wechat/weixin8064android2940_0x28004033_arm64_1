package com.tencent.mm.plugin.ting;

import android.app.Activity;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import b94.b1;
import b94.c1;
import b94.v0;
import com.tencent.mm.R;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.plugin.ting.uic.h0;
import com.tencent.mm.plugin.ting.uic.j0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.pigeon.ting.TingWecoinSubscribeStatus;
import d05.z;
import f74.x4;
import f74.y4;
import gf5.f00;
import gf5.i00;
import gf5.j00;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.o1;
import ph5.q1;
import tw4.a;
import urgen.ur_0025.UR_B0D8;
import v74.e;
import v74.y;
import vj.ga;
import vj.ia;

@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/TingMembershipTransparentUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingMembershipTransparentUI extends MMActivity {

    /* renamed from: e */
    public final g f164629e = h.a(new y4(this));

    /* renamed from: f */
    public boolean f164630f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, o1.a(j0.class));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.f164630f = true;
        m2.j("MicroMsg.TingMembershipTransparentUI", "onUserCancel", null);
        ResultReceiver resultReceiver = (ResultReceiver) ((n) this.f164629e).getValue();
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("key_result_status", TingWecoinSubscribeStatus.CANCEL.ordinal());
            resultReceiver.send(0, bundle);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        j00 j00Var;
        super.onCreate(bundle);
        TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = (TingMemberShipSubscribeRequest) getIntent().getParcelableExtra("key_membership_request");
        if (tingMemberShipSubscribeRequest == null) {
            ResultReceiver resultReceiver = (ResultReceiver) ((n) this.f164629e).getValue();
            if (resultReceiver != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("key_result_status", TingWecoinSubscribeStatus.FAIL.ordinal());
                resultReceiver.send(0, bundle2);
                return;
            }
            return;
        }
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        j0 j0Var = (j0) z.f207384a.a(context).a(j0.class);
        x4 x4Var = new x4(this);
        j0Var.getClass();
        j0Var.D3();
        v74.z zVar = (v74.z) ((n) j0Var.f164800d).getValue();
        Activity context2 = j0Var.getContext();
        h0 h0Var = new h0(j0Var, tingMemberShipSubscribeRequest, x4Var);
        zVar.getClass();
        o.g(context2, "context");
        if (!(context2 instanceof FragmentActivity)) {
            h0Var.a(new ga(ia.f383106f, null));
            return;
        }
        m2.j("MicroMsg.TingMembershipHelper", "startMembershipSubscribe request: " + tingMemberShipSubscribeRequest, null);
        f00 f00Var = tingMemberShipSubscribeRequest.f50564e;
        if (f00Var != null) {
            zVar.e((FragmentActivity) context2, tingMemberShipSubscribeRequest, f00Var, h0Var);
            return;
        }
        if (tingMemberShipSubscribeRequest.f50563d == null) {
            m2.e("MicroMsg.TingMembershipHelper", "startMembershipSubscribe fetchJoinInfo requestScene invalid", null);
            h0Var.a(new ga(ia.f383106f, null));
            return;
        }
        r3 r3VarG = r3.g(context2, context2.getString(R.string.vx), true, 0, null);
        r3VarG.show();
        Integer num = tingMemberShipSubscribeRequest.f50563d;
        o.d(num);
        int iIntValue = num.intValue();
        y yVar = new y(r3VarG, tingMemberShipSubscribeRequest, zVar, context2, h0Var);
        StringBuilder sb6 = new StringBuilder("fetchMembershipJoinInfo requestScene: ");
        sb6.append(iIntValue);
        sb6.append('(');
        switch (iIntValue) {
            case 0:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeDefault;
                break;
            case 1:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeAutoPlayer;
                break;
            case 2:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeDiscoverTopToast;
                break;
            case 3:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeMembershipPage;
                break;
            case 4:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeUserPageDiscover;
                break;
            case 5:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAuto;
                break;
            case 6:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeTryWording;
                break;
            case 7:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoAD;
                break;
            case 8:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeUserPageDiscoverTopToast;
                break;
            case 9:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoBindQQMusic;
                break;
            case 10:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeUserPageDiscoverGoBindQQMusic;
                break;
            case 11:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeBindQQMusicRecharge;
                break;
            case 12:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoQQMusicGreenVip;
                break;
            case 13:
                j00Var = j00.kMMListenMembershipSchemeGetRequestTypeVipLimitFreeIcon;
                break;
            default:
                j00Var = null;
                break;
        }
        sb6.append(j00Var);
        sb6.append(')');
        m2.j("MicroMsg.TingMembershipHelper", sb6.toString(), null);
        i00 i00Var = new i00();
        i00Var.f240840f = iIntValue;
        i00Var.f240842h[4] = true;
        b1 b1Var = (b1) ((n) zVar.f380090a).getValue();
        if (b1Var != null) {
            e eVar = new e(yVar);
            byte[] byteArray = i00Var.toByteArray();
            v0 v0Var = new v0();
            v0Var.f13523m = eVar;
            long cppPointer = ((c1) b1Var).getCppPointer();
            o.d(byteArray);
            UR_B0D8.UR_561C(cppPointer, byteArray, v0Var);
        }
    }
}
