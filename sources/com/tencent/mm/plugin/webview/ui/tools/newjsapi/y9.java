package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class y9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176532d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f176533e;

    /* renamed from: f */
    public final /* synthetic */ IPCString f176534f;

    public y9(gj4.j jVar, gj4.y2 y2Var, IPCString iPCString) {
        this.f176532d = jVar;
        this.f176533e = y2Var;
        this.f176534f = iPCString;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IPCString iPCString = this.f176534f;
        String str = iPCString != null ? iPCString.f64406d : null;
        gj4.y2 y2Var = this.f176533e;
        Object obj = y2Var.f247333a.get("requestName");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = y2Var.f247333a.get("requestIconUrl");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        gj4.j jVar = this.f176532d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(jVar.f247396a, 0, 0, false);
        o3Var.f198538g.setBackgroundColor(jVar.f247396a.getResources().getColor(R.color.aaw));
        View viewInflate = View.inflate(jVar.f247396a, R.layout.d9w, null);
        View viewFindViewById = viewInflate.findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(R.id.kuo);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.kup);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = viewInflate.findViewById(R.id.b3w);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = viewInflate.findViewById(R.id.lzn);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = viewInflate.findViewById(R.id.lzx);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        viewFindViewById7.setOnClickListener(new aa(o3Var, jVar, y2Var));
        viewFindViewById8.setOnClickListener(new ba(o3Var, str, jVar, y2Var));
        viewFindViewById6.setOnClickListener(new ca(o3Var, jVar, y2Var));
        ((TextView) viewFindViewById2).setText((String) obj);
        wu0.f fVar = new wu0.f();
        boolean z16 = true;
        fVar.f417282c = true;
        fVar.f417294o = R.raw.default_avatar_round;
        fVar.f417299t = true;
        vu0.a.b().h((String) obj2, (ImageView) viewFindViewById, fVar.a());
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            textView.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById6, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setTextColor(jVar.f247396a.getResources().getColor(R.color.tk));
            textView.setText(jVar.f247396a.getText(R.string.l6c));
        } else {
            textView.setVisibility(0);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber", "showRequestPhoneNumDialog", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(str);
        }
        o3Var.j(viewInflate);
        o3Var.A();
    }
}
