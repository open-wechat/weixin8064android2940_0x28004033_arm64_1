package h13;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends ob3.a {

    /* renamed from: d */
    public String f258054d;

    /* renamed from: e */
    public String f258055e;

    /* renamed from: f */
    public boolean f258056f;

    /* renamed from: g */
    public int f258057g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f258054d = "";
        this.f258055e = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f258057g && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("KEY_FINISH_ACTIVITY_REASON");
            if (o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED")) {
                return;
            }
            if (!o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_PAY_SUCCESS")) {
                vc5.g.c("MicroMsg.QuickSendRedPacketUIC", "unknown finish activity reason, do nothing");
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_PAY_SUCCESS");
            getActivity().setResult(-1, intent2);
            getActivity().finish();
        }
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
        vc5.g.c("MicroMsg.QuickSendRedPacketUIC", "onCreate");
        this.f258054d = String.valueOf(getIntent().getStringExtra("KQuickSendRedPacketMaterialId"));
        this.f258055e = String.valueOf(getIntent().getStringExtra("KQuickSendRedPacketSessionId"));
        this.f258056f = getIntent().getBooleanExtra("KQuickSendRedPacketFromMakeSkinMiniProgram", false);
        this.f258057g = getIntent().getIntExtra("KQuickSendRedPacketRequestCode", 215);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new d(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }
}
