package bq4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.pluginsdk.ui.otherway.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f17437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f17438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17439f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c4 f17440g;

    public p(s sVar, Context context, String str, c4 c4Var) {
        this.f17437d = sVar;
        this.f17438e = context;
        this.f17439f = str;
        this.f17440g = c4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f17437d;
        long jD = w6.d(sVar.f17412d, sVar.f17451g, false);
        String str = sVar.f17411c;
        String str2 = sVar.f17451g;
        Context context = this.f17438e;
        Intent intentD = com.tencent.mm.pluginsdk.ui.tools.f.d(context, str, str2);
        String str3 = this.f17439f;
        intentD.setPackage(str3);
        m2.j(sVar.f17449e, "try send file: " + sVar.f17412d + ", " + sVar.f17411c + ", by: " + str3 + ", copy ret: " + jD, null);
        e0.f180502a.a(str3, sVar.f17411c);
        zs4.b.g(new o(this.f17440g, context, intentD, sVar));
    }
}
