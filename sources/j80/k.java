package j80;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class k implements pv0.m {
    @Override // pv0.m
    public void a(boolean z16, LinkedList imgInfoList) {
        kotlin.jvm.internal.o.g(imgInfoList, "imgInfoList");
        m2.j("MicroMsg.ExtensionsForRemark", "upload cdn finish, succeed:%s", Boolean.valueOf(z16));
        if (z16) {
            x3.h(new j(imgInfoList));
        }
    }
}
