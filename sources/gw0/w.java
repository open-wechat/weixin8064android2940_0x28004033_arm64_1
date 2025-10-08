package gw0;

import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class w implements Runnable {
    public w(SceneVoiceInputAddrProxy sceneVoiceInputAddrProxy) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("SceneVoiceInputAddrProxy", "remote service connected", null);
    }
}
