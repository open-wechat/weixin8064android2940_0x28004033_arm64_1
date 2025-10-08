package oi4;

import com.tencent.mm.autogen.events.CircleToSearchWeb2ClientEvent;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320042d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        final MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320042d;
        return new IListener<CircleToSearchWeb2ClientEvent>() { // from class: com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI$webEventListener$2$1
            {
                super(this.f171642d);
                this.__eventId = 1110720942;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:84:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01dc  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01e4  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01fd  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0200  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r19) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 626
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI$webEventListener$2$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }
}
