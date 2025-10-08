package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes9.dex */
public final class j7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q7 f142409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142410b;

    public j7(q7 q7Var, xa3.u uVar) {
        this.f142409a = q7Var;
        this.f142410b = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        ?? objectNonceId;
        if (z16) {
            AppCompatActivity activity = this.f142409a.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) d05.z.f207384a.a(activity).a(MusicMvMainUIC.class);
            musicMvMainUIC.getClass();
            xa3.u musicMv = this.f142410b;
            kotlin.jvm.internal.o.g(musicMv, "musicMv");
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "deleteMv " + musicMv.f421966c + ' ' + musicMv.f421967d + ' ' + musicMv.f421979p, null);
            int i16 = musicMv.f421979p;
            if (i16 == 1) {
                l = musicMv.f421966c;
                objectNonceId = musicMv.f421967d;
            } else if (i16 == 4) {
                FinderObject finderObject = musicMv.f421983t;
                Long lValueOf = finderObject != null ? Long.valueOf(finderObject.getId()) : null;
                FinderObject finderObject2 = musicMv.f421983t;
                objectNonceId = finderObject2 != null ? finderObject2.getObjectNonceId() : null;
                l = lValueOf;
            } else {
                objectNonceId = 0;
            }
            if (l == null || objectNonceId == 0) {
                return;
            }
            long jLongValue = l.longValue();
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ap.m0.a((ap.i) mVarC, np2.c.e(musicMvMainUIC.getContext()), jLongValue, objectNonceId, false, null, 0, new v1(musicMvMainUIC), null, 184, null);
        }
    }
}
