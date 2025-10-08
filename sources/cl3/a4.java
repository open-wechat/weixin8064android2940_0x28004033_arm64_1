package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerResDownloadUI;

/* loaded from: classes.dex */
public final class a4 implements au0.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResDownloadUI f24750d;

    public a4(RepairerResDownloadUI repairerResDownloadUI) {
        this.f24750d = repairerResDownloadUI;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        au0.g event = (au0.g) obj;
        kotlin.jvm.internal.o.g(event, "event");
        RepairerResDownloadUI repairerResDownloadUI = this.f24750d;
        repairerResDownloadUI.e.append("========================\n");
        repairerResDownloadUI.e.append("netSceneAction:" + event.f9196a + " errType:" + event.f9197b + " errCode:" + event.f9198c + '\n');
        ah0.v.V(new z3(repairerResDownloadUI));
    }
}
