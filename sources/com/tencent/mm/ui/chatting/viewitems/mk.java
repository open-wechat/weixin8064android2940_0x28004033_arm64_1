package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes13.dex */
public class mk implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f191799d;

    /* renamed from: e */
    public final /* synthetic */ boolean f191800e;

    /* renamed from: f */
    public final /* synthetic */ ChattingItemDyeingTemplate f191801f;

    public mk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, boolean z16) {
        this.f191801f = chattingItemDyeingTemplate;
        this.f191799d = str;
        this.f191800e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191801f;
        Intent intent = new Intent(chattingItemDyeingTemplate.f190419s.g(), (Class<?>) BizSubscribeMsgManagerUI.class);
        String str = this.f191799d;
        intent.putExtra("key_biz_username", str);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        intent.putExtra("key_biz_nickname", nt0.x1.c(str));
        boolean z16 = this.f191800e;
        if (z16) {
            intent.putExtra("key_biz_presenter_class", qw0.i.class.getName());
        } else {
            intent.putExtra("key_biz_presenter_class", du0.e.class.getName());
            intent.putExtra("key_need_update", false);
            intent.putExtra("key_need_load_from_remote", true);
        }
        intent.putExtra("key_enter_scene", 2);
        oq4.l.x((MMFragmentActivity) chattingItemDyeingTemplate.f190419s.g(), "com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI", intent, z16 ? 100 : 101, new lk(this));
    }
}
