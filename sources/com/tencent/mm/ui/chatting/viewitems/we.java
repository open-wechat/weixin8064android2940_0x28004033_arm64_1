package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class we extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(int i16, int i17, String str, com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        super(i16, i17);
        this.f192964d = str;
        this.f192965e = i8Var;
        this.f192966f = cVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View v16) {
        String strA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgRingtone$filling$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRingtone", "[onClick] app msg enter to ringtone setting ui", null);
        com.tencent.mm.storage.i8 i8Var = this.f192965e;
        int i16 = 0;
        int i17 = 1;
        boolean z16 = i8Var.getType() == 85;
        tl3.b0 b0Var = tl3.b0.f365481a;
        String username = this.f192964d;
        kotlin.jvm.internal.o.g(username, "username");
        if (!z16) {
            username = nt0.w1.s();
        }
        String str = username;
        tl3.b0 b0Var2 = tl3.b0.f365481a;
        kotlin.jvm.internal.o.d(str);
        Set<String> setB = tl3.b0.b(b0Var2, str, z16, null, 4, null);
        if (setB != null && (strA = b0Var2.a(setB)) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str2 : setB) {
                if (!kotlin.jvm.internal.o.b(strA, str2)) {
                    linkedHashSet.add(str2);
                }
            }
            tl3.x xVarF = b0Var2.f(strA);
            xVarF.f365582c = true;
            lf0.g gVar = new lf0.g();
            gVar.h("ringtoneId", xVarF.f365580a);
            gVar.p("tick", xVarF.f365581b);
            gVar.r("linkToSetting", xVarF.f365582c);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            linkedHashSet.add(string);
            b0Var2.i(str, z16, linkedHashSet);
        }
        int type = i8Var.getType();
        if (type == 85) {
            i16 = 2;
        } else if (type == 86) {
            i16 = 3;
            i17 = 2;
        }
        String strJ = i8Var.j();
        kotlin.jvm.internal.o.f(strJ, "getContent(...)");
        dm3.a.f(i17, 2, strJ, "", "");
        tl3.s sVar = tl3.u.f365573f;
        Activity activityG = this.f192966f.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        sVar.b(activityG, i16);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgRingtone$filling$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
