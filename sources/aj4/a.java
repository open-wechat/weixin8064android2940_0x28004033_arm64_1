package aj4;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;

/* loaded from: classes8.dex */
public interface a {
    int a(h2 h2Var, CronetLogic.ResponseHeader responseHeader, int i16, String str);

    void b(h2 h2Var, String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress);

    void c(h2 h2Var, String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2);

    void d(h2 h2Var);
}
