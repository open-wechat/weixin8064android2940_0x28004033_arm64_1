package j13;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import da5.v;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f276046d;

    public l(m mVar, v vVar) {
        this.f276046d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Table table = t13.d.f360233a;
        v item = this.f276046d;
        kotlin.jvm.internal.o.g(item, "item");
        t13.d.f360233a.insertOrReplaceObject(item);
        m2.j("MicroMsg.SubCoreLuckyMoney", "[doSaveFullCoverInfoDetail] save data success", null);
    }
}
