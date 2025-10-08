package s64;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.c3;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes14.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f352302d;

    /* renamed from: e */
    public final /* synthetic */ String f352303e;

    /* renamed from: f */
    public final /* synthetic */ long f352304f;

    /* renamed from: g */
    public final /* synthetic */ long f352305g;

    /* renamed from: h */
    public final /* synthetic */ int f352306h;

    /* renamed from: i */
    public final /* synthetic */ u f352307i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, String str, long j16, long j17, int i16, u uVar) {
        super(0);
        this.f352302d = rVar;
        this.f352303e = str;
        this.f352304f = j16;
        this.f352305g = j17;
        this.f352306h = i16;
        this.f352307i = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = this.f352302d.f352323a;
        String str = this.f352303e;
        boolean zContainsKey = map.containsKey(str);
        u uVar = this.f352307i;
        if (zContainsKey) {
            xv.w wVar = (xv.w) n0.c(xv.w.class);
            String str2 = this.f352303e;
            long j16 = this.f352304f;
            long j17 = this.f352305g;
            int i16 = this.f352306h;
            ((wv.a) wVar).getClass();
            c3.Ka().getClass();
            int iRequestVideoData = CdnLogic.requestVideoData(str2, j16, j17, i16);
            if (uVar != null) {
                uVar.a(iRequestVideoData);
            }
            m2.j("MicroMsg.TP.CdnTaskController", "requestVideoData in cdn thread mediaId:" + str + " offset:" + this.f352304f + " length:" + this.f352305g + " ret:" + iRequestVideoData, null);
        } else {
            if (uVar != null) {
                uVar.a(-1);
            }
            m2.j("MicroMsg.TP.CdnTaskController", "requestVideoData not running id " + str, null);
        }
        return f0.f319900a;
    }
}
