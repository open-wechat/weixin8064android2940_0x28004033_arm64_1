package f45;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAskShareMvvmView;
import d30.c0;
import n25.b0;
import sn0.f0;
import sn0.g0;

/* loaded from: classes7.dex */
public final class r extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // k10.g
    public cn.a I3(e15.a state, f15.d initAction) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(initAction, "initAction");
        gy4.a aVar = new gy4.a();
        aVar.fromXml(state.f217732e);
        return aVar;
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        String strP;
        ju0.d dVar;
        String string;
        String strT;
        bn4.b bVarM;
        bn4.b bVarM2;
        fn4.c cVar;
        gy4.a model = (gy4.a) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        qn4.c cVarK = model.k();
        String strP2 = (cVarK == null || (bVarM2 = cVarK.m()) == null || (cVar = (fn4.c) bVarM2.getCustom(bVarM2.f17155e + 62)) == null) ? null : cVar.p();
        if ((strP2 == null || strP2.length() == 0) || !oy4.l.f323156b.a(RepairerConfigMvvmItem_AskShare.class, false)) {
            b0 b0Var = new b0();
            b0Var.f308426b = model;
            return b0Var.a(getActivity());
        }
        qn4.c cVarK2 = model.k();
        fn4.c cVar2 = (cVarK2 == null || (bVarM = cVarK2.m()) == null) ? null : (fn4.c) bVarM.getCustom(bVarM.f17155e + 62);
        bn4.b bVarM3 = cVarK2 != null ? cVarK2.m() : null;
        String strP3 = cVar2 != null ? cVar2.p() : null;
        if (strP3 == null || strP3.length() == 0) {
            dVar = new ju0.d();
        } else {
            ju0.d dVar2 = new ju0.d();
            String str = "";
            if (cVar2 == null || (strP = cVar2.p()) == null) {
                strP = "";
            }
            dVar2.f284166o = strP;
            dVar2.b();
            if (cVar2 != null && (strT = cVar2.t()) != null) {
                if (strT.length() > 0) {
                    dVar2.f284162h = strT;
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(a3.f181960a.getString(R.string.nya));
            if (dVar2.f284164m.length() > 0) {
                sb6.append(" \u00b7 ");
                sb6.append(dVar2.f284164m);
            }
            String string2 = sb6.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            dVar2.f284163i = string2;
            String str2 = dVar2.f284160f;
            if (str2.length() == 0) {
                if (bVarM3 != null && (string = bVarM3.getString(bVarM3.f17155e + 14)) != null) {
                    str = string;
                }
                str2 = str;
            }
            dVar2.f284160f = str2;
            dVar = dVar2;
        }
        bv4.m mVarC = n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        ChattingAskShareMvvmView chattingAskShareMvvmView = new ChattingAskShareMvvmView(context, null, 0, 6, null);
        f0 f0Var = g0.U0;
        int i16 = model.f25376d;
        i8 i8VarN = f0Var.n(model.getString(i16 + 1), model.getLong(i16 + 0));
        if (i8VarN == null) {
            return chattingAskShareMvvmView;
        }
        Context context2 = chattingAskShareMvvmView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        dVar.f284173v = c2.ya().e0(i8VarN, i8VarN.I0(), is4.a.g(context2), false);
        chattingAskShareMvvmView.setViewModel(dVar);
        qn4.c cVarK3 = model.k();
        if (cVarK3 == null) {
            return chattingAskShareMvvmView;
        }
        chattingAskShareMvvmView.getHolder().f262619a.setOnClickListener(new wz4.f(i8VarN, cVarK3));
        return chattingAskShareMvvmView;
    }
}
