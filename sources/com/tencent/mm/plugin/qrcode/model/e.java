package com.tencent.mm.plugin.qrcode.model;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.app.p7;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.scanner.h1;
import go3.p;
import wq4.sz2;

/* loaded from: classes9.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Intent f145736d;

    /* renamed from: e */
    public final /* synthetic */ q20.k f145737e;

    /* renamed from: f */
    public final /* synthetic */ int f145738f;

    /* renamed from: g */
    public final /* synthetic */ int f145739g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f145740h;

    /* renamed from: i */
    public final /* synthetic */ Context f145741i;

    public e(Intent intent, q20.k kVar, int i16, int i17, Bundle bundle, Context context) {
        this.f145736d = intent;
        this.f145737e = kVar;
        this.f145738f = i16;
        this.f145739g = i17;
        this.f145740h = bundle;
        this.f145741i = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q20.k kVar = this.f145737e;
        j0 j0Var = (j0) kVar;
        String str = ((sz2) j0Var.f67210e.f66621b.f66604a).f410301g;
        Intent intent = this.f145736d;
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str);
        intent.putExtra("rawUrl", j0Var.S());
        int i17 = this.f145738f;
        if (p.u(i17)) {
            intent.putExtra("stastic_scene", 13);
        } else if (i17 == 1) {
            intent.putExtra("stastic_scene", 14);
        } else {
            intent.putExtra("stastic_scene", 11);
        }
        intent.putExtra("pay_channel", o.a(this.f145739g));
        intent.putExtra("geta8key_session_id", j0Var.Q());
        intent.putExtra("geta8key_cookie", j0Var.M());
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        o.g(intent, kVar, this.f145740h);
        ((p7) h1.a()).z(intent, this.f145741i);
    }
}
