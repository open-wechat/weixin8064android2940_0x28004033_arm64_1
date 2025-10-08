package lt1;

import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes4.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpringLuckyEggActivity f300377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300378e;

    public p(SpringLuckyEggActivity springLuckyEggActivity, String str) {
        this.f300377d = springLuckyEggActivity;
        this.f300378e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f300377d.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300404q.setImageFilePath(this.f300378e);
    }
}
