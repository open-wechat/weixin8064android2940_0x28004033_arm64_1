package mw0;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.List;

/* loaded from: classes7.dex */
public interface i {
    static /* synthetic */ void h(i iVar, String str, List list, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLocalSubscribeStatus");
        }
        iVar.b(str, list, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? false : z17, z18);
    }

    void a(String str, SubscribeMsgTmpItem subscribeMsgTmpItem, g gVar);

    void b(String str, List list, boolean z16, boolean z17, boolean z18);

    void c(Context context, int i16, String str, String str2, String str3);

    void d(Context context, String str, String str2, Bundle bundle);

    void e(String str, String str2);

    void f(String str, boolean z16);

    void g(Context context, int i16, int i17, String str, Bundle bundle);
}
