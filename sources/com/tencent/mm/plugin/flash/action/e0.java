package com.tencent.mm.plugin.flash.action;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f128931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f128932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f128933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionProcessLayout f128934g;

    public e0(FaceFlashActionProcessLayout faceFlashActionProcessLayout, boolean z16, JSONObject jSONObject, String str) {
        this.f128934g = faceFlashActionProcessLayout;
        this.f128931d = z16;
        this.f128932e = jSONObject;
        this.f128933f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/action/FaceFlashActionProcessLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FaceFlashActionProcessLayout.f128891t;
        boolean z16 = this.f128931d;
        m2.j("MicroMsg.FaceFlashActionProcessLayout", "click retry btn, canRetry\uff1a%s", Boolean.valueOf(z16));
        FaceFlashActionProcessLayout faceFlashActionProcessLayout = this.f128934g;
        if (z16) {
            faceFlashActionProcessLayout.f128892d.P6();
        } else {
            FaceFlashActionUI faceFlashActionUI = faceFlashActionProcessLayout.f128892d;
            JSONObject jSONObject = this.f128932e;
            faceFlashActionUI.L6(jSONObject);
            if (mq2.a.d(jSONObject)) {
                if (x8.K0(this.f128933f)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 3, 0);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23269, 1, 3, 1);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/flash/action/FaceFlashActionProcessLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
