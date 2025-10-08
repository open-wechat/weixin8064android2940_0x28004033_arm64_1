package m44;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.teenmode.ui.BindGuardianMsgUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f302488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f302490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f302491g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f302492h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f302493i;

    public e2(t1 t1Var, Context context, String str, String str2, String str3, long j16, int i16) {
        this.f302488d = context;
        this.f302489e = str;
        this.f302490f = str2;
        this.f302491g = str3;
        this.f302492h = j16;
        this.f302493i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent(this.f302488d, (Class<?>) BindGuardianMsgUI.class);
        intent.putExtra("intent_extra_bind_guardian_username", this.f302489e);
        intent.putExtra("intent_extra_bind_ward_username", this.f302490f);
        intent.putExtra("intent_extra_bind_ticket", this.f302491g);
        intent.putExtra("intent_extra_request_time", this.f302492h);
        intent.putExtra("intent_extra_msg_type", this.f302493i);
        intent.putExtra("intent_extra_adult_user", false);
        Context context = this.f302488d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/teenmode/model/TeenModeService$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
