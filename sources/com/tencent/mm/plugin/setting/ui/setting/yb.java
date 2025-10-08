package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.container.MMCommonActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class yb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ cc f152234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(cc ccVar) {
        super(0);
        this.f152234d = ccVar;
    }

    @Override // di5.a
    public Object invoke() {
        cc ccVar = this.f152234d;
        Activity context = ccVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        rb rbVar = (rb) zVar.a((AppCompatActivity) context).a(rb.class);
        String str = ccVar.f151447d;
        if (str == null) {
            str = "";
        }
        rbVar.getClass();
        rbVar.M3();
        Intent intent = new Intent(rbVar.getContext(), (Class<?>) MMCommonActivity.class);
        intent.putExtra("change_bind_email", str);
        d05.j0.a(intent, wb.class);
        d05.j0.a(intent, rb.class);
        j45.t.e(intent, true);
        Activity context2 = rbVar.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsEmailCgiUIC", "changeEmailAddress", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/setting/ui/setting/SettingsEmailCgiUIC", "changeEmailAddress", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
