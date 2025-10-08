package wk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import sj1.z;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f392760d;

    /* renamed from: e, reason: collision with root package name */
    public int f392761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f392762f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TransferRequestInfo f392763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f392764h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, TransferRequestInfo transferRequestInfo, z zVar, Continuation continuation) {
        super(2, continuation);
        this.f392762f = gVar;
        this.f392763g = transferRequestInfo;
        this.f392764h = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f392762f, this.f392763g, this.f392764h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:6:0x0018, B:17:0x0068, B:20:0x007c, B:23:0x0081, B:26:0x0089, B:30:0x008f, B:31:0x0091, B:33:0x00d9, B:35:0x00dd, B:37:0x00ed, B:38:0x00fa, B:40:0x0114, B:44:0x0128), top: B:53:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:6:0x0018, B:17:0x0068, B:20:0x007c, B:23:0x0081, B:26:0x0089, B:30:0x008f, B:31:0x0091, B:33:0x00d9, B:35:0x00dd, B:37:0x00ed, B:38:0x00fa, B:40:0x0114, B:44:0x0128), top: B:53:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:6:0x0018, B:17:0x0068, B:20:0x007c, B:23:0x0081, B:26:0x0089, B:30:0x008f, B:31:0x0091, B:33:0x00d9, B:35:0x00dd, B:37:0x00ed, B:38:0x00fa, B:40:0x0114, B:44:0x0128), top: B:53:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk1.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
