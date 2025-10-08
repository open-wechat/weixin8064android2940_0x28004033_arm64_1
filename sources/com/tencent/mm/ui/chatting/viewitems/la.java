package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.text.SpannableString;
import android.util.Base64;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class la extends g0 {
    public la(kotlin.jvm.internal.i iVar) {
    }

    public final la a(View convertView) {
        kotlin.jvm.internal.o.g(convertView, "convertView");
        super.create(convertView);
        oa.f191979b = (MMNeat7extView) convertView.findViewById(R.id.bkl);
        View viewFindViewById = convertView.findViewById(R.id.bkf);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.CheckBox");
        this.checkBox = (CheckBox) viewFindViewById;
        this.maskView = convertView.findViewById(R.id.bpa);
        return this;
    }

    public final void b(la holder, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str, a0 chattingItem, boolean z16) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || qVarU.f347435i != 91) {
            return;
        }
        byte[] bytes = "wx91d27dbf599dff74".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        String str2 = "[\u6682\u4e0d\u652f\u6301\u6b64\u6d88\u606f\u683c\u5f0f\uff0c\u8bf7\u5728 <a data-miniprogram-appid = \"" + wk5.n0.W(strEncodeToString, "\n") + "\" data-miniprogram-path = \" \" href = \"www.qq.com\">hello world</a>\u4e2d\u67e5\u770b]";
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        MMNeat7extView mMNeat7extView = oa.f191979b;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        Context context = mMNeat7extView.getContext();
        MMNeat7extView mMNeat7extView2 = oa.f191979b;
        kotlin.jvm.internal.o.d(mMNeat7extView2);
        int textSize = (int) mMNeat7extView2.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringU = com.tencent.mm.pluginsdk.ui.span.a0.u(context, str2, textSize, 1, null, null, true);
        MMNeat7extView mMNeat7extView3 = oa.f191979b;
        kotlin.jvm.internal.o.d(mMNeat7extView3);
        mMNeat7extView3.b(spannableStringU);
        MMNeat7extView mMNeat7extView4 = oa.f191979b;
        kotlin.jvm.internal.o.d(mMNeat7extView4);
        mMNeat7extView4.setClickable(true);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return oa.f191979b;
    }
}
