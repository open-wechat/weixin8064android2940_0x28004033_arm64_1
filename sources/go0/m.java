package go0;

import com.tencent.mm.mj_publisher.finder.movie_composing.audio.services.MJAudioChannels3aInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import wk.v;
import wk.w;

/* loaded from: classes15.dex */
public class m implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f254786a;

    public m(o oVar) {
        this.f254786a = oVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.Record.MJAudioRecorder", "state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        n nVar = this.f254786a.f254794h;
        if (nVar != null) {
            d dVar = (d) nVar;
            dVar.getClass();
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "onRecError state:%d, detailState:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            dVar.f254762a.f(1);
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) throws IOException {
        o oVar;
        m2.j("MicroMsg.Record.MJAudioRecorder", "onRecPcmDataReady()", null);
        o oVar2 = this.f254786a;
        a aVar = oVar2.f254795i;
        if (aVar != null) {
            co0.b bVar = (co0.b) aVar;
            if (bArr != null) {
                co0.i iVar = bVar.f25533a;
                io0.a aVar2 = iVar.f25550h;
                int i17 = iVar.a().f254777b;
                int i18 = iVar.a().f254778c;
                aVar2.getClass();
                MJAudioChannels3aInterface mJAudioChannels3aInterface = aVar2.f271467a;
                if (mJAudioChannels3aInterface != null) {
                    mJAudioChannels3aInterface.processRecordedData(bArr, i16, i17, i18);
                }
            }
        }
        n nVar = oVar2.f254794h;
        if (nVar != null) {
            c cVar = ((d) nVar).f254762a;
            fo0.g gVar = cVar.f254747i;
            if (gVar != null) {
                gVar.h(bArr, i16, cVar.f254748j);
            }
            fo0.f fVar = cVar.f254744f;
            if (fVar == null || (oVar = cVar.f254739a) == null) {
                return;
            }
            w wVar = oVar.f254787a;
            cVar.f254749k += wVar != null ? wVar.f392680h : oVar.f254792f;
            try {
                fo0.h hVar = (fo0.h) fVar;
                hVar.a(bArr, i16, cVar.f254748j);
                int length = bArr.length;
                try {
                    OutputStream outputStream = hVar.f232269f;
                    if (outputStream != null) {
                        outputStream.write(bArr, 0, length);
                    }
                } catch (Exception unused) {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Record.MJAudioRecordMgr", e16, "onRecPcmDataReady", new Object[0]);
            }
        }
    }
}
