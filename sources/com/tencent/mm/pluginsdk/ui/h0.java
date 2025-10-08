package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class h0 implements g0 {

    /* renamed from: a */
    public int f180412a;

    /* renamed from: b */
    public final /* synthetic */ BioHelperUI f180413b;

    public h0(BioHelperUI bioHelperUI, c0 c0Var) {
        this.f180413b = bioHelperUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public int a() {
        return R.drawable.btr;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String b() {
        return this.f180413b.getString(R.string.ais);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String c() {
        return this.f180413b.getString(R.string.air);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public String d() {
        return this.f180413b.getString(R.string.ain);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void e(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            BioHelperUI bioHelperUI = this.f180413b;
            if (i16 == 1024 && intent != null) {
                String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
                x8.K0(stringExtra);
                if (!x8.K0(stringExtra)) {
                    stringExtra.length();
                }
                Intent intent2 = new Intent();
                intent2.putExtra("VoiceLoginAuthPwd", stringExtra);
                intent2.putExtra("KVoiceHelpCode", bioHelperUI.f179464m);
                bioHelperUI.setResult(-1, intent2);
            }
            bioHelperUI.finish();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void f(Intent intent) {
        if (intent == null) {
            return;
        }
        this.f180412a = intent.getIntExtra("kscene_type", 73);
    }

    @Override // com.tencent.mm.pluginsdk.ui.g0
    public void g(Context context) {
        Intent intent = new Intent();
        intent.putExtra("kscene_type", this.f180412a);
        BioHelperUI bioHelperUI = this.f180413b;
        intent.putExtra("Kusername", bioHelperUI.f179460f);
        intent.putExtra("Kvertify_key", bioHelperUI.f179461g);
        oq4.l.n(context, "voiceprint", ".ui.VoiceLoginUI", intent, 1024);
    }
}
