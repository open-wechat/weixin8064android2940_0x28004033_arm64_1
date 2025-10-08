package om3;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.rtos.model.RtosQuickReply;
import com.tencent.mm.plugin.rtos.model.RtosQuickReplyList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/a0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/rtos/model/RtosQuickReplyList;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class a0 implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        RtosQuickReplyList rtosQuickReplyList = (RtosQuickReplyList) obj;
        sm3.x xVarA = sm3.x.f357531k.a();
        ArrayList arrayList = rtosQuickReplyList != null ? rtosQuickReplyList.f149250d : null;
        if (xVarA.f357536d) {
            StringBuilder sb6 = new StringBuilder("syncQuickReply ");
            sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            m2.j("MicroMsg.Rtos.RtosWatchService", sb6.toString(), null);
            if (arrayList != null) {
                int size = arrayList.size();
                String[] strArr = new String[size];
                for (int i16 = 0; i16 < size; i16++) {
                    Object obj2 = arrayList.get(i16);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    strArr[i16] = ((RtosQuickReply) obj2).f149249e;
                }
                m2.j("MicroMsg.Rtos.RtosWatchService", "replies " + Integer.valueOf(size), null);
                WeChatApi weChatApi = xVarA.f357534b;
                if (weChatApi != null) {
                    weChatApi.setFastReplies(strArr);
                }
            }
        } else {
            m2.s("MicroMsg.Rtos.RtosWatchService", "syncQuickReply but not init", null);
        }
        return new IPCVoid();
    }
}
