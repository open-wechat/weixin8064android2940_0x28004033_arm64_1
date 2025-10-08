package t35;

import android.content.Intent;
import android.content.res.Resources;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import com.tencent.mm.ui.base.TalkRoomPopupNavV2;
import com.tencent.mm.ui.chatting.component.wi;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedList;
import java.util.List;
import nt0.x1;
import p53.u0;
import tw4.i9;
import x03.x0;

/* loaded from: classes7.dex */
public final class y extends c {

    /* renamed from: e, reason: collision with root package name */
    public final nx4.c f360721e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.tipsbar.d f360722f;

    /* renamed from: g, reason: collision with root package name */
    public final v35.t f360723g;

    /* renamed from: h, reason: collision with root package name */
    public final i9 f360724h;

    public y(nx4.c mChattingContext, com.tencent.mm.ui.tipsbar.d tipsBarContext, v35.t processor) {
        kotlin.jvm.internal.o.g(mChattingContext, "mChattingContext");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        kotlin.jvm.internal.o.g(processor, "processor");
        this.f360721e = mChattingContext;
        this.f360722f = tipsBarContext;
        this.f360723g = processor;
        this.f360724h = new x(this);
    }

    @Override // c75.r
    public int e() {
        return R.layout.cxt;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String string;
        String string2;
        boolean z17;
        u35.i item = (u35.i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        TalkRoomPopupNavV2 talkRoomPopupNavV2 = (TalkRoomPopupNavV2) holder.n(R.id.nxy);
        nx4.c cVar2 = this.f360721e;
        talkRoomPopupNavV2.setChattingContext(cVar2);
        talkRoomPopupNavV2.setOnClickListener(this.f360724h);
        String strR = cVar2.r();
        List list2 = item.f369722u;
        if (list2.contains(strR)) {
            string2 = cVar2.q().getString(R.string.k1n);
            talkRoomPopupNavV2.setArrowRotation(0.0f);
            z17 = false;
        } else {
            talkRoomPopupNavV2.setArrowRotation(90.0f);
            talkRoomPopupNavV2.c(-1, 0);
            if (list2.size() == 1) {
                Resources resourcesQ = cVar2.q();
                u0 u0Var = (u0) n0.c(u0.class);
                String str = (String) list2.get(0);
                ((o53.a) u0Var).getClass();
                string = resourcesQ.getString(R.string.k1m, x1.c(str));
            } else {
                string = cVar2.q().getString(R.string.k1o, Integer.valueOf(list2.size()));
            }
            int color = cVar2.q().getColor(R.color.f35342m);
            WeImageView weImageView = talkRoomPopupNavV2.f186100p;
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_location);
                talkRoomPopupNavV2.f186100p.setIconColor(color);
            }
            string2 = string;
            z17 = true;
        }
        LinearLayout linearLayout = talkRoomPopupNavV2.f186094g;
        if (linearLayout != null) {
            if (linearLayout.getVisibility() == 0 && talkRoomPopupNavV2.f186107w == null) {
                talkRoomPopupNavV2.e(true);
            } else {
                talkRoomPopupNavV2.e(false);
            }
        }
        talkRoomPopupNavV2.d(list2);
        talkRoomPopupNavV2.setVisibility(0);
        talkRoomPopupNavV2.setNavContent(string2);
        com.tencent.mm.ui.tipsbar.d dVar = this.f360722f;
        if (dVar.f196710a != com.tencent.mm.ui.tipsbar.c.f196707d && z17) {
            talkRoomPopupNavV2.j("fromBanner", list2, 0L);
        } else {
            talkRoomPopupNavV2.k(0L);
        }
        WeImageView arrowImg = talkRoomPopupNavV2.getArrowImg();
        if (arrowImg != null) {
            arrowImg.setVisibility(dVar.a() ? 8 : 0);
        }
        Button btnEnter = talkRoomPopupNavV2.getBtnEnter();
        if (btnEnter != null) {
            kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
            aVar.pe(btnEnter, "group_msg_set_top_bar_join_btn");
            aVar.ae(btnEnter, 8, 26356);
        }
        this.f360723g.f378100f = talkRoomPopupNavV2;
    }

    @Override // t35.c, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void p(String str) {
        Intent intent = new Intent();
        intent.putExtra("enter_room_username", str);
        intent.setFlags(268435456);
        oq4.l.j(this.f360721e.g(), "talkroom", ".ui.TalkRoomUI", intent, null);
    }

    public final void q(String str) {
        nx4.c cVar = this.f360721e;
        if (gp.b.C(cVar.g()) || gp.b.v(cVar.g()) || gp.b.e(cVar.g())) {
            return;
        }
        if (xv0.d.a() != null) {
            if (((x0) xv0.d.a()).f(cVar.s().h1())) {
                LinkedList linkedListB = ((x0) xv0.d.a()).b(cVar.s().h1());
                if (linkedListB != null && linkedListB.contains(cVar.r())) {
                    r("fromBanner");
                    return;
                }
                g0.INSTANCE.c(10997, 13, 0, 0, 0);
                TalkRoomPopupNav talkRoomPopupNav = this.f360723g.f378100f;
                if (talkRoomPopupNav == null) {
                    m2.j("MicroMsg.ChattingUI.TrackRoomComponent", "talkRoomPopupNav = null.", null);
                    return;
                }
                talkRoomPopupNav.setDialogContent(cVar.q().getString(R.string.f47066c10));
                if (talkRoomPopupNav.f186094g.getVisibility() == 0) {
                    talkRoomPopupNav.k(300L);
                    return;
                } else {
                    talkRoomPopupNav.j("fromBanner", linkedListB, 300L);
                    return;
                }
            }
        }
        r("fromBanner");
    }

    public final void r(String str) {
        this.f360723g.i0();
        ((wi) ((hx4.x1) this.f360721e.f315255c.a(hx4.x1.class))).p0(str);
    }
}
