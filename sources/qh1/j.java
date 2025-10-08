package qh1;

import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewPcDeviceUI f336994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f336995e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(NewPcDeviceUI newPcDeviceUI, ih1.d dVar) {
        super(1);
        this.f336994d = newPcDeviceUI;
        this.f336995e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ue.e.e(new i(((Boolean) obj).booleanValue(), this.f336994d, this.f336995e));
        return f0.f319900a;
    }
}
