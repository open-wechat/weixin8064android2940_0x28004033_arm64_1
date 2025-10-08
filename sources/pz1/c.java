package pz1;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.FaceCharacteristicsResult;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.plugin.facedetect.views.FaceDetectView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class c extends q3 {

    /* renamed from: a */
    public final WeakReference f331891a;

    public c(FaceDetectCameraView faceDetectCameraView, a aVar) {
        super(Looper.getMainLooper());
        this.f331891a = new WeakReference(faceDetectCameraView);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16;
        WeakReference weakReference = this.f331891a;
        if (weakReference == null || weakReference.get() == null) {
            m2.e("MicroMsg.FaceDetectCameraView", "hy: no referenced view. exit", null);
            return;
        }
        boolean z16 = true;
        if (message.what == 1) {
            FaceCharacteristicsResult faceCharacteristicsResult = (FaceCharacteristicsResult) message.obj;
            int i17 = faceCharacteristicsResult.f94411e;
            if (i17 <= 0) {
                if (((FaceDetectCameraView) this.f331891a.get()).f94561h != null) {
                    n nVar = (n) ((FaceDetectCameraView) this.f331891a.get()).f94561h;
                    nVar.getClass();
                    faceCharacteristicsResult.toString();
                    if (!nVar.f331904a.f94591o) {
                        FaceDetectView faceDetectView = nVar.f331904a;
                        if (!faceDetectView.f94592p) {
                            lz1.i iVar = faceDetectView.f94589m;
                            if (iVar != null && iVar.g(faceCharacteristicsResult)) {
                                m2.e("MicroMsg.FaceDetectView", "hy: motion eat result", null);
                                FaceDetectView faceDetectView2 = nVar.f331904a;
                                FaceDetectView.a(faceDetectView2, faceDetectView2.f94589m.d());
                                return;
                            }
                            nVar.f331904a.getClass();
                            lz1.i iVar2 = nVar.f331904a.f94589m;
                            if (iVar2 == null || !iVar2.i()) {
                                FaceDetectView faceDetectView3 = nVar.f331904a;
                                faceDetectView3.getClass();
                                boolean z17 = x8.f182599a;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (jElapsedRealtime - faceDetectView3.f94596t > 1500) {
                                    faceDetectView3.f94596t = jElapsedRealtime;
                                } else {
                                    z16 = false;
                                }
                                if (!z16) {
                                    return;
                                }
                            }
                            nVar.f331904a.c();
                            FaceDetectView.b(nVar.f331904a);
                            return;
                        }
                    }
                    m2.s("MicroMsg.FaceDetectView", "hy: already end pr paused", null);
                    return;
                }
                return;
            }
            if (i17 > 0 && i17 < 10) {
                if (((FaceDetectCameraView) this.f331891a.get()).f94561h != null) {
                    y yVar = ((FaceDetectCameraView) this.f331891a.get()).f94561h;
                    int i18 = faceCharacteristicsResult.f94411e;
                    String string = faceCharacteristicsResult.f94412f;
                    n nVar2 = (n) yVar;
                    nVar2.getClass();
                    m2.e("MicroMsg.FaceDetectView", "hy: onDetectError: %d, %s", Integer.valueOf(i18), string);
                    if (!nVar2.f331904a.f94591o) {
                        FaceDetectView faceDetectView4 = nVar2.f331904a;
                        if (!faceDetectView4.f94592p) {
                            lz1.i iVar3 = faceDetectView4.f94589m;
                            if (iVar3 != null && iVar3.f(i18, string)) {
                                m2.e("MicroMsg.FaceDetectView", "hy: motion eat result", null);
                                FaceDetectView faceDetectView5 = nVar2.f331904a;
                                FaceDetectView.a(faceDetectView5, faceDetectView5.f94589m.d());
                                return;
                            }
                            nVar2.f331904a.f(false, null);
                            nVar2.f331904a.getClass();
                            FaceDetectView faceDetectView6 = nVar2.f331904a;
                            faceDetectView6.e(string != null ? string : faceDetectView6.getContext().getString(R.string.c6l));
                            FaceDetectView faceDetectView7 = nVar2.f331904a;
                            x xVar = faceDetectView7.f94588i;
                            if (xVar != null) {
                                if (string == null) {
                                    string = faceDetectView7.getContext().getString(R.string.c6l);
                                }
                                ((FaceDetectUI) xVar).M6(i18, string);
                                return;
                            }
                            return;
                        }
                    }
                    m2.s("MicroMsg.FaceDetectView", "hy: already end or paused", null);
                    return;
                }
                return;
            }
            if (((FaceDetectCameraView) this.f331891a.get()).f94561h != null) {
                n nVar3 = (n) ((FaceDetectCameraView) this.f331891a.get()).f94561h;
                nVar3.getClass();
                String str = faceCharacteristicsResult.f94412f;
                if (!nVar3.f331904a.f94591o) {
                    FaceDetectView faceDetectView8 = nVar3.f331904a;
                    if (!faceDetectView8.f94592p) {
                        lz1.i iVar4 = faceDetectView8.f94589m;
                        if (iVar4 != null && iVar4.c(faceCharacteristicsResult)) {
                            m2.e("MicroMsg.FaceDetectView", "hy: motion eat result", null);
                            FaceDetectView faceDetectView9 = nVar3.f331904a;
                            FaceDetectView.a(faceDetectView9, faceDetectView9.f94589m.d());
                            return;
                        }
                        FaceDetectView.b(nVar3.f331904a);
                        FaceDetectView faceDetectView10 = nVar3.f331904a;
                        faceDetectView10.getClass();
                        boolean z18 = x8.f182599a;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime2 - faceDetectView10.f94596t > 1500) {
                            faceDetectView10.f94596t = jElapsedRealtime2;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            FaceDetectView faceDetectView11 = nVar3.f331904a;
                            if (faceDetectView11.f94593q || !((i16 = faceCharacteristicsResult.f94411e) == 10 || i16 == 11)) {
                                if (str == null) {
                                    str = "";
                                }
                                faceDetectView11.e(str);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                m2.s("MicroMsg.FaceDetectView", "hy: already end", null);
            }
        }
    }
}
