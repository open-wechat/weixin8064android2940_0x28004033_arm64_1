package cg3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes7.dex */
public class u implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewBizInfoSettingUI f23701d;

    public u(NewBizInfoSettingUI newBizInfoSettingUI) {
        this.f23701d = newBizInfoSettingUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f23701d.f145133u = true;
    }
}
