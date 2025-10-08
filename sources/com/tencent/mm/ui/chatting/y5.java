package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public class y5 extends q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        int i16 = gtVar.f191157o;
        String str = gtVar.f191158p;
        String str2 = gtVar.f191159q;
        String str3 = gtVar.f191160r;
        String str4 = gtVar.f191161s;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DesignerClickListener", "topic id is zero.", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("geta8key_username", cVar.v());
        intent.putExtra("rawUrl", gtVar.f191164v);
        intent.putExtra("topic_id", i16);
        intent.putExtra("topic_name", str);
        intent.putExtra("topic_desc", str2);
        intent.putExtra("topic_icon_url", str3);
        intent.putExtra("topic_ad_url", str4);
        intent.putExtra("extra_scence", 22);
        oq4.l.j(cVar.g(), "emoji", ".ui.EmojiStoreTopicUI", intent, null);
    }
}
