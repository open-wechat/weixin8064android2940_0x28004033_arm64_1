package x82;

import ae2.k;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes14.dex */
public final class b implements w82.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f421454a;

    /* renamed from: b, reason: collision with root package name */
    public final g f421455b;

    /* renamed from: c, reason: collision with root package name */
    public oh0.a f421456c;

    /* renamed from: d, reason: collision with root package name */
    public final a92.a f421457d;

    /* renamed from: e, reason: collision with root package name */
    public w82.b f421458e;

    public b(String type) {
        o.g(type, "type");
        this.f421455b = h.a(a.f421453d);
        this.f421456c = oh0.a.Live_DAFX_kOrigin;
        this.f421457d = new a92.a("mm_reverb_" + type + ".pcm");
    }

    @Override // w82.a
    public void a(w82.b callback) {
        o.g(callback, "callback");
        this.f421458e = callback;
    }

    @Override // w82.a
    public boolean b(k type) {
        o.g(type, "type");
        this.f421456c = d(type);
        if (!this.f421454a) {
            return false;
        }
        boolean zA = ((oh0.d) ((n) this.f421455b).getValue()).a(d(type));
        m2.j("MMReverbTMECoreImpl", "setReverbId type: " + type + " res: " + zA, null);
        return zA;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    @Override // w82.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.trtc.TRTCCloudDef.TRTCAudioFrame r12) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x82.b.c(com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame):void");
    }

    public final oh0.a d(k kVar) {
        int i16 = kVar.f2656d;
        k kVar2 = k.f2647g;
        if (i16 == 15) {
            return oh0.a.Live_DAFX_kKing;
        }
        k kVar3 = k.f2647g;
        if (i16 == 9) {
            return oh0.a.Live_DAFX_kTheater;
        }
        k kVar4 = k.f2647g;
        if (i16 == 10) {
            return oh0.a.Live_DAFX_kChurch;
        }
        k kVar5 = k.f2647g;
        if (i16 == 11) {
            return oh0.a.Live_DAFX_kConcertHall;
        }
        k kVar6 = k.f2647g;
        if (i16 == 12) {
            return oh0.a.Live_DAFX_kStudy;
        }
        k kVar7 = k.f2647g;
        if (i16 == 13) {
            return oh0.a.Live_DAFX_kOrigin;
        }
        k kVar8 = k.f2647g;
        return i16 == 14 ? oh0.a.Live_DAFX_kCD : oh0.a.Live_DAFX_kStudio;
    }
}
