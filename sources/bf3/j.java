package bf3;

import com.tencent.mm.autogen.events.PriorityTickPostSyncTaskEvent;

/* loaded from: classes7.dex */
public class j implements Runnable {
    public j(l lVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        new PriorityTickPostSyncTaskEvent().e();
    }
}
