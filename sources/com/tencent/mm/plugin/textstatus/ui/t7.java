package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class t7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164350d;

    public t7(TextStatusEditActivity textStatusEditActivity) {
        this.f164350d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strB;
        k7 k7VarU6 = this.f164350d.U6();
        int i16 = this.f164350d.U6().f164110d;
        strB = "";
        if (i16 == 1) {
            d64.l lVar = d64.l.f208437a;
            String str = this.f164350d.U6().f164108b;
            strB = str != null ? str : "";
            String str2 = "thumb_" + com.tencent.mm.vfs.w6.q(strB);
            com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
            strB = lVar.b(strB, new com.tencent.mm.vfs.r6(vj0.b.i0("textstatus_publish"), str2), 60);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.UploadPackHelper", "[getSendThumbnail] compress path=" + strB, null);
        } else if (i16 == 2) {
            TextStatusEditActivity textStatusEditActivity = this.f164350d;
            String str3 = textStatusEditActivity.U6().f164108b;
            strB = textStatusEditActivity.S6(str3 != null ? str3 : "");
        }
        k7VarU6.f164109c = strB;
        ((rd5.t0) rd5.t0.f344539d).B(new s7(this.f164350d));
    }
}
