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
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju0.a f418570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f418571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f418572f;

    public b(ju0.a aVar, String str, Context context) {
        this.f418570d = aVar;
        this.f418571e = str;
        this.f418572f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strP;
        String appId;
        String strM;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandFakeNativeMvvmView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w0 w0Var = new w0();
        w0Var.f275967k = 1096;
        ju0.a aVar = this.f418570d;
        String str = aVar.f284139o;
        if (str != null) {
            w0Var.f275968l = str;
        }
        w0Var.f275950a = this.f418571e;
        zm4.d dVar = aVar.f284133f;
        String str2 = "";
        if (dVar == null || (strP = dVar.p()) == null) {
            strP = "";
        }
        w0Var.f275960f = strP;
        w0Var.f275956d = -1;
        zm4.d dVar2 = aVar.f284133f;
        if (dVar2 == null || (appId = dVar2.getAppId()) == null) {
            appId = "";
        }
        w0Var.f275952b = appId;
        w0Var.P = aVar.f284138n;
        if (!TextUtils.isEmpty(w0Var.f275968l)) {
            w0Var.f275968l += ':';
            w0Var.f275968l += aVar.f284138n + ':' + aVar.f284140p;
        }
        int i16 = aVar.f284138n;
        int i17 = 1;
        if (i16 != 1 && i16 != 2) {
            i17 = (i16 == 3 || i16 == 4) ? 2 : 0;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 6;
        zm4.d dVar3 = aVar.f284133f;
        if (dVar3 != null && (strM = dVar3.m()) != null) {
            str2 = strM;
        }
        appBrandLaunchReferrer.f72898h = str2;
        w0Var.f275969m = i17;
        String str3 = String.format("%s:%s", Arrays.copyOf(new Object[]{aVar.f284139o, aVar.f284140p}, 2));
        o.f(str3, "format(...)");
        w0Var.f275970n = str3;
        w0Var.f275975s = appBrandLaunchReferrer;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f418572f, w0Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingAppBrandFakeNativeMvvmView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
