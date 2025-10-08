package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpaysdk.api.ResendMsgInfo;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f148334a;

    public c0(Context context) {
        this.f148334a = context;
    }

    public void a(ResendMsgInfo resendMsgInfo, com.tencent.mm.ui.widget.dialog.t1 t1Var) {
        if (resendMsgInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemindCollectionDialog", "init() resendMsgInfo == null", null);
            return;
        }
        Context context = this.f148334a;
        View viewInflate = View.inflate(context, R.layout.cdv, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.lu6);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.cgi);
        vu0.a aVarB = vu0.a.b();
        String str = resendMsgInfo.f178375e;
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.f38823ce0;
        aVarB.h(str, imageView, fVar.a());
        mMNeat7extView.b(resendMsgInfo.f178376f);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.t(resendMsgInfo.f178374d);
        r1Var.d(viewInflate);
        r1Var.j(resendMsgInfo.f178377g);
        r1Var.n(resendMsgInfo.f178378h);
        r1Var.b(new b0(this, t1Var));
        r1Var.o();
    }
}
