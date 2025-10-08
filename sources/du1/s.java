package du1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gg0;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f216138d;

    public s(t tVar) {
        this.f216138d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        t tVar = this.f216138d;
        ArrayList arrayList = tVar.f216147o;
        m2.j("MicroMsg.emoji.NetSceneGetEmotionList", "preparedDownloadStoreEmojiList: %s", Integer.valueOf(arrayList.size()));
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        uu4.d dVarB = r4.f().b();
        if (dVarB == null) {
            m2.s("MicroMsg.emoji.NetSceneGetEmotionList", "preparedDownloadStoreEmojiList failed. get emoji group info storage failed.", null);
            return;
        }
        dVarB.M1(arrayList);
        if (!tVar.f216146n) {
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da().b();
            return;
        }
        if (arrayList.size() > 0) {
            m2.j("MicroMsg.emoji.NetSceneGetEmotionList", "try to sync store emoji list:size:%d force", Integer.valueOf(arrayList.size()));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gg0 gg0Var = (gg0) it.next();
                if (gg0Var != null && !x8.K0(gg0Var.f399871d)) {
                    if (gg0Var.f399871d.equals(String.valueOf(17))) {
                        arrayList2.add(new fu1.b("com.tencent.xin.emoticon.tusiji"));
                    } else {
                        arrayList2.add(new fu1.a(gg0Var.f399871d, true));
                    }
                }
            }
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.b(arrayList2);
            if (((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92261c) {
                return;
            }
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f();
        }
    }
}
