package b45;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f12267e;

    public p6(String str, di5.p pVar) {
        this.f12266d = str;
        this.f12267e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qd3.p.aa();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(qd3.p.da());
        sb6.append("content_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "doCheckAndCopyFile filename: " + string + ", ret: " + com.tencent.mm.vfs.w6.d(this.f12266d, string, false), null);
        this.f12267e.invoke(2, string);
    }
}
