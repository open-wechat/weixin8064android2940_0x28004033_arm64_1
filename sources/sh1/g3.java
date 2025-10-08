package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;

/* loaded from: classes7.dex */
public final class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f356236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f356237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356238g;

    public g3(SelectContactUI selectContactUI, String str, Intent intent, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f356235d = selectContactUI;
        this.f356236e = str;
        this.f356237f = intent;
        this.f356238g = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InstantiationException {
        int[] iArr = SelectContactUI.f87428y;
        SelectContactUI selectContactUI = this.f356235d;
        String str = this.f356236e;
        ph1.u uVar = null;
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            ph1.u uVar2 = objNewInstance instanceof ph1.u ? (ph1.u) objNewInstance : null;
            if (uVar2 != null) {
                uVar2.initAdapter(selectContactUI, this.f356237f);
                uVar = uVar2;
            }
        } catch (ClassNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectContactUI", e16, "", new Object[0]);
        }
        ah0.v.V(new f3(uVar, selectContactUI, this.f356238g, str));
    }
}
