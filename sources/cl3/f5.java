package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUDRUI;

/* loaded from: classes.dex */
public final class f5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUDRUI f24815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24817f;

    public f5(RepairerUDRUI repairerUDRUI, int i16, int i17) {
        this.f24815d = repairerUDRUI;
        this.f24816e = i16;
        this.f24817f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f24815d.getContext(), "check fail errNo:" + this.f24816e + ",errCode:" + this.f24817f, 1).show();
    }
}
