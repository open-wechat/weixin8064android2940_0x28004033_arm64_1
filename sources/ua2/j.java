package ua2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f371669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RipperAnimateView f371670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(RipperAnimateView ripperAnimateView, Continuation continuation) {
        super(2, continuation);
        this.f371670e = ripperAnimateView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f371670e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0103, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        if (r4 != r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103 A[ADDED_TO_REGION, EDGE_INSN: B:45:0x0103->B:43:0x0103 BREAK  A[LOOP:0: B:26:0x0064->B:49:?], REMOVE, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ua2.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
