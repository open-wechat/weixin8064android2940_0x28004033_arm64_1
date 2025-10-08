package h13;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.report.service.g0;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class j extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f258065d;

    /* renamed from: e, reason: collision with root package name */
    public String f258066e;

    /* renamed from: f, reason: collision with root package name */
    public String f258067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f258065d = "";
        this.f258066e = "";
        this.f258067f = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED");
        getActivity().setResult(-1, intent);
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        vc5.g.c("MicroMsg.SendRedCoverAppMsgUIC", "onCreate");
        this.f258065d = String.valueOf(getIntent().getStringExtra("KSendRedCoverAppMsgRequestUrl"));
        getIntent().getIntExtra("KSendRedCoverAppMsgRequestCode", 217);
        this.f258066e = String.valueOf(getIntent().getStringExtra("KSendRedCoverAppMsgSessionId"));
        this.f258067f = String.valueOf(getIntent().getStringExtra("KSendRedCoverAppMsgCoverId"));
        g0.INSTANCE.c(29977, 1, this.f258067f, "", this.f258066e);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new i(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }
}
