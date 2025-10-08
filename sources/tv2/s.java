package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class s implements Runnable {
    public s(GameVideoPreviewUI gameVideoPreviewUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        HashSet hashSet = (HashSet) GameVideoView.A;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.Haowan.GameVideoView", "delete temp cache ret:%b, cachePath:%s", Boolean.valueOf(w6.h(str)), str);
        }
        hashSet.clear();
    }
}
