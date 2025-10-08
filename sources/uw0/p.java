package uw0;

import android.content.DialogInterface;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgDetailUI f376346d;

    public p(SubscribeMsgDetailUI subscribeMsgDetailUI) {
        this.f376346d = subscribeMsgDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SubscribeMsgDetailUI subscribeMsgDetailUI = this.f376346d;
        AtomicLong atomicLong = subscribeMsgDetailUI.f67751u;
        String url = subscribeMsgDetailUI.f67739f.f67696v;
        kotlin.jvm.internal.o.g(url, "url");
        long jNanoTime = System.nanoTime();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new PlayVoiceData(jNanoTime, url, 0), xw0.e.class, xw0.a.f427947d);
        atomicLong.set(jNanoTime);
    }
}
