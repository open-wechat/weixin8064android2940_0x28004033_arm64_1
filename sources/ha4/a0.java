package ha4;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a0 extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public static int f260264d;

    public final void A3(int i16, String targetLan, String chatRoomId, String prefixContent, int i17, String textMsg) {
        kotlin.jvm.internal.o.g(targetLan, "targetLan");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        kotlin.jvm.internal.o.g(prefixContent, "prefixContent");
        kotlin.jvm.internal.o.g(textMsg, "textMsg");
        if (textMsg.length() == 0) {
            return;
        }
        m2.j("MicroMsg.Translate.TranslateInWritingHelper", "doTranslateInWritingCgi clientMsgID:" + i16 + " targetLan:" + targetLan + " chatRoomId:" + chatRoomId + " prefixContent:" + prefixContent + " scene:" + i17 + " textMsg:" + textMsg, null);
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new z(targetLan, chatRoomId, i16, prefixContent, i17, textMsg, this, null), 1, null);
        }
    }
}
