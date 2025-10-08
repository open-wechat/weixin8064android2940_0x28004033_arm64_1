package la2;

import c75.r;
import c75.s;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import la2.c;

/* loaded from: classes3.dex */
public final class f extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ArrayList dataList, final String anchorUserId, final l micEvent) {
        super(new s(anchorUserId, micEvent) { // from class: com.tencent.mm.plugin.finder.live.mic.preview.FinderLiveMicSelectRecyclerAdapter$MicChangeLayoutFactory
            private final String anchorUserId;
            private final l micEvent;

            {
                o.g(anchorUserId, "anchorUserId");
                o.g(micEvent, "micEvent");
                this.anchorUserId = anchorUserId;
                this.micEvent = micEvent;
            }

            public final String getAnchorUserId() {
                return this.anchorUserId;
            }

            @Override // c75.s
            public r getItemConvert(int type) {
                return new c(this.anchorUserId, this.micEvent);
            }

            public final l getMicEvent() {
                return this.micEvent;
            }
        }, dataList, false);
        o.g(dataList, "dataList");
        o.g(anchorUserId, "anchorUserId");
        o.g(micEvent, "micEvent");
    }
}
