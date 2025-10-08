package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;

/* loaded from: classes2.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f126886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(Context context, c75.s0 s0Var) {
        super(3);
        this.f126886d = context;
        this.f126887e = s0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        CharSequence text = (CharSequence) obj3;
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(text, "text");
        String string = text.toString();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(2);
        Html5Info html5Info = new Html5Info();
        html5Info.setUrl(string);
        html5Info.setStyle(1);
        html5Info.setWebview_ext_info("test for debug");
        finderJumpInfo.setHtml5_info(html5Info);
        finderJumpInfo.setBusiness_type(2);
        y42.t2.f429717a.G(this.f126886d, new y42.l0(finderJumpInfo), this.f126887e);
        return oh5.f0.f319900a;
    }
}
