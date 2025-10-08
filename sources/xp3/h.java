package xp3;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.y0;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingPermissionView f425858d;

    public h(SettingPermissionView settingPermissionView) {
        this.f425858d = settingPermissionView;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        String string;
        SettingPermissionView settingPermissionView = this.f425858d;
        TextView textView = settingPermissionView.f152129i;
        if (textView == null) {
            o.o("mItemStatusTextView");
            throw null;
        }
        r4 r4Var = settingPermissionView.f152130m;
        if (r4Var == null) {
            o.o("mmkv");
            throw null;
        }
        if (r4Var.getBoolean(settingPermissionView.getBusiness(), settingPermissionView.a(settingPermissionView.getPermission(), settingPermissionView.getBusiness()))) {
            string = "";
        } else {
            Context context = settingPermissionView.f152125e;
            if (context == null) {
                o.o("mContext");
                throw null;
            }
            string = context.getString(R.string.ivr);
        }
        textView.setText(string);
    }
}
