package qo4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import nt0.y7;

/* loaded from: classes.dex */
public class e0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f338497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f338498b;

    public e0(Intent intent, Context context) {
        this.f338497a = intent;
        this.f338498b = context;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeepLinkHelper", "getContact fail, %s", str);
            return;
        }
        Intent intent = this.f338497a;
        intent.putExtra("Chat_User", str);
        try {
            Context context = this.f338498b;
            if (context != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/DeepLinkHelper$5", "getContactCallBack", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/DeepLinkHelper$5", "getContactCallBack", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                Context context2 = a3.f181960a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/DeepLinkHelper$5", "getContactCallBack", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "com/tencent/mm/pluginsdk/DeepLinkHelper$5", "getContactCallBack", "(Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeepLinkHelper", e16, "", "");
        }
    }
}
