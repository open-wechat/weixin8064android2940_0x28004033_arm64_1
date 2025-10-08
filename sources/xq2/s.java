package xq2;

import com.tencent.mm.autogen.events.FinderLongVideoShowLastExitFeedHintEvent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import dl.hc;

/* loaded from: classes2.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFeedInfo f427048d;

    public s(MegaVideoFeedInfo megaVideoFeedInfo) {
        this.f427048d = megaVideoFeedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderObject finderObjectB = sq2.i.b(this.f427048d);
        if (finderObjectB == null) {
            m2.s("MicroMsg.LVNativePlugin", "showLastExitFeedHint fail, finderObject is null", null);
            return;
        }
        FinderLongVideoShowLastExitFeedHintEvent finderLongVideoShowLastExitFeedHintEvent = new FinderLongVideoShowLastExitFeedHintEvent();
        long id6 = finderObjectB.getId();
        hc hcVar = finderLongVideoShowLastExitFeedHintEvent.f51648g;
        hcVar.f213022a = id6;
        hcVar.f213023b = finderObjectB;
        finderLongVideoShowLastExitFeedHintEvent.e();
    }
}
