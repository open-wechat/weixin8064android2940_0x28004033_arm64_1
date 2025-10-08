package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.DialogInterface;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.LinkedList;
import wq4.h24;
import wq4.q04;

/* loaded from: classes2.dex */
public final class m9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f127093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f127095f;

    public m9(LinkedList linkedList, c75.s0 s0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f127093d = linkedList;
        this.f127094e = s0Var;
        this.f127095f = h0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        Object obj = this.f127093d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderDebugUIC", "onClickOk spec:".concat(str), null);
        com.tencent.mm.plugin.finder.assist.j9.f96800a.a();
        dl2.w.f214876a.a();
        zi2.l lVarQd = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd();
        lVarQd.getClass();
        lVarQd.E = str;
        c75.s0 s0Var = this.f127094e;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.itemView.findViewById(R.id.e_k);
        if (finderVideoLayout.getPlayInfo() == null) {
            com.tencent.mm.sdk.platformtools.m2.s(finderVideoLayout.getFTPPTag(), "retryFindSpecPlay return for playInfo null", null);
        } else {
            xm2.m7 playInfo = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo);
            xm2.m7 playInfo2 = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo2);
            Object obj2 = playInfo.f425065e.get(playInfo2.f425064d);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            q04 q04Var = (q04) obj2;
            xm2.m7 playInfo3 = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo3);
            long id6 = playInfo3.f425061a.getId();
            String string = q04Var.getString(9);
            if (string == null) {
                string = "";
            }
            oe2.p4 p4VarA = finderVideoLayout.A(id6, string, q04Var);
            xm2.m7 playInfo4 = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo4);
            FeedData feedData = playInfo4.f425061a;
            String strM = p4VarA.m();
            xm2.m7 playInfo5 = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo5);
            int i17 = playInfo5.f425064d;
            LinkedList linkedList = finderVideoLayout.G;
            xm2.m7 playInfo6 = finderVideoLayout.getPlayInfo();
            kotlin.jvm.internal.o.d(playInfo6);
            boolean z16 = playInfo6.f425066f;
            q04 q04Var2 = p4VarA.f319079e;
            finderVideoLayout.setPlayInfo(new xm2.m7(feedData, strM, p4VarA, i17, linkedList, z16, true, false, false, q04Var2.getBoolean(13) ? (h24) q04Var2.getCustom(14) : null, false, 1408, null));
            finderVideoLayout.getRetryBtn().performClick();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = (com.tencent.mm.ui.widget.dialog.g0) this.f127095f.f292782d;
        if (g0Var != null) {
            g0Var.setTitle(n9.D3(s0Var));
        }
        zi2.l lVarQd2 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd();
        lVarQd2.getClass();
        lVarQd2.E = "";
    }
}
