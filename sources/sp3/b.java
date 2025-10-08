package sp3;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI;
import g70.f;
import h70.j;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pp4.u;

/* loaded from: classes.dex */
public final class b extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ BaseSettingPermissionUI f357907d;

    public b(BaseSettingPermissionUI baseSettingPermissionUI) {
        this.f357907d = baseSettingPermissionUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initDesc$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = 101L;
        userPrivacySettingClientReportStruct.k();
        ((f) ((j) n0.c(j.class))).getClass();
        u.g(this.f357907d);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initDesc$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        ds5.setColor(this.f357907d.getContext().getResources().getColor(R.color.a5));
    }
}
