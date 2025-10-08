package v24;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ o55.r f377970d;

    /* renamed from: e */
    public final /* synthetic */ FMessageConversationUI f377971e;

    public s(FMessageConversationUI fMessageConversationUI, o55.r rVar) {
        this.f377971e = fMessageConversationUI;
        this.f377970d = rVar;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        FMessageConversationUI fMessageConversationUI = this.f377971e;
        if (i16 < fMessageConversationUI.f162268e.getHeaderViewsCount()) {
            m2.s("MicroMsg.FMessageConversationUI", "on header view long click, ignore", null);
            return true;
        }
        int headerViewsCount = i16 - fMessageConversationUI.f162268e.getHeaderViewsCount();
        o55.r rVar = this.f377970d;
        FMessageConversationUI fMessageConversationUI2 = this.f377971e;
        rVar.g(view, headerViewsCount, j16, fMessageConversationUI2, fMessageConversationUI2.f162276p, fMessageConversationUI2.f162272i, fMessageConversationUI2.f162273m);
        return true;
    }
}
