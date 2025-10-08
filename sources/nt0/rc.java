package nt0;

import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class rc implements Callable {

    /* renamed from: d */
    public final /* synthetic */ String f314444d;

    public rc(String str) {
        this.f314444d = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        sc scVar = new sc(this.f314444d, true, false);
        String strB = scVar.b(4);
        MMCrashReportContents.f50598g.e(strB);
        MMBugReportContents.f50581j.f50653k.e(strB);
        return scVar;
    }
}
