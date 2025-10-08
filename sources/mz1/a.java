package mz1;

import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.eh;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceProNative.FaceResult f307814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f307815e;

    public a(b bVar, FaceProNative.FaceResult faceResult) {
        this.f307815e = bVar;
        this.f307814d = faceResult;
    }

    @Override // java.lang.Runnable
    public void run() throws RemoteException {
        FaceProNative.FaceResult faceResult = this.f307814d;
        String str = null;
        if (faceResult == null || faceResult.result != 0) {
            m2.e("MicroMsg.FaceUtils", "face result is null or result code not 0", null);
        } else {
            try {
                String strConcat = s0.h().concat("/release_out.fd");
                eh ehVar = new eh();
                ehVar.f398195d = com.tencent.mm.protobuf.g.b(faceResult.sidedata);
                ehVar.f398196e = com.tencent.mm.protobuf.g.b(faceResult.data);
                s0.l(ehVar.toByteArray(), strConcat);
                str = strConcat;
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceUtils", e16, "", new Object[0]);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("key_face_result_code", 0);
        bundle.putString("key_face_result_file_path", str);
        FaceDetectProcessService faceDetectProcessService = this.f307815e.f307816a;
        faceDetectProcessService.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.setData(bundle);
        faceDetectProcessService.k(messageObtain);
    }
}
