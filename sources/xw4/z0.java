package xw4;

import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import tw4.e1;
import wq4.ji;

/* loaded from: classes7.dex */
public class z0 implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ String f428134a;

    /* renamed from: b */
    public final /* synthetic */ BizChatroomInfoUI f428135b;

    public z0(BizChatroomInfoUI bizChatroomInfoUI, String str) {
        this.f428135b = bizChatroomInfoUI;
        this.f428134a = str;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        int i16 = BizChatroomInfoUI.I;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428135b;
        bizChatroomInfoUI.getClass();
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        if (!strTrim.equals(this.f428134a)) {
            if (strTrim.length() == 0) {
                e1.S(bizChatroomInfoUI.getContext(), bizChatroomInfoUI.getString(R.string.i42));
                return false;
            }
            new UpdateSearchIndexAtOnceEvent().e();
            cu0.h hVar = bizChatroomInfoUI.f186363z;
            bizChatroomInfoUI.f186355r = hVar.field_chatName;
            bizChatroomInfoUI.f186362y = hVar.field_bitFlag;
            hVar.field_chatName = strTrim;
            x2.ya().d1(bizChatroomInfoUI.f186363z);
            ji jiVar = new ji();
            jiVar.f402388d = bizChatroomInfoUI.f186363z.field_bizChatServId;
            jiVar.f402391g = strTrim;
            jiVar.f402393i = bizChatroomInfoUI.f186362y;
            x2.ma().m(bizChatroomInfoUI.f186363z.field_brandUserName, jiVar, bizChatroomInfoUI);
            bizChatroomInfoUI.R6();
            ((com.tencent.mm.ui.base.preference.h0) bizChatroomInfoUI.f186346f).notifyDataSetChanged();
        }
        return true;
    }
}
