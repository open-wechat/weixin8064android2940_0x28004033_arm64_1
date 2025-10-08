package ke;

import com.tencent.mars.cdn.CronetLogic;
import java.util.HashSet;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class l extends de5.b {

    /* renamed from: e */
    public String f288643e;

    /* renamed from: f */
    public final /* synthetic */ CronetLogic.CronetRequestParams f288644f;

    public l(CronetLogic.CronetRequestParams cronetRequestParams) {
        this.f288644f = cronetRequestParams;
    }

    @Override // de5.g
    public String getKey() {
        return "SkylineCronetRequest@" + this.f288644f.taskId;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        String str = this.f288643e;
        if (str == null) {
            kotlin.jvm.internal.o.o("resultTaskId");
            throw null;
        }
        CronetLogic.cancelCronetTask(str);
        Object obj = n.f288664g;
        CronetLogic.CronetRequestParams cronetRequestParams = this.f288644f;
        synchronized (obj) {
            HashSet hashSet = n.f288663f;
            if (hashSet.contains(cronetRequestParams.taskId)) {
                hashSet.remove(cronetRequestParams.taskId);
                n.f288661d--;
                LinkedList linkedList = n.f288662e;
                if ((!linkedList.isEmpty()) && (runnable = (Runnable) linkedList.pollFirst()) != null) {
                    runnable.run();
                }
            }
        }
    }
}
