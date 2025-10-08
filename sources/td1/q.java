package td1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f363668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f363669e;

    public q(r rVar, List list) {
        this.f363669e = rVar;
        this.f363668d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f363669e;
        int size = rVar.f363670d.f85826a2.size() - 1;
        rVar.f363670d.f85826a2.remove(size);
        ArrayList arrayList = rVar.f363670d.f85826a2;
        List list = this.f363668d;
        arrayList.addAll(list);
        rVar.f363670d.f85838m2 = r2.f85826a2.size() - 1;
        rVar.f363670d.g1();
        int size2 = list.size();
        m2.j("MicroMsg.AppBrandDesktopView", "next page get newSize:%d nowTotal:%d search:%b", Integer.valueOf(size2), Integer.valueOf(rVar.f363670d.f85826a2.size()), Boolean.valueOf(rVar.f363670d.f85829d2));
        if (size2 > 0) {
            rVar.f363670d.f85835j2.notifyItemRemoved(size);
            rVar.f363670d.f85835j2.notifyItemRangeInserted(size, size2 + 1);
        } else {
            rVar.f363670d.f85835j2.notifyItemChanged(size);
        }
        rVar.f363670d.f85830e2 = false;
    }
}
