package com.tencent.mm.openim.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import oh5.n;
import ox0.a1;
import ox0.b1;
import ox0.c1;
import p55.d;
import tw4.a;
import tw4.e1;
import wq4.k4;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/openim/ui/OpenIMKefuConfirmUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes7.dex */
public final class OpenIMKefuConfirmUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final c1 f68105e = new c1(this);

    /* renamed from: f, reason: collision with root package name */
    public boolean f68106f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.boj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f68105e.b();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        k4 k4Var;
        super.onCreate(bundle);
        getController().H0(gk.a(getContext().getResources().getColor(R.color.aaw), 0));
        View viewFindViewById = findViewById(R.id.c_4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/openim/ui/OpenIMKefuConfirmUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/openim/ui/OpenIMKefuConfirmUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Intent intent = getIntent();
        c1 c1Var = this.f68105e;
        c1Var.f322850o = intent;
        String str = null;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = intent != null ? (OpenIMKefuStartConversationRequest) intent.getParcelableExtra("key_start_conversation_request") : null;
        c1Var.f322838c = openIMKefuStartConversationRequest;
        Object[] objArr = new Object[2];
        if (openIMKefuStartConversationRequest != null && (k4Var = openIMKefuStartConversationRequest.f68090i) != null) {
            str = k4Var.f402867d;
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(c1Var.j());
        m2.j("MicroMsg.OpenIMKefuConfirmController", "onCreate url: %s, confirmPageType: %s", objArr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f68106f) {
            return;
        }
        this.f68106f = true;
        c1 c1Var = this.f68105e;
        if (c1Var.f322838c == null) {
            c1Var.f322848m.a(3, 5, "request invalid");
            c1Var.g(5, "request invalid");
            return;
        }
        Activity activity = c1Var.f322836a;
        c1Var.f322849n = e1.P(activity, "", activity.getString(R.string.f46439vx), false, true, new a1(c1Var));
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = c1Var.f322838c;
        o.d(openIMKefuStartConversationRequest);
        if (((Number) ((n) c1Var.f322843h).getValue()).intValue() == 8) {
            l.d(h2.f293122d, null, null, new b1(c1Var, openIMKefuStartConversationRequest, null), 3, null);
        } else {
            c1Var.e(openIMKefuStartConversationRequest);
        }
    }
}
