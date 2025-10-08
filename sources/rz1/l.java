package rz1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;

/* loaded from: classes13.dex */
public class l implements YTPoseDetectInterface.PoseDetectOnFrame {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f351099a;

    public l(n nVar) {
        this.f351099a = nVar;
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectOnFrame
    public void onCanReflect() {
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectOnFrame
    public void onFailed(int i16, String str, String str2) {
        m2.j("MicroMsg.FaceCheckActionEngine", "detect action failed, %s %s %s", Integer.valueOf(i16), str, str2);
        n nVar = this.f351099a;
        nVar.getClass();
        g0.INSTANCE.idkeyStat(917L, 43L, 1L, false);
        m mVar = nVar.f351101b;
        if (mVar != null) {
            mVar.getClass();
        }
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectOnFrame
    public void onRecordingDone(byte[][] bArr, int i16, int i17) {
        if (bArr != null) {
            m2.j("MicroMsg.FaceCheckActionEngine", "notify start record, frameDatas.length: %s, width: %s, height: %s", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            m2.e("MicroMsg.FaceCheckActionEngine", "onRecordingDone, frameData is null!!", null);
        }
        n nVar = this.f351099a;
        nVar.getClass();
        j.f351087a.f351098k = false;
        m mVar = nVar.f351101b;
        if (mVar != null) {
            q qVar = (q) mVar;
            m2.j("MicroMsg.FaceCheckActionMgr", "onStartRecord, frameDatas: %s, width: %s, height: %s", bArr, Integer.valueOf(i16), Integer.valueOf(i17));
            if (bArr != null) {
                u uVar = qVar.f351105a;
                uVar.getClass();
                m2.j("MicroMsg.FaceCheckActionMgr", "processRecordFrameData, frames: %s, width: %s, height: %s", bArr, Integer.valueOf(i16), Integer.valueOf(i17));
                t tVar = uVar.f351122r;
                if (tVar != null) {
                    m2.j("MicroMsg.FaceActionUI", "onStartUpload", null);
                    x3.h(new sz1.e((sz1.j) tVar));
                }
                s sVar = new s(uVar, bArr, i16, i17);
                q3 q3Var = uVar.f351124t;
                if (q3Var != null) {
                    q3Var.post(sVar);
                }
            }
        }
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectOnFrame
    public void onSuccess(int i16) {
        m2.j("MicroMsg.FaceCheckActionEngine", "detect action success: %s", Integer.valueOf(i16));
        n nVar = this.f351099a;
        nVar.getClass();
        g0.INSTANCE.idkeyStat(917L, 42L, 1L, false);
        m mVar = nVar.f351101b;
        if (mVar != null) {
            mVar.getClass();
        }
    }
}
