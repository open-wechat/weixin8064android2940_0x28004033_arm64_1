package xw4;

import android.view.MenuItem;
import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatFavUI;
import tw4.e1;
import tw4.t4;
import wq4.ji;

/* loaded from: classes7.dex */
public class y implements t4 {

    /* renamed from: d */
    public final /* synthetic */ BizChatFavUI f428132d;

    public y(BizChatFavUI bizChatFavUI) {
        this.f428132d = bizChatFavUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        BizChatFavUI bizChatFavUI = this.f428132d;
        long j16 = bizChatFavUI.f186329m;
        bizChatFavUI.getClass();
        m2.j("MicroMsg.BizChatFavUI", "deleteFromFav", null);
        cu0.h hVarG0 = x2.ya().G0(j16);
        int i17 = hVarG0.field_bitFlag & (-9);
        hVarG0.field_bitFlag = i17;
        m2.j("MicroMsg.BizChatFavUI", "deleteFromFav:bitFlag %s", Integer.valueOf(i17));
        ji jiVar = new ji();
        jiVar.f402388d = hVarG0.field_bizChatServId;
        jiVar.f402393i = hVarG0.field_bitFlag;
        bizChatFavUI.f186333q = e1.P(bizChatFavUI, "", "", true, false, new r(bizChatFavUI, x2.ma().m(hVarG0.field_brandUserName, jiVar, bizChatFavUI)));
    }
}
