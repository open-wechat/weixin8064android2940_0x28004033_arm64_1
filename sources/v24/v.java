package v24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import yv0.w;

/* loaded from: classes7.dex */
public class v implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377974d;

    public v(FMessageConversationUI fMessageConversationUI) {
        this.f377974d = fMessageConversationUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FMessageConversationUI fMessageConversationUI = this.f377974d;
        long j16 = fMessageConversationUI.f162274n;
        String str = fMessageConversationUI.f162275o;
        m2.j("MicroMsg.FMessageLogic", "clearFMsgAndFConvByTalker, rowId: %d, talker: %s", Long.valueOf(j16), str);
        m2.j("MicroMsg.FMessageLogic", "clearFMsgAndFConvByTalker, delete fconversation, ret = " + w.aa().x0(j16, str), null);
        m2.j("MicroMsg.FMessageLogic", "clearFMsgAndFConvByTalker, delete fmsginfo, ret = " + w.da().G0(str), null);
    }
}
