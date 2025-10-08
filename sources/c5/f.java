package c5;

import androidx.profileinstaller.ProfileInstallReceiver;

/* loaded from: classes11.dex */
public class f implements h {

    /* renamed from: a */
    public final /* synthetic */ ProfileInstallReceiver f19585a;

    public f(ProfileInstallReceiver profileInstallReceiver) {
        this.f19585a = profileInstallReceiver;
    }

    @Override // c5.h
    public void a(int i16, Object obj) {
        if (i16 == 6 || i16 == 7 || i16 == 8) {
        }
        this.f19585a.setResultCode(i16);
    }
}
