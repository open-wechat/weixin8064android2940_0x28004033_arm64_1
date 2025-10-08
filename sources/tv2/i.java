package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class i implements rv2.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367250a;

    public i(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367250a = gameVideoPreviewUI;
    }

    @Override // rv2.q
    public void a(LinkedList linkedList, boolean z16) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(x8.L0(linkedList) ? 0 : linkedList.size());
        objArr[1] = Boolean.valueOf(z16);
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "data size:%d, hasNext:%b", objArr);
        GameVideoPreviewUI gameVideoPreviewUI = this.f367250a;
        if (gameVideoPreviewUI.isFinishing() || gameVideoPreviewUI.isDestroyed()) {
            return;
        }
        if (!x8.L0(linkedList)) {
            c0 c0Var = gameVideoPreviewUI.f131687g;
            c0Var.getClass();
            if (!x8.L0(linkedList)) {
                c0Var.f367232d.addAll(linkedList);
                x3.i(new t(c0Var), 1000L);
            }
        }
        gameVideoPreviewUI.f131698u = z16;
    }
}
