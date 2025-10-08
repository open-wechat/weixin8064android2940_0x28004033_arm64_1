package om3;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wechat.rtos.WeChatApi;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/p;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class p implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.Rtos.IPCSyncINvokeTask_OnUploadXlog", "invoke UploadXlog", null);
        sm3.x xVarA = sm3.x.f357531k.a();
        String str = iPCString != null ? iPCString.f64406d : null;
        xVarA.getClass();
        m2.j("MicroMsg.Rtos.RtosWatchService", "onXlogUpload: " + str, null);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = (((System.currentTimeMillis() / 86400000) * 86400000) + 57600000) - 1;
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append("000000");
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            jCurrentTimeMillis2 = simpleDateFormat.parse(string).getTime();
        } catch (ParseException unused) {
            m2.e("MicroMsg.Rtos.RtosWatchService", "dateToTimeStamp failed. date:%s, stack:%s", string, new c4());
        }
        int i16 = (int) ((jCurrentTimeMillis - jCurrentTimeMillis2) / 86400000);
        m2.j("MicroMsg.Rtos.RtosWatchService", "time = " + i16, null);
        WeChatApi weChatApi = xVarA.f357534b;
        if (weChatApi != null) {
            weChatApi.uploadXlog(i16);
        }
        return new IPCVoid();
    }
}
