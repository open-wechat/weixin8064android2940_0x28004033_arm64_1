package xw0;

import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lxw0/e;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/msgsubscription/voice/PlayVoiceData;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class e implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        PlayVoiceData data = (PlayVoiceData) obj;
        o.g(data, "data");
        int i16 = data.f67770f;
        String str = null;
        if (i16 == 0) {
            c cVar = c.f427949a;
            String url = data.f67769e;
            long j16 = data.f67768d;
            o.g(url, "url");
            synchronized (c.f427952d) {
                m2.j("MicroMsg.MsgSubscriptionVoicePlayer", "[play] id[" + j16 + "]  url[" + url + ']', null);
                LinkedHashMap linkedHashMap = c.f427950b;
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap.put(Long.valueOf(j16), url);
                    cVar.a(url, j16);
                } else {
                    linkedHashMap.put(Long.valueOf(j16), url);
                }
            }
        } else {
            boolean z16 = true;
            if (i16 == 1) {
                c cVar2 = c.f427949a;
                long j17 = data.f67768d;
                synchronized (c.f427952d) {
                    c.f427950b.remove(Long.valueOf(j17));
                    Iterator it = ((LinkedHashMap) c.f427951c).entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Number) entry.getValue()).longValue() == j17) {
                            str = (String) entry.getKey();
                            break;
                        }
                    }
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        yt0.c.h(str);
                        yt0.c.b(str);
                    }
                }
            }
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
