package kl4;

import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;
import y45.u1;

/* loaded from: classes9.dex */
public class b implements u1 {

    /* renamed from: a */
    public final /* synthetic */ WelabAppInfoUI f291327a;

    public b(WelabAppInfoUI welabAppInfoUI) {
        this.f291327a = welabAppInfoUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        jl4.a aVar = this.f291327a.f177888f;
        int i16 = aVar.field_Switch;
        if (i16 == 2) {
            aVar.field_Switch = 1;
        } else if (i16 == 1) {
            aVar.field_Switch = 2;
        }
    }
}
