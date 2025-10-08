package tz4;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.record.ui.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.ChattingItemTranslate;
import com.tencent.mm.ui.chatting.viewitems.bq;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.dq;
import com.tencent.mm.ui.chatting.viewitems.iq;
import com.tencent.mm.ui.chatting.viewitems.jp;
import com.tencent.mm.ui.chatting.viewitems.kp;
import com.tencent.mm.ui.chatting.viewitems.kq;
import com.tencent.mm.ui.chatting.viewitems.lp;
import com.tencent.mm.ui.chatting.viewitems.yp;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import nt0.g9;
import nt0.o9;
import nt0.s9;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f368479d;

    /* renamed from: e */
    public final /* synthetic */ i8 f368480e;

    /* renamed from: f */
    public final /* synthetic */ u f368481f;

    /* renamed from: g */
    public final /* synthetic */ boolean f368482g;

    /* renamed from: h */
    public final /* synthetic */ boolean f368483h;

    /* renamed from: i */
    public final /* synthetic */ boolean f368484i;

    /* renamed from: m */
    public final /* synthetic */ Bundle f368485m;

    /* renamed from: n */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368486n;

    /* renamed from: o */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368487o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(nx4.c cVar, i8 i8Var, u uVar, boolean z16, boolean z17, boolean z18, Bundle bundle, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        super(1);
        this.f368479d = cVar;
        this.f368480e = i8Var;
        this.f368481f = uVar;
        this.f368482g = z16;
        this.f368483h = z17;
        this.f368484i = z18;
        this.f368485m = bundle;
        this.f368486n = h0Var;
        this.f368487o = h0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        Object[] objArr;
        int i16;
        TextView autoTranslationText;
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        LinearLayout linearLayout = it.f190763q;
        nx4.c ui6 = this.f368479d;
        if (linearLayout != null && (autoTranslationText = it.f190764r) != null) {
            d dVar = u.f368510x;
            kotlin.jvm.internal.o.f(autoTranslationText, "autoTranslationText");
            i8 i8Var = this.f368480e;
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            dVar.a(ui6, linearLayout, autoTranslationText, i8Var, activityG);
        }
        u uVar = this.f368481f;
        uVar.getClass();
        boolean z16 = this.f368482g;
        i8 i8Var2 = this.f368480e;
        if (z16 || this.f368483h || this.f368484i) {
            it.f190748b.setTag(R.id.nwp, Boolean.FALSE);
            it.f190748b.setOnTouchListener(it.f190756j);
            it.f190748b.setOnLongClickListener(uVar.q(uVar.f191522s));
            MMNeat7extView mMNeat7extView = it.f190748b;
            if (uVar.f191523t == null) {
                uVar.f191523t = new bq(uVar.f191522s);
            }
            mMNeat7extView.setOnClickListener(uVar.f191523t);
        } else {
            int i17 = s9.i(i8Var2);
            if (i17 <= 0 || i17 >= r55.u.m(it.f190748b).length()) {
                i17 = 0;
            }
            com.tencent.mm.ui.chatting.viewitems.q0 q0VarQ = uVar.q(uVar.f191522s);
            r55.r rVarT = uVar.t(q0VarQ);
            r55.t tVar = it.f190755i;
            if (tVar != null) {
                tVar.b();
            }
            int[] iArr = new int[2];
            MMNeat7extView mMNeat7extView2 = it.f190748b;
            if (mMNeat7extView2 != null) {
                mMNeat7extView2.getLocationInWindow(iArr);
                int i18 = iArr[0];
                if (i18 == 0) {
                    Rect rect = new Rect();
                    it.f190748b.getGlobalVisibleRect(rect);
                    i18 = rect.left;
                }
                i16 = i18;
            } else {
                i16 = 0;
            }
            MMNeat7extView mMNeat7extView3 = it.f190748b;
            o55.r rVar = it.f190754h;
            if (uVar.f191523t == null) {
                uVar.f191523t = new bq(uVar.f191522s);
            }
            r55.m mVar = new r55.m(mMNeat7extView3, rVar, rVarT, uVar.f191523t, it.f190756j);
            mVar.f342633g = R.color.a3y;
            mVar.f342634h = 18;
            mVar.f342632f = R.color.j6;
            if (i16 != 0) {
                mVar.a(i16 + lk.e(it.f190748b.getContext(), R.dimen.cn));
            }
            r55.t tVar2 = new r55.t(mVar);
            it.f190755i = tVar2;
            it.f190757k = new yp(tVar2);
            tVar2.f342662d = new jp(uVar);
            ArrayList arrayList = it.f190758l;
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = it.f190755i.f342671m;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            q0VarQ.f192130i = new kp(uVar, it);
            r55.t tVar3 = it.f190755i;
            tVar3.f342683y = i17;
            tVar3.R = it.f190757k;
        }
        it.f190748b.setOnDoubleClickListener(uVar);
        it.f190748b.setTextListener(new lp(uVar, it));
        Bundle bundle = this.f368485m;
        String str = (String) this.f368486n.f292782d;
        kq kqVar = (kq) this.f368487o.f292782d;
        if (x8.K0(str) && kqVar == kq.NoTransform) {
            ChattingItemTranslate chattingItemTranslate = it.f190751e;
            if (chattingItemTranslate != null) {
                chattingItemTranslate.setVisibility(8);
            }
            objArr = 0;
        } else {
            if (it.f190751e == null) {
                ChattingItemTranslate chattingItemTranslate2 = (ChattingItemTranslate) it.f190750d.inflate();
                it.f190751e = chattingItemTranslate2;
                chattingItemTranslate2.c();
            }
            Object obj2 = null;
            it.f190751e.e(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).lb(it.f190748b.getContext(), str, (int) it.f190748b.getTextSize(), 1, bundle, uVar.Z(i8Var2)), kqVar, i8Var2.getMsgId());
            it.f190751e.setBrandWording(x8.K0(i8Var2.Z0()) ? uVar.f191522s.q().getString(R.string.jxn) : i8Var2.Z0());
            com.tencent.mm.ui.chatting.viewitems.q0 q0VarQ2 = uVar.q(uVar.f191522s);
            objArr = obj2;
            if (!x8.K0(str)) {
                iq iqVar = new iq(i8Var2, uVar.f191522s.B(), it, null);
                iqVar.R = 2;
                it.f190751e.getContentView().setTag(iqVar);
                ChattingItemTranslate chattingItemTranslate3 = it.f190751e;
                if (uVar.f191523t == null) {
                    uVar.f191523t = new bq(uVar.f191522s);
                }
                chattingItemTranslate3.setOnClickListener(uVar.f191523t);
                it.f190751e.setOnDoubleClickListener(uVar);
                it.f190751e.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) uVar.f191522s.f315255c.a(hx4.w.class))).f186784s1);
                it.f190751e.setOnLongClickListener(uVar.q(uVar.f191522s));
                it.f190751e.setVisibility(0);
                objArr = obj2;
                if (it.f190759m == null) {
                    nx4.c cVar = uVar.f191522s;
                    dq.e(cVar, it, i8Var2, q0VarQ2, uVar.t(uVar.q(cVar)));
                    objArr = obj2;
                }
            }
        }
        String strJ = i8Var2 != null ? i8Var2.j() : objArr;
        kotlin.jvm.internal.o.g(ui6, "ui");
        String strV = ui6.v();
        if (i8Var2 == null || strJ == null) {
            m2.e("MicroMsg.ChattingItemTextFrom", "requestAutoTranslate talker is null or msg is null!", objArr);
        } else {
            gn.d dVar2 = gn.d.f254624a;
            if (dVar2.c(strV) == 2 && i8Var2.J0() == 0 && !i8Var2.l2() && k2.b(strJ)) {
                if (!gn.d.f254626c.containsKey(Long.valueOf(i8Var2.getMsgId()))) {
                    dVar2.f(i8Var2);
                }
            }
        }
        String str2 = i8Var2.G;
        if ((str2 == null ? "" : str2).contains("msg_wording")) {
            ViewStub viewStub = it.f190767u;
            if (viewStub != null) {
                if (it.f190768v == null) {
                    LinearLayout linearLayout2 = (LinearLayout) viewStub.inflate();
                    it.f190768v = linearLayout2;
                    it.f190769w = (TextView) linearLayout2.findViewById(R.id.sjg);
                }
                if (it.f190769w == null) {
                    LinearLayout linearLayout3 = it.f190768v;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                } else {
                    o9 o9VarW = g9.w(str2);
                    if (o9VarW == null || !o9VarW.f314387x || x8.K0(o9VarW.f314388y)) {
                        it.f190768v.setVisibility(8);
                    } else {
                        it.f190769w.setText(o9VarW.f314388y);
                        it.f190768v.setVisibility(0);
                    }
                }
            }
        } else {
            LinearLayout linearLayout4 = it.f190768v;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
