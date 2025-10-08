package k03;

import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import rd5.t0;

/* loaded from: classes13.dex */
public class m implements t63.j {

    /* renamed from: a */
    public final /* synthetic */ Map f285415a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285416b;

    /* renamed from: c */
    public final /* synthetic */ b f285417c;

    public m(b bVar, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285417c = bVar;
        this.f285415a = map;
        this.f285416b = gVar;
    }

    @Override // t63.j
    public void a(boolean z16) {
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera onRecordFinish error %b", Boolean.valueOf(z16));
        b bVar = this.f285417c;
        bVar.f285378r = 1;
        MMSightRecordView mMSightRecordView = bVar.f285370j;
        if (mMSightRecordView == null) {
            m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera onRecordFinish recordView is null", null);
            this.f285415a.put("error", "recordView is null");
            this.f285416b.a(this.f285415a);
            this.f285417c.f285380t = false;
            return;
        }
        bVar.f285373m = mMSightRecordView.getVideoFilePath();
        if (z16) {
            this.f285415a.put("error", "stopRecord error");
            this.f285416b.a(this.f285415a);
            this.f285417c.f285380t = false;
            return;
        }
        b bVar2 = this.f285417c;
        if (bVar2.f285377q) {
            String str = bVar2.f285373m;
            com.tencent.mm.plugin.lite.api.g gVar = this.f285416b;
            bVar2.getClass();
            ((t0) t0.f344539d).g(new d(bVar2, str, gVar));
        } else {
            b.a(bVar2, bVar2.f285373m, this.f285416b);
        }
        b bVar3 = this.f285417c;
        bVar3.f285380t = false;
        bVar3.i();
        b bVar4 = this.f285417c;
        bVar4.f285370j.setVideoFilePath(bVar4.f285373m);
    }
}
