package rv2;

import java.util.List;

/* loaded from: classes9.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f349983d;

    public v(w wVar, List list) {
        this.f349983d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (u uVar : this.f349983d) {
            if (uVar != null) {
                com.tencent.mm.plugin.game.commlib.util.m.f(uVar.field_filePath);
                com.tencent.mm.plugin.game.commlib.util.m.f(uVar.field_thumbPath);
                com.tencent.mm.plugin.game.commlib.util.m.f(uVar.field_compressPath);
            }
        }
    }
}
