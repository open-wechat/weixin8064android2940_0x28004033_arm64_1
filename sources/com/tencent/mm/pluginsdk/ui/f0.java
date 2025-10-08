package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class f0 implements g0 {

    /* renamed from: a */
    public final /* synthetic */ BioHelperUI f180403a;

    public f0(BioHelperUI bioHelperUI, c0 c0Var) {
        this.f180403a = bioHelperUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public int a() {
        return R.drawable.c1t;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String b() {
        return this.f180403a.getString(R.string.aio);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String c() {
        return this.f180403a.getString(R.string.aip);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String d() {
        return this.f180403a.getString(R.string.aim);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void e(int i16, int i17, Intent intent) {
        if (i17 != 2 || intent == null) {
            return;
        }
        this.f180403a.finish();
        String stringExtra = intent.getStringExtra("KFaceLoginAuthPwd");
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(x8.K0(stringExtra));
        objArr[1] = Integer.valueOf(x8.K0(stringExtra) ? 0 : stringExtra.length());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BioHelperUI", "hy: secondary check onActivityResult, do faceprint auth, authPwd is null:%b, authPwd.len:%d", objArr);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void f(Intent intent) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void g(Context context) {
        Intent intent = new Intent();
        BioHelperUI bioHelperUI = this.f180403a;
        intent.putExtra("k_user_name", bioHelperUI.f179460f);
        intent.putExtra("k_purpose", 2);
        intent.putExtra("k_need_signature", true);
        intent.putExtra("k_ticket", bioHelperUI.f179461g);
        oq4.l.n(bioHelperUI.getContext(), "facedetect", ".ui.FaceDetectUI", intent, 1025);
    }
}
