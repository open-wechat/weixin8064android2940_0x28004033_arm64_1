package fg;

import android.os.Handler;
import com.tencent.magicbrush.MBRuntime;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f228810d;

    public g(h hVar, e eVar) {
        this.f228810d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f228810d;
        synchronized (hVar.f228814a) {
            if (hVar.f228814a.f30017a != 0) {
                MBRuntime mBRuntime = hVar.f228814a;
                float[] fArrNativeGetCurrentFps = mBRuntime.nativeGetCurrentFps(mBRuntime.f30017a);
                a aVar = hVar.f228816c;
                float f16 = fArrNativeGetCurrentFps[0];
                aVar.f228768a = f16;
                aVar.f228769b = fArrNativeGetCurrentFps[1];
                int i16 = (int) fArrNativeGetCurrentFps[2];
                aVar.f228770c = i16;
                int i17 = (int) fArrNativeGetCurrentFps[3];
                aVar.f228771d = i17;
                aVar.f228772e = fArrNativeGetCurrentFps[4];
                int i18 = (int) fArrNativeGetCurrentFps[5];
                aVar.f228773f = i18;
                int i19 = (int) fArrNativeGetCurrentFps[6];
                aVar.f228774g = i19;
                f fVar = hVar.f228828o;
                fVar.f228800c += i16;
                fVar.f228801d += i17;
                fVar.f228803f += i18;
                fVar.f228804g += i19;
                if (hVar.f228824k) {
                    int i26 = hVar.f228825l + 1;
                    hVar.f228825l = i26;
                    if (i26 > hVar.f228826m) {
                        hVar.f228825l = 1;
                        if (hVar.f228827n) {
                            fVar.f228799b = 0;
                            fVar.f228798a = 0;
                        }
                    }
                    if (f16 < hVar.f228821h) {
                        fVar.f228799b++;
                    }
                    int size = ((LinkedList) hVar.f228822i).size();
                    int i27 = hVar.f228819f;
                    if (size >= i27 && i27 > 0) {
                        float f17 = (hVar.f228816c.f228768a * i27) + hVar.f228820g;
                        float f18 = hVar.f228823j;
                        if (f17 < f18) {
                            hVar.f228828o.f228798a++;
                        }
                        hVar.f228823j = f18 - ((Float) ((LinkedList) hVar.f228822i).remove()).floatValue();
                    }
                    ((LinkedList) hVar.f228822i).add(Float.valueOf(hVar.f228816c.f228768a));
                    hVar.f228823j += hVar.f228816c.f228768a;
                }
            }
        }
        h hVar2 = this.f228810d;
        Handler handler = hVar2.f228817d;
        if (handler != null) {
            handler.postDelayed(hVar2.f228818e, 1000L);
        }
    }
}
