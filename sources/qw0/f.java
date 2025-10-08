package qw0;

import android.content.Intent;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes13.dex */
public final class f implements uw0.d {

    /* renamed from: a */
    public final /* synthetic */ i f340554a;

    /* renamed from: b */
    public final /* synthetic */ MMActivity f340555b;

    public f(i iVar, MMActivity mMActivity) {
        this.f340554a = iVar;
        this.f340555b = mMActivity;
    }

    @Override // uw0.d
    public void a(SubscribeMsgTmpItem item, int i16) {
        o.g(item, "item");
        i iVar = this.f340554a;
        iVar.getClass();
        MMActivity activity = this.f340555b;
        o.g(activity, "activity");
        iVar.h(item);
        iVar.j(2);
        activity.mmSetOnActivityResultCallback(new g(iVar, i16));
        Intent intent = new Intent(activity, (Class<?>) SubscribeMsgDetailUI.class);
        intent.putExtra("key_data", item);
        intent.putExtra("key_status_subscribed", item.f67687m == 1);
        l.v(activity, "com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI", intent, iVar.f340561b);
    }

    @Override // uw0.d
    public boolean b(SubscribeMsgTmpItem item) {
        o.g(item, "item");
        this.f340554a.getClass();
        return item.f67687m == 1;
    }
}
