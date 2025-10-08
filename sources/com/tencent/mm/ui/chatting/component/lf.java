package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class lf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f187743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nf f187744f;

    public lf(nf nfVar, com.tencent.mm.storage.i8 i8Var, MsgQuoteItem msgQuoteItem) {
        this.f187744f = nfVar;
        this.f187742d = i8Var;
        this.f187743e = msgQuoteItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nf nfVar = this.f187744f;
        nfVar.getClass();
        String str = nfVar.f187847h;
        long j16 = nfVar.f187846g;
        ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) nfVar.f186947d.f315255c.a(hx4.w.class))).O0(str, j16, false, true, false, is4.a.b(nfVar.f186947d.g(), 120), false, hy4.m.ACTION_POSITION);
        nfVar.i0();
        com.tencent.mm.storage.i8 i8Var = this.f187742d;
        if (i8Var != null) {
            int type = i8Var.getType();
            MsgQuoteItem msgQuoteItem = this.f187743e;
            switch (type) {
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                case 1048625:
                case 419430449:
                case 436207665:
                case 754974769:
                case 771751985:
                case 805306417:
                case 822083633:
                case 855638065:
                case 939524145:
                case 973078577:
                case 975175729:
                case 1040187441:
                case 1090519089:
                case 1157627953:
                case 1174405169:
                case 1224736817:
                case 1241514033:
                    rn0.q qVarU = rn0.q.u(i8Var.j());
                    if (qVarU == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QuoteMsgTongueComponent", "appMsgContent is null", null);
                        break;
                    } else {
                        ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).ma(lw.k0.f301132h, msgQuoteItem, Integer.valueOf(qVarU.f347435i), str);
                        break;
                    }
                default:
                    ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).ma(lw.k0.f301132h, msgQuoteItem, 0, str);
                    break;
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/QuoteMsgTongueComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
