package du0;

import android.content.Intent;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes13.dex */
public final class a implements uw0.d {

    /* renamed from: a */
    public final /* synthetic */ e f216041a;

    /* renamed from: b */
    public final /* synthetic */ MMActivity f216042b;

    public a(e eVar, MMActivity mMActivity) {
        this.f216041a = eVar;
        this.f216042b = mMActivity;
    }

    @Override // uw0.d
    public void a(SubscribeMsgTmpItem item, int i16) {
        o.g(item, "item");
        e eVar = this.f216041a;
        eVar.getClass();
        MMActivity activity = this.f216042b;
        o.g(activity, "activity");
        activity.mmSetOnActivityResultCallback(new b(eVar, i16));
        Intent intent = new Intent();
        intent.putExtra("key_data", item);
        intent.putExtra("key_status_subscribed", item.f67687m == 1);
        intent.putExtra("key_from_biz", true);
        intent.putExtra("key_biz_username", eVar.f216053g);
        intent.putExtra("key_template_id", item.f67683f);
        intent.putExtra("key_report_info", eVar.f216054h);
        l.v(activity, "com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI", intent, 1);
    }

    @Override // uw0.d
    public boolean b(SubscribeMsgTmpItem item) {
        o.g(item, "item");
        this.f216041a.getClass();
        return item.f67687m == 1;
    }
}
