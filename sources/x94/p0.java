package x94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.na6;

/* loaded from: classes10.dex */
public class p0 implements dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f421735d;

    public p0(r0 r0Var, l0 l0Var) {
        this.f421735d = r0Var;
    }

    @Override // dm.k
    public void y(String str, dm.g gVar) {
        r0 r0Var = this.f421735d;
        if (r0Var.f421741c.containsKey(str)) {
            na6 na6Var = (na6) r0Var.f421741c.get(str);
            long j16 = gVar.field_recvedBytes;
            na6Var.f405544e = j16;
            na6Var.f405545f = r0Var.a(j16, (int) gVar.field_fileLength);
            na6Var.f405546g = (int) gVar.field_fileLength;
            r0Var.f421741c.put(str, na6Var);
            m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "VideoPreloadCallback onFinish %s %d %s", str, Long.valueOf(na6Var.f405545f), x8.h0(na6Var.f405544e, 100.0d));
        }
    }
}
