package r41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f341936a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f341937b;

    /* renamed from: c, reason: collision with root package name */
    public c41.n f341938c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f341939d;

    public q(u uVar, int i16) {
        this.f341939d = uVar;
        this.f341936a = i16;
    }

    public final void a() {
        if (!this.f341937b) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c41.n nVar = this.f341938c;
        kotlin.jvm.internal.o.d(nVar);
        u uVar = this.f341939d;
        nVar.a(uVar.o("ok"));
        HashMap map = uVar.f341947g;
        int i16 = this.f341936a;
        map.remove(Integer.valueOf(i16));
        m2.j("JsApiInsertHTMLCanvasElement", "callback ok for canvasId [" + i16 + ']', null);
    }
}
