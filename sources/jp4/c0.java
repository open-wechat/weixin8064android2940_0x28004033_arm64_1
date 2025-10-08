package jp4;

import com.tencent.mm.storage.i8;
import ct4.f0;
import hu0.g2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Ljp4/c0;", "Lct4/f0;", "Ljp4/d0;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class c0 extends f0<d0, ft4.b> {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.app.d f281840e;

    /* renamed from: f, reason: collision with root package name */
    public String f281841f;

    /* renamed from: g, reason: collision with root package name */
    public i8 f281842g;

    /* renamed from: h, reason: collision with root package name */
    public bn4.b f281843h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f281844i;

    /* renamed from: j, reason: collision with root package name */
    public final g2 f281845j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f281841f = "";
        this.f281845j = new b0(this);
    }

    public final com.tencent.mm.pluginsdk.model.app.d j() {
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f281840e;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("appAttachInfo");
        throw null;
    }

    public final bn4.b k() {
        bn4.b bVar = this.f281843h;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.o.o("appMsg");
        throw null;
    }

    public final String l() {
        StringBuilder sb6 = new StringBuilder("MicroMsg.SendFilePPC.UploadFileCdnPPC+");
        i8 i8Var = this.f281842g;
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append('+');
        sb6.append(hashCode());
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r10v18, types: [dm.g] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v37, types: [sn0.f0] */
    @Override // ct4.f0
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object i(ct4.z r31, jp4.d0 r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instructions count: 1409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jp4.c0.i(ct4.z, jp4.d0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
