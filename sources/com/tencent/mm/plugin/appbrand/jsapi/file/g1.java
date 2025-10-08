package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import wq4.ao0;

/* loaded from: classes8.dex */
public class g1 implements c93.b {

    /* renamed from: a */
    public final /* synthetic */ h1 f76289a;

    public g1(h1 h1Var) {
        this.f76289a = h1Var;
    }

    @Override // c93.b
    public void a(List list) {
        fa1.a aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MultiTaskInfo multiTaskInfo = (MultiTaskInfo) it.next();
            if (multiTaskInfo != null && multiTaskInfo.field_type == 4 && multiTaskInfo.field_data != null) {
                ao0 ao0Var = new ao0();
                try {
                    ao0Var.parseFrom(multiTaskInfo.field_data);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOpenDocument", "handleMultiTaskInfoClicked", th6);
                }
                String string = ao0Var.getString(4);
                boolean z16 = x8.f182599a;
                if (string == null) {
                    string = "";
                }
                if (string.equals(com.tencent.mm.app.z.f51272c) && (aVar = this.f76289a.f76294h) != null) {
                    aVar.c0("");
                }
            }
        }
    }
}
