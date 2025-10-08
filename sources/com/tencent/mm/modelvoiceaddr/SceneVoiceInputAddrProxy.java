package com.tencent.mm.modelvoiceaddr;

import com.tencent.mm.sdk.platformtools.a3;
import gw0.d;
import gw0.v;
import gw0.w;
import gw0.x;
import java.util.List;
import or4.b;
import or4.k;
import or4.l;
import or4.m;

/* loaded from: classes10.dex */
public class SceneVoiceInputAddrProxy extends b implements d {

    /* renamed from: i, reason: collision with root package name */
    public static SceneVoiceInputAddrProxy f67630i;

    /* renamed from: f, reason: collision with root package name */
    public d f67631f;

    /* renamed from: g, reason: collision with root package name */
    public gw0.b f67632g;

    /* renamed from: h, reason: collision with root package name */
    public final k f67633h;

    public SceneVoiceInputAddrProxy(k kVar) {
        super(kVar);
        if (kVar == null) {
            return;
        }
        this.f67633h = kVar;
        kVar.a(new w(this));
    }

    public static void create(k kVar) {
        f67630i = new SceneVoiceInputAddrProxy(kVar);
    }

    public static SceneVoiceInputAddrProxy getInstance() {
        if (f67630i == null) {
            create(new k(a3.f181960a));
        }
        return f67630i;
    }

    @Override // gw0.d
    @l
    public void cancel(boolean z16) {
        REMOTE_CALL("cancelMM", Boolean.valueOf(z16));
    }

    @m
    public void cancelMM(boolean z16) {
        if (getInstance().f67631f != null) {
            ((v) getInstance().f67631f).cancel(z16);
        }
    }

    public void connect(Runnable runnable) {
        k kVar = this.f67633h;
        if (kVar == null) {
            return;
        }
        kVar.a(runnable);
    }

    @Override // gw0.d
    @l
    public int getMaxAmplitudeRate() {
        Integer num = (Integer) REMOTE_CALL("getMaxAmplitudeRateMM", new Object[0]);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @m
    public int getMaxAmplitudeRateMM() {
        if (getInstance().f67631f != null) {
            return ((v) getInstance().f67631f).getMaxAmplitudeRate();
        }
        return 0;
    }

    @Override // gw0.d
    public void init(int i16, int i17, gw0.b bVar) {
        getInstance().f67632g = bVar;
        REMOTE_CALL("initMM", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @m
    public void initMM(int i16, int i17) {
        getInstance().f67631f = new v(i16, i17, new x(this));
    }

    public boolean isConnected() {
        k kVar = this.f67633h;
        if (kVar == null) {
            return false;
        }
        return kVar.c();
    }

    @l
    public void onErrorCli(int i16, int i17, int i18, long j16) {
        if (getInstance().f67632g != null) {
            getInstance().f67632g.f(i16, i17, i18, j16);
        }
    }

    @l
    public void onRecognizeFinishCli() {
        if (getInstance().f67632g != null) {
            getInstance().f67632g.e(0);
        }
    }

    @l
    public void onRecordFinCli() {
        if (getInstance().f67632g != null) {
            getInstance().f67632g.g();
        }
    }

    @l
    public void onResCli(String[] strArr, List<String> list) {
        if (getInstance().f67632g != null) {
            getInstance().f67632g.a(strArr, list);
        }
    }

    @Override // gw0.d
    @l
    public void setVadSAndNRation(float f16) {
        REMOTE_CALL("setVadSAndNRationMM", Float.valueOf(f16));
    }

    @m
    public void setVadSAndNRationMM(float f16) {
        if (getInstance().f67631f != null) {
            ((v) getInstance().f67631f).getClass();
        }
    }

    @Override // gw0.d
    @l
    public void start() {
        REMOTE_CALL("startMM", new Object[0]);
    }

    @m
    public void startMM() {
        if (getInstance().f67631f != null) {
            ((v) getInstance().f67631f).start();
        }
    }

    @Override // gw0.d
    @l
    public void stop(boolean z16) {
        REMOTE_CALL("stopMM", Boolean.valueOf(z16));
    }

    @m
    public void stopMM(boolean z16) {
        if (getInstance().f67631f != null) {
            ((v) getInstance().f67631f).stop(z16);
        }
    }

    @Override // gw0.d
    public void start(String str) {
        start();
    }

    @Override // gw0.d
    public void init(boolean z16, boolean z17, int i16, int i17, gw0.b bVar) {
        getInstance().f67632g = bVar;
        REMOTE_CALL("initMM", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
