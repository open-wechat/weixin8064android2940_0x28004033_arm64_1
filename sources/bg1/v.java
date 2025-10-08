package bg1;

import com.tencent.mm.storage.k8;

/* loaded from: classes14.dex */
public class v implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15475d;

    public v(e eVar) {
        this.f15475d = eVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "getMsgCount";
    }

    @Override // java.lang.Runnable
    public void run() {
        long jM1 = ((k8) ig1.f.f().e().g()).M1();
        e eVar = this.f15475d;
        eVar.f15420f = jM1;
        d.i().e().f444549k = eVar.f15420f;
    }
}
