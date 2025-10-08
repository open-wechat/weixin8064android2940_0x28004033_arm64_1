package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m5 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Context f61381e;

    /* renamed from: f */
    public final /* synthetic */ String f61382f;

    /* renamed from: g */
    public final /* synthetic */ im.c f61383g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(Context context, String str, im.c cVar) {
        super(1, null);
        this.f61381e = context;
        this.f61382f = str;
        this.f61383g = cVar;
    }

    @Override // p53.a
    public void a(View view) {
        Context context = this.f61381e;
        Intent intent = new Intent(context, (Class<?>) SelectedMemberChattingRecordUI.class);
        intent.putExtra("RoomInfo_Id", this.f61382f);
        im.c cVar = this.f61383g;
        intent.putExtra("room_member", cVar.f270834d);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.iem));
        Context context2 = this.f61381e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationItemHolder$onBindViewHolder$6$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationItemHolder$onBindViewHolder$6$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("base_chatroom_invite_manage_viewhistory", view, ph5.b1.d(new oh5.l("Invitee_username", cVar.f270834d)), 25772);
    }
}
