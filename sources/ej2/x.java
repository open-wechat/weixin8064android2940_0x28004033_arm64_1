package ej2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.Iterator;
import sf2.d3;

/* loaded from: classes12.dex */
public final class x implements s64.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f221795a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dj2.m f221796b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d3 f221797c;

    public x(b0 b0Var, dj2.m mVar, d3 d3Var) {
        this.f221795a = b0Var;
        this.f221796b = mVar;
        this.f221797c = d3Var;
    }

    @Override // s64.v
    public void a(int i16, dm.n nVar) {
        b0 b0Var = this.f221795a;
        String str = b0Var.f221749g;
        StringBuilder sb6 = new StringBuilder("preload task on Start ");
        dj2.m mVar = this.f221796b;
        sb6.append(mVar.field_mediaId);
        sb6.append(' ');
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        if (i16 < 0 && ((dj2.m) b0Var.g("onPreloadCompleted", new w(b0Var, mVar))) != null) {
            Iterator it = b0Var.f221748f.iterator();
            while (it.hasNext()) {
                ((wi2.r) it.next()).d(mVar.Z1, "onPreloadCompleted start ret=" + i16 + " error", mVar, b0Var.f221745c.size(), b0Var.f221746d.size());
            }
        }
        if (i16 == 0) {
            fn2.y yVarXd = ((w6) n0.c(w6.class)).xd();
            String field_mediaId = mVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            yVarXd.h(field_mediaId, mVar, this.f221797c);
        }
    }
}
