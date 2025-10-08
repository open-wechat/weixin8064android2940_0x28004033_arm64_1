package l03;

import com.tencent.mm.sdk.platformtools.m2;
import pp4.b0;

/* loaded from: classes12.dex */
public class p implements b0 {
    public p(v vVar) {
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 80) {
            m2.e("MicroMsg.LiteAppRecordMgr", "LiteApp requestAudioPermission requestCode is not for microphone", null);
        } else if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            m2.e("MicroMsg.LiteAppRecordMgr", "LiteApp requestAudioPermission system permission denied", null);
        } else {
            m2.j("MicroMsg.LiteAppRecordMgr", "LiteApp requestAudioPermission permission is granted", null);
        }
    }
}
