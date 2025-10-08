package cy4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotificationHalfScreenChattingUIC f206854d;

    public b0(NotificationHalfScreenChattingUIC notificationHalfScreenChattingUIC) {
        this.f206854d = notificationHalfScreenChattingUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationHalfScreenChattingUIC notificationHalfScreenChattingUIC = this.f206854d;
        notificationHalfScreenChattingUIC.getIntent().setClass(notificationHalfScreenChattingUIC.getContext(), ChattingUI.class);
        Activity context = notificationHalfScreenChattingUIC.getContext();
        Intent intent = notificationHalfScreenChattingUIC.getIntent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/half/NotificationHalfScreenChattingUIC$getMenuItemClickListener$1$onRealClick$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/half/NotificationHalfScreenChattingUIC$getMenuItemClickListener$1$onRealClick$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
