package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j5 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f191556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm3.i f191558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(int i16, int i17, Activity activity, String str, cm3.i iVar) {
        super(i16, i17);
        this.f191556d = activity;
        this.f191557e = str;
        this.f191558f = iVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgCalleeRingtoneHint$filling$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRingtone", "[onClick] app msg enter to finder feed", null);
        tl3.s sVar = tl3.u.f365573f;
        Activity context = this.f191556d;
        kotlin.jvm.internal.o.f(context, "$context");
        tl3.s.a(sVar, context, 1, this.f191557e, 6, false, this.f191558f, 16, null);
        String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(this.f191558f.f25290o);
        kotlin.jvm.internal.o.f(strQ0, "getUnsignedLongString(...)");
        dm3.a.f(3, 2, "", this.f191557e, strQ0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgCalleeRingtoneHint$filling$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
