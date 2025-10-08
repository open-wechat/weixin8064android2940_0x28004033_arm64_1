package xw4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatFavUI;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class p implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ m5 f428113d;

    /* renamed from: e */
    public final /* synthetic */ BizChatFavUI f428114e;

    public p(BizChatFavUI bizChatFavUI, m5 m5Var) {
        this.f428114e = bizChatFavUI;
        this.f428113d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < this.f428114e.f186325f.getHeaderViewsCount()) {
            m2.s("MicroMsg.BizChatFavUI", "on header view long click, ignore", null);
            return true;
        }
        m5 m5Var = this.f428113d;
        BizChatFavUI bizChatFavUI = this.f428114e;
        m5Var.b(view, i16, j16, bizChatFavUI, bizChatFavUI.f186327h);
        return true;
    }
}
