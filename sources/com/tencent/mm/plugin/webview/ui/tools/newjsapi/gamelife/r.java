package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DeleteMsgParams f176068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f176069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f176070f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(DeleteMsgParams deleteMsgParams, ArrayList arrayList, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f176068d = deleteMsgParams;
        this.f176069e = arrayList;
        this.f176070f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        HashMap item = (HashMap) obj;
        kotlin.jvm.internal.o.g(item, "item");
        String str = (String) item.get("sessionId");
        Object obj2 = item.get("localMsgId");
        long jE1 = x8.E1(obj2 instanceof String ? (String) obj2 : null);
        if (!this.f176068d.f175995d.equals(str) || jE1 < 0) {
            this.f176070f.f292771d = true;
        } else {
            this.f176069e.add(Long.valueOf(jE1));
        }
        return oh5.f0.f319900a;
    }
}
