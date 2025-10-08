package bh3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PrepareBindXMailUI f15989d;

    public f3(PrepareBindXMailUI prepareBindXMailUI) {
        this.f15989d = prepareBindXMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        PrepareBindXMailUI prepareBindXMailUI = this.f15989d;
        intent.putExtra("rawUrl", prepareBindXMailUI.f145709p);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.n(prepareBindXMailUI, "webview", ".ui.tools.WebViewUI", intent, com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX);
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
