package sa3;

import ah0.v;
import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import xa3.y;

@cv4.b
/* loaded from: classes.dex */
public final class s extends w {

    /* renamed from: d, reason: collision with root package name */
    public final String f354265d = "MicroMsg.Mv.PluginMv";

    public final void aa(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j(this.f354265d, "start to handle app icon " + filePath + ' ' + w6.l(filePath), null);
        v.N("Thread.Music", new p(filePath, this));
    }

    public final void da(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j(this.f354265d, "start to handle default video " + filePath + ' ' + w6.l(filePath), null);
        v.N("Thread.Music", new q(this, filePath));
    }

    public final void fa(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j(this.f354265d, "start to handle pag " + filePath + ' ' + w6.l(filePath), null);
        v.N("Thread.Music", new r(filePath, this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        y yVar = y.f422004a;
        y.f422005b.clear();
        y.f422006c.clear();
    }
}
