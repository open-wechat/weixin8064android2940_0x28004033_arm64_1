package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public class u2 implements Continuation {

    /* renamed from: d */
    public final /* synthetic */ v2 f77232d;

    public u2(v2 v2Var) {
        this.f77232d = v2Var;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        boolean z16 = obj instanceof e80.g1;
        v2 v2Var = this.f77232d;
        if (!z16) {
            b3 b3Var = v2Var.f77246d;
            JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = b3Var.f76884e;
            jsApiChooseImage$ChooseResult.f76802d = 0;
            b3Var.finishProcess(jsApiChooseImage$ChooseResult);
            return;
        }
        e80.g1 g1Var = (e80.g1) obj;
        Intent intent = new Intent();
        intent.putExtra("key_new_sight_media_opt_code", g1Var.f219660c);
        intent.putExtra("key_new_sight_image_path", g1Var.a() != null ? g1Var.a().f219648b : null);
        v2Var.f77246d.mmOnActivityResult(4, g1Var.f219659b, intent);
        v2Var.f77246d.f76893q.add(Integer.valueOf(g1Var.f219658a));
    }
}
