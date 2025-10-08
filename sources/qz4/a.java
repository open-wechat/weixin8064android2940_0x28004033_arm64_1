package qz4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f341261d;

    public a(Intent intent) {
        this.f341261d = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.ChattingMainUI", "[onNewIntent] ui: forceRebuild", null);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f341261d);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/variants/ChattingMainUI$onNewIntent$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/variants/ChattingMainUI$onNewIntent$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
