package wz4;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import j11.w0;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju0.b f418573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f418574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f418575f;

    public c(ju0.b bVar, String str, Context context) {
        this.f418573d = bVar;
        this.f418574e = str;
        this.f418575f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strP;
        String appId;
        String strM;
        zm4.e eVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandMvvmView$onUpdateViewModel$1$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w0 w0Var = new w0();
        ju0.b bVar = this.f418573d;
        w0Var.f275967k = bVar.f284153r;
        String str = bVar.f284151p;
        if (str != null) {
            w0Var.f275968l = str;
        }
        w0Var.f275950a = this.f418574e;
        zm4.d dVar = bVar.f284145g;
        String str2 = "";
        if (dVar == null || (strP = dVar.p()) == null) {
            strP = "";
        }
        w0Var.f275960f = strP;
        zm4.d dVar2 = bVar.f284145g;
        int i16 = 0;
        w0Var.f275954c = (dVar2 == null || (eVarR = dVar2.r()) == null) ? 0 : eVarR.getType();
        w0Var.f275956d = -1;
        zm4.d dVar3 = bVar.f284145g;
        if (dVar3 == null || (appId = dVar3.getAppId()) == null) {
            appId = "";
        }
        w0Var.f275952b = appId;
        w0Var.P = bVar.f284150o;
        if (!TextUtils.isEmpty(w0Var.f275968l)) {
            w0Var.f275968l += ':';
            w0Var.f275968l += bVar.f284150o + ':' + bVar.f284152q;
        }
        int i17 = bVar.f284150o;
        if (i17 == 1 || i17 == 2) {
            i16 = 1;
        } else if (i17 == 3 || i17 == 4) {
            i16 = 2;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 6;
        zm4.d dVar4 = bVar.f284145g;
        if (dVar4 != null && (strM = dVar4.m()) != null) {
            str2 = strM;
        }
        appBrandLaunchReferrer.f72898h = str2;
        w0Var.f275969m = i16;
        String str3 = String.format("%s:%s", Arrays.copyOf(new Object[]{bVar.f284151p, bVar.f284152q}, 2));
        o.f(str3, "format(...)");
        w0Var.f275970n = str3;
        w0Var.f275975s = appBrandLaunchReferrer;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f418575f, w0Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandMvvmView$onUpdateViewModel$1$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
