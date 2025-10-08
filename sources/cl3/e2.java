package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerMagicBootsUI;

/* loaded from: classes.dex */
public final class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMagicBootsUI f24802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24803e;

    public e2(RepairerMagicBootsUI repairerMagicBootsUI, String str) {
        this.f24802d = repairerMagicBootsUI;
        this.f24803e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f24802d.getContext(), "check fail:" + this.f24803e, 1).show();
    }
}
