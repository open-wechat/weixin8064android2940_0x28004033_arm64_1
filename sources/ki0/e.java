package ki0;

import com.tencent.trtc.TRTCCloudDef;
import java.util.LinkedList;
import java.util.List;
import oh5.f0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f289608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f289609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TRTCCloudDef.TRTCTranscodingConfig f289610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, i iVar, TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig) {
        super(2);
        this.f289608d = str;
        this.f289609e = iVar;
        this.f289610f = tRTCTranscodingConfig;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        List configList = (List) obj;
        LinkedList userList = (LinkedList) obj2;
        kotlin.jvm.internal.o.g(configList, "configList");
        kotlin.jvm.internal.o.g(userList, "userList");
        int i16 = 0;
        for (Object obj3 : configList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            t tVar = (t) obj3;
            tVar.f289675i = this.f289608d;
            TRTCCloudDef.TRTCMixUser tRTCMixUser = (TRTCCloudDef.TRTCMixUser) n0.Y(userList, tVar.f289677n - 1);
            if (tRTCMixUser != null) {
                String str = tVar.f289670d;
                tRTCMixUser.userId = str;
                tRTCMixUser.streamType = tVar.f289671e;
                tRTCMixUser.pureAudio = true;
                b0 b0VarF = this.f289609e.f289624b.f(str, 0);
                if (b0VarF != null) {
                    tRTCMixUser.pureAudio = b0VarF.f289581c;
                }
                this.f289610f.mixUsers.add(tRTCMixUser);
            }
            i16 = i17;
        }
        return f0.f319900a;
    }
}
