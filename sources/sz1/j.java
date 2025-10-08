package sz1;

import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class j implements rz1.t {

    /* renamed from: a */
    public final /* synthetic */ FaceActionUI f359807a;

    public j(FaceActionUI faceActionUI) {
        this.f359807a = faceActionUI;
    }

    public void a(int i16, int i17, String str, String str2, int i18) {
        m2.j("MicroMsg.FaceActionUI", "onError, err: %s, cgiErrCode: %s, cgiErrMsg: %s,retry: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(i18));
        int i19 = FaceActionUI.K;
        FaceActionUI faceActionUI = this.f359807a;
        faceActionUI.getClass();
        faceActionUI.C = i17;
        faceActionUI.getClass();
        faceActionUI.I = str2;
        x3.h(new i(this, str, i18, i17, str2));
    }
}
