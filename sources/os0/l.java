package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface l extends d05.c {
    static /* synthetic */ Object p0(l lVar, String str, String str2, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recreateWithTemplateID");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        return ((MaasSdkUIC) lVar).V3(str, str2, continuation);
    }

    static /* synthetic */ Object t2(l lVar, String str, boolean z16, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recreateWithMusicID");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return ((MaasSdkUIC) lVar).U3(str, z16, continuation);
    }
}
