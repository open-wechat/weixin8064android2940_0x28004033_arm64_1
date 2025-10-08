package p05;

import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.conversation.p7;

/* loaded from: classes7.dex */
public class i implements v {

    /* renamed from: d */
    public final BaseConversationUI f323604d;

    /* renamed from: e */
    public final h f323605e;

    /* renamed from: f */
    public long f323606f;

    /* renamed from: g */
    public final g f323607g = new g(this, null);

    public i(BaseConversationUI baseConversationUI, h hVar) {
        this.f323604d = baseConversationUI;
        this.f323605e = hVar;
    }

    @Override // p05.v
    public boolean a(View view, Point point, int i16, long j16, p7 p7Var) throws Resources.NotFoundException {
        cu0.b bVar = p7Var.f195087d;
        if (bVar == null) {
            return false;
        }
        int i17 = point.x;
        int i18 = point.y;
        g gVar = this.f323607g;
        if (gVar.f323597e == null) {
            gVar.f323596d = new d(gVar);
            gVar.f323597e = new o55.r(gVar.f323603n.f323604d);
        }
        gVar.f323600h = bVar;
        gVar.f323601i = bVar.field_brandUserName;
        gVar.f323602m = bVar.field_bizChatId;
        gVar.f323597e.g(view, i16, j16, gVar, gVar.f323596d, i17, i18);
        return true;
    }

    @Override // p05.v
    public void b(p7 p7Var) {
        cu0.b bVar = p7Var.f195087d;
        if (bVar == null) {
            return;
        }
        String str = bVar.field_brandUserName;
        long j16 = bVar.field_bizChatId;
        if (str == null) {
            return;
        }
        this.f323606f = j16;
        Bundle bundle = new Bundle();
        bundle.putLong("key_biz_chat_id", j16);
        bundle.putBoolean("key_need_send_video", false);
        bundle.putBoolean("key_is_biz_chat", true);
        this.f323604d.startChatting(str, bundle, true);
    }
}
