package pw0;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class t extends ow0.g {
    public t() {
        super(null);
    }

    @Override // ow0.g, mw0.i
    public void a(String bizUsername, SubscribeMsgTmpItem tmpItem, mw0.g gVar) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(tmpItem, "tmpItem");
        m2.s("MicroMsg.SubscribeMsgServiceProxy", "switchSubscribeStatus not implemented in non-mm process", null);
    }

    @Override // ow0.g, mw0.i
    public void b(String bizUsername, List subscribeMsgList, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(subscribeMsgList, "subscribeMsgList");
        m2.s("MicroMsg.SubscribeMsgServiceProxy", "saveSubscribeMsgUiStatus not implemented in non-mm process", null);
    }

    @Override // mw0.i
    public void c(Context context, int i16, String bizUsername, String nickname, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        m2.s("MicroMsg.SubscribeMsgServiceProxy", "goToSettingManagerUI not implemented in non-mm process", null);
    }

    @Override // ow0.g, mw0.i
    public void d(Context context, String str, String str2, Bundle extra) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extra, "extra");
        super.d(context, str, str2, extra);
    }

    @Override // ow0.g, mw0.i
    public void e(String bizUsername, String templateId) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        m2.s("MicroMsg.SubscribeMsgServiceProxy", "isTemplateMsgSubscribed not implemented in non-mm process", null);
    }

    @Override // ow0.g, mw0.i
    public void f(String bizUsername, boolean z16) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        m2.s("MicroMsg.SubscribeMsgServiceProxy", "updateLocalSwitchOpened not implemented in non-mm process", null);
    }

    @Override // ow0.g, mw0.i
    public void g(Context context, int i16, int i17, String bizAppId, Bundle bundle) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bizAppId, "bizAppId");
        super.g(context, i16, i17, bizAppId, bundle);
    }
}
