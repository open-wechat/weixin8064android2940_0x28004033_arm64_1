package rz1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;

/* loaded from: classes13.dex */
public class h implements YTPoseDetectInterface.PoseDetectResult {
    public h(k kVar) {
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
    public void onFailed(int i16, String str, String str2) {
        m2.j("MicroMsg.FaceActionLogic", "onFailed s:" + str + " s1:" + str2, null);
    }

    @Override // com.tencent.youtu.ytposedetect.YTPoseDetectInterface.PoseDetectResult
    public void onSuccess() {
        m2.j("MicroMsg.FaceActionLogic", "onSuccess", null);
    }
}
