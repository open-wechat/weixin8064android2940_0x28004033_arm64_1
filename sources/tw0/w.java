package tw0;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.List;
import rd5.t0;

/* loaded from: classes13.dex */
public final class w extends b {

    /* renamed from: e */
    public final sw0.a f367470e;

    /* renamed from: f */
    public final List f367471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String username, List templateList, sw0.a aVar, mw0.j jVar, int i16, kotlin.jvm.internal.i iVar) {
        super(username);
        aVar = (i16 & 4) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(templateList, "templateList");
        ArrayList arrayList = new ArrayList();
        this.f367471f = arrayList;
        this.f367470e = aVar;
        arrayList.addAll(templateList);
    }

    @Override // tw0.m
    public void run() {
        v vVar = new v(this);
        if (x3.e()) {
            vVar.invoke();
            return;
        }
        ((t0) t0.f344539d).B(new u(vVar));
    }
}
