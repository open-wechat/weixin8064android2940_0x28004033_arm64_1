package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChattingUIPhotoInfoEvent;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import dl.co;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

@ym.c(exportInterface = hx4.m0.class)
/* loaded from: classes7.dex */
public class s9 extends a implements hx4.m0, d30.a0, s20.e {

    /* renamed from: h */
    public static Boolean f188075h;

    /* renamed from: e */
    public final IListener f188076e;

    /* renamed from: f */
    public final com.tencent.mm.sdk.platformtools.e4 f188077f;

    /* renamed from: g */
    public final com.tencent.mm.ui.chatting.gallery.l3 f188078g;

    public s9() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f188076e = new IListener<ChattingUIPhotoInfoEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.GetImageComponent$1
            {
                this.__eventId = -1102125916;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.storage.i8 i8Var;
                char c16;
                int[] iArr;
                ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = (ChattingUIPhotoInfoEvent) iEvent;
                if (chattingUIPhotoInfoEvent instanceof ChattingUIPhotoInfoEvent) {
                    dl.i2 i2Var = chattingUIPhotoInfoEvent.f51390g;
                    com.tencent.mm.storage.i8 i8Var2 = i2Var.f213120a;
                    int i16 = i2Var.f213121b;
                    s9 s9Var = this.f186919d;
                    int firstVisiblePosition = s9Var.f186947d.o().getFirstVisiblePosition();
                    int lastVisiblePosition = s9Var.f186947d.o().getLastVisiblePosition();
                    int iMax = Math.max(firstVisiblePosition, 0);
                    int iMax2 = Math.max(lastVisiblePosition, 0);
                    if (iMax < 0 || iMax2 >= s9Var.f186947d.o().q().getCount()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.GetImageComponent", "invalid position %d-%d, cnt:%d", Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(s9Var.f186947d.o().q().getCount()));
                    } else {
                        int i17 = iMax;
                        while (i17 <= iMax2) {
                            com.tencent.mm.storage.i8 i8Var3 = (com.tencent.mm.storage.i8) s9Var.f186947d.o().q().getItem(i17);
                            if (i8Var2 == null || i8Var3 == null || i8Var3.getMsgId() != i8Var2.getMsgId()) {
                                i8Var = i8Var2;
                            } else {
                                View viewD = ((BaseChattingUIFragment) s9Var.f186947d.f315265m).j0().D(i17, iMax);
                                if (viewD == null) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.GetImageComponent", "[getPhotoInfo] getChildAt(%d)", Integer.valueOf((i17 - iMax) + s9Var.f186947d.m()));
                                } else {
                                    View viewFindViewById = (i8Var2.L2() || i8Var2.isVideo() || i8Var2.X2() || i8Var2.P2()) ? viewD.findViewById(R.id.bkg) : i8Var2.r2() ? viewD.findViewById(R.id.bjs) : null;
                                    if (viewFindViewById != null) {
                                        int[] iArr2 = new int[2];
                                        viewFindViewById.getLocationOnScreen(iArr2);
                                        if (s9.f188075h == null) {
                                            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_chat_drag_anim, 0) == 1;
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.GetImageComponent", "getDragStatusConfig,openStatus:%s", Boolean.valueOf(z16));
                                            if (z16) {
                                                s9.f188075h = Boolean.TRUE;
                                            } else {
                                                s9.f188075h = Boolean.FALSE;
                                            }
                                        }
                                        if (!s9.f188075h.booleanValue()) {
                                            i8Var = i8Var2;
                                            c16 = 1;
                                            iArr = iArr2;
                                        } else if (i16 == 1) {
                                            ArrayList arrayList = new ArrayList();
                                            ThreadLocal threadLocal = je0.c.f279565a;
                                            arrayList.add(4);
                                            Collections.reverse(arrayList);
                                            View view = viewFindViewById;
                                            i8Var = i8Var2;
                                            c16 = 1;
                                            iArr = iArr2;
                                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GetImageComponent", "getPhotoInfo", "(Lcom/tencent/mm/storage/MsgInfo;ILcom/tencent/mm/autogen/events/ChattingUIPhotoInfoEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                                            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GetImageComponent", "getPhotoInfo", "(Lcom/tencent/mm/storage/MsgInfo;ILcom/tencent/mm/autogen/events/ChattingUIPhotoInfoEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        } else {
                                            i8Var = i8Var2;
                                            c16 = 1;
                                            iArr = iArr2;
                                            if (i16 == 2) {
                                                ArrayList arrayList2 = new ArrayList();
                                                ThreadLocal threadLocal2 = je0.c.f279565a;
                                                arrayList2.add(0);
                                                Collections.reverse(arrayList2);
                                                View view2 = viewFindViewById;
                                                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/GetImageComponent", "getPhotoInfo", "(Lcom/tencent/mm/storage/MsgInfo;ILcom/tencent/mm/autogen/events/ChattingUIPhotoInfoEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                                ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/GetImageComponent", "getPhotoInfo", "(Lcom/tencent/mm/storage/MsgInfo;ILcom/tencent/mm/autogen/events/ChattingUIPhotoInfoEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            }
                                        }
                                        int i18 = iArr[0];
                                        dl.j2 j2Var = chattingUIPhotoInfoEvent.f51391h;
                                        j2Var.f213223a = i18;
                                        j2Var.f213224b = iArr[c16];
                                        j2Var.f213225c = viewFindViewById.getWidth();
                                        j2Var.f213226d = viewFindViewById.getHeight();
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.GetImageComponent", "getPhotoInfo img:%s, status:%s", Integer.valueOf(viewFindViewById.hashCode()), Integer.valueOf(i16));
                                    }
                                }
                                i8Var = i8Var2;
                            }
                            i17++;
                            i8Var2 = i8Var;
                        }
                    }
                }
                return false;
            }
        };
        this.f188077f = new com.tencent.mm.sdk.platformtools.e4(new n9(this), false);
        this.f188078g = com.tencent.mm.ui.chatting.gallery.k3.f189066a;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f188076e.alive();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f188077f.d();
        this.f188076e.dead();
        com.tencent.mm.ui.chatting.gallery.l3 l3Var = this.f188078g;
        l3Var.f189094c.clear();
        ((on0.f) l3Var.f189092a).e(new com.tencent.mm.ui.chatting.gallery.j3(l3Var));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f188077f.d();
        this.f188076e.dead();
        com.tencent.mm.ui.chatting.gallery.l3 l3Var = this.f188078g;
        l3Var.f189094c.clear();
        ((on0.f) l3Var.f189092a).e(new com.tencent.mm.ui.chatting.gallery.j3(l3Var));
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        nx4.c cVar;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || bitmap == null || (cVar = this.f186947d) == null) {
            return;
        }
        cVar.p().post(new o9(this));
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        if (!ze3.a.a()) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.c2.ga().d(this);
        }
        boolean z16 = i18 == 0 && i19 == 0;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).fa(j17, str, z16, false);
        ((we3.n) ((xe3.e) bv4.n0.c(xe3.e.class))).f391488y.a(j16, j17, z16);
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j17);
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class));
        HashMap map = (HashMap) kVar.N;
        if (map.containsKey(Long.valueOf(j17))) {
            if (((HashMap) kVar.P).containsKey(Long.valueOf(j17))) {
                WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j17));
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    Object tag = view.getTag();
                    if (tag instanceof vz4.h2) {
                        Activity activityG = kVar.I.g();
                        vz4.h2 h2Var = (vz4.h2) tag;
                        if (true != z16) {
                            return;
                        }
                        on4.a aVarPa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Pa(i8VarCh);
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        com.tencent.mm.modelimage.c2.ya().A6(i8VarCh, h2Var.f387673c.getMainContentIv(), i8VarCh.I0(), is4.a.g(activityG), aVarPa.u(), aVarPa.r(), true, R.drawable.bzt, h2Var.f387673c.holder.c(), R.drawable.bgu, 1, true, null);
                    }
                }
            }
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        vu0.a.b().n(i16);
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f188077f;
        if (i16 == 0) {
            e4Var.d();
            e4Var.c(1000L, 1000L);
        } else if (i16 == 2) {
            e4Var.d();
        }
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).fa(j17, str, false, true);
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        co coVar = pauseAutoGetBigImgEvent.f51955g;
        coVar.f212506a = true;
        coVar.f212507b = this.f186947d.s().h1();
        pauseAutoGetBigImgEvent.b(Looper.getMainLooper());
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.a(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        co coVar = pauseAutoGetBigImgEvent.f51955g;
        coVar.f212506a = false;
        coVar.f212507b = this.f186947d.s().h1();
        pauseAutoGetBigImgEvent.b(Looper.getMainLooper());
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.e(this);
        this.f188077f.d();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
    }
}
