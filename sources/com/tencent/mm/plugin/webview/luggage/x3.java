package com.tencent.mm.plugin.webview.luggage;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.HashSet;
import wq4.gx6;

/* loaded from: classes6.dex */
public final class x3 extends b93.v {

    /* renamed from: x */
    public final e0 f172654x;

    /* renamed from: y */
    public final gx6 f172655y;

    /* renamed from: z */
    public String f172656z;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        hashSet.add("webpageTitle");
        hashSet.add("hide_option_menu");
        hashSet.add("translate_webview");
        hashSet.add("srcUsername");
        hashSet.add("srcDisplayname");
        hashSet.add("mode");
        hashSet.add("KTemplateId");
        hashSet.add("KPublisherId");
        hashSet.add("KOpenArticleSceneFromScene");
        String KTmplSubScene = com.tencent.mm.ui.x2.f199138g;
        kotlin.jvm.internal.o.f(KTmplSubScene, "KTmplSubScene");
        hashSet.add(KTmplSubScene);
        hashSet.add("pay_channel");
        hashSet.add("key_download_restrict");
        hashSet.add("key_wallet_region");
        hashSet.add("key_function_id");
        String KTmplItemShowType = com.tencent.mm.ui.x2.f199141j;
        kotlin.jvm.internal.o.f(KTmplItemShowType, "KTmplItemShowType");
        hashSet.add(KTmplItemShowType);
        hashSet.add("geta8key_scene");
        hashSet.add("ad_ux_info_for_jsapi_pay");
        hashSet.add("key_menu_hide_expose");
        hashSet.add("webviewCurrentProcess");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(e0 page, s83.c adapter) {
        Bundle extras;
        super(adapter);
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f172654x = page;
        gx6 gx6Var = new gx6();
        this.f172655y = gx6Var;
        Intent intent = adapter.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).ya(extras, gx6Var);
    }

    @Override // b93.b
    public void B(boolean z16) {
        j();
        super.B(z16);
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        j();
        return super.U(i16, z16);
    }

    @Override // b93.b, b93.e
    public void j() {
        e0 e0Var = this.f172654x;
        gx6 gx6Var = this.f172655y;
        try {
            gx6Var.set(1, e0Var.s());
            gx6Var.set(4, e0Var.t());
            MultiTaskInfo multiTaskInfo = this.f13397a;
            if (multiTaskInfo == null) {
                return;
            }
            multiTaskInfo.field_data = gx6Var.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebMultiTaskHelper", "onMenuMultiTaskSelected error, ex = " + e16.getMessage(), null);
        }
    }

    @Override // b93.b
    public boolean w() {
        return true;
    }

    @Override // b93.b
    public boolean x() {
        return this.f172654x.n();
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        Intent intent;
        super.y(i16, str);
        s83.c cVar = this.f13431d;
        MultiTaskInfo multiTaskInfo = (cVar == null || (intent = cVar.getIntent()) == null) ? null : (MultiTaskInfo) intent.getParcelableExtra("KMutilTaskInfo");
        if (multiTaskInfo != null) {
            this.f13397a = multiTaskInfo;
        }
    }
}
