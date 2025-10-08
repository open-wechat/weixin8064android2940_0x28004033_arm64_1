package t35;

import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MultiTalkRoomPopupNav;
import com.tencent.mm.ui.chatting.component.g2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes7.dex */
public final class r extends c {

    /* renamed from: e, reason: collision with root package name */
    public final nx4.c f360707e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.tipsbar.d f360708f;

    /* renamed from: g, reason: collision with root package name */
    public final v35.r f360709g;

    public r(nx4.c mChattingContext, com.tencent.mm.ui.tipsbar.d tipsBarContext, v35.r processor) {
        kotlin.jvm.internal.o.g(mChattingContext, "mChattingContext");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360707e = mChattingContext;
        this.f360708f = tipsBarContext;
        this.f360709g = processor;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45336c43;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        u35.g item = (u35.g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        com.tencent.mm.ui.tipsbar.d dVar = this.f360708f;
        boolean z17 = dVar.f196711b == com.tencent.mm.ui.tipsbar.e.f196715e;
        nx4.c cVar2 = this.f360707e;
        boolean z18 = ((g2) ((hx4.n) cVar2.f315255c.a(hx4.n.class))).q0() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar2.f315255c.a(hx4.g.class))).M;
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = (MultiTalkRoomPopupNav) holder.n(R.id.jx8);
        multiTalkRoomPopupNav.setChattingContext(cVar2);
        multiTalkRoomPopupNav.setGroupUserName(cVar2.v());
        multiTalkRoomPopupNav.setCurrentSenderUserName(cVar2.r());
        multiTalkRoomPopupNav.setInChatRoom(z18);
        multiTalkRoomPopupNav.h(z17);
        multiTalkRoomPopupNav.setMultiTalkInfo(item.f369719u);
        if (dVar.f196710a == com.tencent.mm.ui.tipsbar.c.f196707d) {
            multiTalkRoomPopupNav.c();
        } else {
            v35.q qVar = item.f369720v;
            if (qVar.f378096a && (!qVar.f378097b.isEmpty())) {
                multiTalkRoomPopupNav.g("", multiTalkRoomPopupNav.b(qVar.f378097b, ""), cVar2.v(), qVar.f378097b.size(), 0L);
            } else {
                multiTalkRoomPopupNav.c();
            }
        }
        WeImageView weImageView = multiTalkRoomPopupNav.f185417e;
        if (weImageView != null) {
            weImageView.setVisibility(dVar.a() ? 8 : 0);
        }
        multiTalkRoomPopupNav.setEnterMultiTalkListener(new q(this));
        View viewFindViewById = multiTalkRoomPopupNav.findViewById(R.id.jvy);
        Button button = viewFindViewById instanceof Button ? (Button) viewFindViewById : null;
        if (button != null) {
            kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
            aVar.pe(button, "group_msg_set_top_bar_join_btn");
            aVar.ae(button, 8, 26356);
        }
        this.f360709g.f378098f = multiTalkRoomPopupNav;
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
