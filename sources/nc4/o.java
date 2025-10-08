package nc4;

import android.content.Context;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kk3.c0;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o extends qr4.b {

    /* renamed from: b, reason: collision with root package name */
    public final ei3.r f309968b;

    /* renamed from: c, reason: collision with root package name */
    public final ei3.s f309969c;

    /* renamed from: d, reason: collision with root package name */
    public final fn0.b f309970d;

    /* renamed from: e, reason: collision with root package name */
    public final RecordConfigProvider f309971e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f309972f;

    /* renamed from: g, reason: collision with root package name */
    public final cj3.f f309973g;

    public o(ei3.r encode, ei3.s sVar, fn0.b bVar, RecordConfigProvider recordConfigProvider, Context context, cj3.f fVar) {
        kotlin.jvm.internal.o.g(encode, "encode");
        this.f309968b = encode;
        this.f309969c = sVar;
        this.f309970d = bVar;
        this.f309971e = recordConfigProvider;
        this.f309972f = context;
        this.f309973g = fVar;
    }

    @Override // qr4.b
    public Object d(l53.d dVar, l53.e eVar, Continuation continuation) {
        m2.j("MicroMsg.VideoCheckJumpRemuxChain", "come in VideoCheckJumpRemux", null);
        c0.f290904a.i(this.f309970d);
        RecordConfigProvider recordConfigProvider = this.f309971e;
        if (recordConfigProvider != null) {
            boolean z16 = recordConfigProvider.M.getBoolean("key_edit_video_need_remux_by_edit_change", false);
            ei3.r rVar = this.f309968b;
            boolean z17 = rVar.f221673j;
            if (!z17 && recordConfigProvider.T) {
                return f(continuation);
            }
            if (z16 && !z17) {
                m2.j("MicroMsg.VideoCheckJumpRemuxChain", "no change and config to needRemuxOnlyByChange", null);
                return new MediaErrorInfo(l53.h.f296035d, 2, "check jump remux", null, 8, null);
            }
            if (!rVar.f221672i || (!z17 && hm0.b.f263307a)) {
                ei3.s sVar = this.f309969c;
                if ((sVar != null ? sVar.f221679b : null) == null) {
                    return new MediaErrorInfo(l53.h.f296035d, 2, "check jump remux", null, 8, null);
                }
            }
        }
        return new MediaErrorInfo(l53.h.f296037f, 0, null, null, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nc4.o.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
