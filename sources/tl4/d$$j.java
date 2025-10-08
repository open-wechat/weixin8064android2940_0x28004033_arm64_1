package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes13.dex */
public final /* synthetic */ class d$$j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f365634d;

    /* renamed from: e */
    public final /* synthetic */ boolean f365635e;

    public /* synthetic */ d$$j(d dVar, boolean z16) {
        this.f365634d = dVar;
        this.f365635e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sl4.a aVar;
        d dVar = this.f365634d;
        boolean z16 = this.f365635e;
        boolean z17 = true;
        Object[] objArr = new Object[1];
        List list = dVar.f365597a;
        objArr[0] = Integer.valueOf(list != null ? list.size() : 0);
        m2.j("MicroMsg.Note.NoteDataManager", "clear mDataList, size:%d", objArr);
        StringBuilder sb6 = new StringBuilder("[clear] stack = ");
        boolean z18 = x8.f182599a;
        sb6.append(c4.b(true));
        m2.j("MicroMsg.Note.NoteDataManager", sb6.toString(), null);
        synchronized (dVar) {
            List list2 = dVar.f365597a;
            if (list2 != null) {
                list2.clear();
            } else {
                z17 = false;
            }
        }
        dVar.f365602f = 0;
        dVar.f365601e = 0;
        if (z17 && z16 && (aVar = dVar.f365598b) != null) {
            ((NoteEditorUI) aVar).h7();
        }
    }
}
