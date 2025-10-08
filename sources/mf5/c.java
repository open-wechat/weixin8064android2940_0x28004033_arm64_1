package mf5;

import al4.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wevision2.modules.ocr.TextRecognizer;

/* loaded from: classes4.dex */
public class c implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        synchronized (e.class) {
            if (e.f304845a && e.f304847c != null) {
                m2.j("MicroMsg.WordDetectModHelper", "releaseWordDetect", null);
                g gVar = e.f304847c;
                gVar.getClass();
                m2.j("MicroMsg.WeChatPicTranslateManager", "destroyOcrEnv", null);
                synchronized (gVar.f4169b) {
                    TextRecognizer textRecognizer = gVar.f4168a;
                    if (textRecognizer != null) {
                        textRecognizer.destroy();
                    }
                    gVar.f4168a = null;
                }
                e.f304847c = null;
                e.f304845a = false;
            }
        }
    }
}
