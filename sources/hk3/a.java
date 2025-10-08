package hk3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import di5.q;
import e80.i1;
import kotlin.jvm.internal.o;
import vj.s7;
import wq4.qe0;

/* loaded from: classes5.dex */
public final class a implements s7 {

    /* renamed from: a, reason: collision with root package name */
    public final i1 f262430a;

    /* renamed from: b, reason: collision with root package name */
    public final qe0 f262431b;

    /* renamed from: c, reason: collision with root package name */
    public final String f262432c;

    public a(i1 callback, qe0 restoreData) {
        o.g(callback, "callback");
        o.g(restoreData, "restoreData");
        this.f262430a = callback;
        this.f262431b = restoreData;
        this.f262432c = "MicroMsg.StickerEditor.FinishCallback";
    }

    @Override // vj.s7
    public void a(Exception exc) {
        p pVar = this.f262430a.f219673b;
        if (pVar != null) {
            pVar.invoke(exc, this.f262431b);
        }
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        qe0 qe0Var = this.f262431b;
        boolean z17 = qe0Var.f408221e.isEmpty() && qe0Var.f408220d.isEmpty();
        StringBuilder sb6 = new StringBuilder("onSuccess: bitmap generated:");
        sb6.append(bitmap != null);
        sb6.append(", isNeverEdit: ");
        sb6.append(z17);
        m2.j(this.f262432c, sb6.toString(), null);
        q qVar = this.f262430a.f219674c;
        if (qVar != null) {
            qVar.invoke(bitmap, Boolean.valueOf(z17), qe0Var);
        }
    }
}
