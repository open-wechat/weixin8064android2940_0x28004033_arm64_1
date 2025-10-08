package rz1;

import android.content.Context;
import android.hardware.Camera;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.ytcommon.tools.YTCameraSetting;
import com.tencent.youtu.ytcommon.tools.YTFaceUtils;
import com.tencent.youtu.ytfacetrack.YTFaceTrack;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;

/* loaded from: classes13.dex */
public class k {

    /* renamed from: a */
    public Context f351088a;

    /* renamed from: b */
    public int f351089b;

    /* renamed from: c */
    public int f351090c;

    /* renamed from: d */
    public String f351091d;

    /* renamed from: e */
    public TextView f351092e;

    /* renamed from: f */
    public int f351093f;

    /* renamed from: g */
    public int f351094g;

    /* renamed from: h */
    public int f351095h;

    /* renamed from: i */
    public int f351096i;

    /* renamed from: j */
    public YTPoseDetectInterface.PoseDetectOnFrame f351097j;

    /* renamed from: k */
    public boolean f351098k = false;

    public k(h hVar) {
    }

    public void a(byte[] bArr, Camera camera) {
        if (this.f351098k && YTFaceTrack.IsInstanceExist()) {
            int rotate = YTCameraSetting.getRotate(this.f351088a, this.f351089b, 1);
            com.tencent.mm.plugin.facedetect.e.aa();
            YTFaceTrack.FaceStatus[] faceStatusArrDoDetectionProcessYUV = YTFaceTrack.getInstance().DoDetectionProcessYUV(bArr, this.f351095h, this.f351096i, rotate, null);
            if (faceStatusArrDoDetectionProcessYUV == null) {
                m2.j("MicroMsg.FaceActionLogic", "No face", null);
                return;
            }
            lq2.c.l("faceRecognized");
            YTFaceTrack.FaceStatus faceStatus = faceStatusArrDoDetectionProcessYUV[0];
            if (YTPoseDetectInterface.isDetecting()) {
                if (faceStatus == null) {
                    m2.j("MicroMsg.FaceActionLogic", "Detecting result\uff1aout of rect", null);
                    this.f351092e.setText(R.string.c7l);
                    return;
                }
                YTFaceUtils.shelterJudge(faceStatus.pointsVis);
                YTPoseDetectInterface.PoseDetectOnFrame poseDetectOnFrame = this.f351097j;
                if (poseDetectOnFrame != null) {
                    YTPoseDetectInterface.poseDetect(faceStatus.xys, faceStatus.pointsVis, this.f351090c, bArr, camera, faceStatus.pitch, faceStatus.yaw, faceStatus.roll, poseDetectOnFrame, 0);
                }
            }
        }
    }
}
