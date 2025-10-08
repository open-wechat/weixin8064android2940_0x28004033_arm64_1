package p50;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes13.dex */
public final class f extends ow0.g {
    public f(sw0.h hVar) {
        super(hVar);
    }

    @Override // mw0.i
    public void c(Context context, int i16, String bizUsername, String nickname, String str) {
        o.g(context, "context");
        o.g(bizUsername, "bizUsername");
        o.g(nickname, "nickname");
        Intent intent = new Intent(context, (Class<?>) BizSubscribeMsgManagerUI.class);
        intent.putExtra("key_biz_username", bizUsername);
        intent.putExtra("key_biz_nickname", nickname);
        intent.putExtra("key_biz_presenter_class", "com.tencent.mm.modelbiz.subscribemsg.BizSubscribeMsgSettingPagePresenter");
        intent.putExtra("key_need_update", true);
        intent.putExtra("key_need_load_from_remote", true);
        intent.putExtra("key_enter_scene", i16);
        l.u(context, "com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI", intent, null);
    }
}
