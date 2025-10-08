package p50;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g extends ow0.g {
    public g(sw0.h hVar) {
        super(hVar);
    }

    @Override // mw0.i
    public void c(Context context, int i16, String bizUsername, String nickname, String str) {
        o.g(context, "context");
        o.g(bizUsername, "bizUsername");
        o.g(nickname, "nickname");
        m2.j("MicroMsg.SubscribeMsgFeatureService", "goToSettingManagerUI bizUsername: %s, nickname: %s", bizUsername, nickname);
        Intent intent = new Intent(context, (Class<?>) BizSubscribeMsgManagerUI.class);
        intent.putExtra("key_biz_username", bizUsername);
        intent.putExtra("key_biz_nickname", nickname);
        intent.putExtra("key_enter_scene", i16);
        intent.putExtra("service_notify_session_id", str);
        intent.putExtra("key_biz_presenter_class", qw0.i.class.getName());
        if (!(context instanceof Activity)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/msgsubscription/SubscribeMsgFeatureService$createInstanceForWxa$1", "goToSettingManagerUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/msgsubscription/SubscribeMsgFeatureService$createInstanceForWxa$1", "goToSettingManagerUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(100);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/feature/msgsubscription/SubscribeMsgFeatureService$createInstanceForWxa$1", "goToSettingManagerUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
