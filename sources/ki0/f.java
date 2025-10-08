package ki0;

import com.tencent.trtc.TRTCCloudDef;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f289611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TRTCCloudDef.TRTCMixUser f289612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f289613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LinkedList linkedList, TRTCCloudDef.TRTCMixUser tRTCMixUser, i iVar) {
        super(1);
        this.f289611d = linkedList;
        this.f289612e = tRTCMixUser;
        this.f289613f = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 0) {
            LinkedList linkedList = this.f289611d;
            if (iIntValue < linkedList.size()) {
                int i16 = ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).f202310x;
                TRTCCloudDef.TRTCMixUser tRTCMixUser = this.f289612e;
                tRTCMixUser.f202310x = i16;
                tRTCMixUser.f202311y = ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).f202311y;
                tRTCMixUser.width = ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).width;
                tRTCMixUser.height = ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).height;
                ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).userId = this.f289613f.f289626d;
                ((TRTCCloudDef.TRTCMixUser) linkedList.get(iIntValue)).zOrder = iIntValue + 1;
            }
        }
        return f0.f319900a;
    }
}
