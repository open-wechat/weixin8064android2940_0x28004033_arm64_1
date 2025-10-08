package d35;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashSet;
import nt0.kc;

/* loaded from: classes.dex */
public final class k4 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        x25.l0 l0Var = new x25.l0();
        l0Var.f419612q = com.tencent.mm.sdk.platformtools.r4.H("message_fold_config2").n("fold_button_status_int_sync", 65536) != 65536;
        l0Var.f419613r = com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072;
        getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String stringExtra = getIntent().getStringExtra("titile");
        if (stringExtra == null) {
            stringExtra = "";
        }
        l0Var.f419604f = stringExtra;
        Intent intent = getIntent();
        h5.e();
        l0Var.f419605g = intent.getIntExtra("list_attr", h5.f193825a);
        l0Var.f419606h = getIntent().getIntExtra("list_type", -1);
        l0Var.f419608m = getIntent().getIntExtra("min_limit_num", 0);
        l0Var.f419607i = getIntent().getIntExtra("max_limit_num", -1);
        String stringExtra2 = getIntent().getStringExtra("label_source");
        l0Var.f419603e = stringExtra2 != null ? stringExtra2 : "";
        String stringExtra3 = getIntent().getStringExtra("already_select_contact");
        if (stringExtra3 != null) {
            if (!(!wk5.n0.K(stringExtra3))) {
                stringExtra3 = null;
            }
            String str = stringExtra3;
            if (str != null) {
                for (String str2 : wk5.n0.b0(str, new String[]{","}, false, 0, 6, null)) {
                    l0Var.f419610o.add(str2);
                    l0Var.f419619x.put(str2, Long.valueOf(kc.c()));
                }
            }
        }
        String stringExtra4 = getIntent().getStringExtra("block_contact");
        HashSet hashSet = l0Var.f419611p;
        if (stringExtra4 != null) {
            hashSet.addAll(wk5.n0.b0(stringExtra4, new String[]{","}, false, 0, 6, null));
        }
        String stringExtra5 = getIntent().getStringExtra("always_select_contact");
        if (stringExtra5 != null) {
            l0Var.f419609n.addAll(wk5.n0.b0(stringExtra5, new String[]{","}, false, 0, 6, null));
        }
        l0Var.E = getIntent().getBooleanExtra("ForwardParams_ForwardByUIC", false);
        l0Var.F = getIntent().getIntExtra("Select_Conv_Type", 3);
        String stringExtra6 = getIntent().getStringExtra("Select_block_List");
        if (stringExtra6 != null) {
            hashSet.addAll(wk5.n0.b0(stringExtra6, new String[]{","}, false, 0, 6, null));
        }
        return l0Var;
    }
}
