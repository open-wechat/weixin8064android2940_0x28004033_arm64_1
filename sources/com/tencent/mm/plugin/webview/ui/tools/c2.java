package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import wq4.jj5;
import wq4.zl4;

/* loaded from: classes6.dex */
public class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jj5 f173977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f173978e;

    public c2(SDKOAuthUI sDKOAuthUI, jj5 jj5Var) {
        this.f173978e = sDKOAuthUI;
        this.f173977d = jj5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "fillNewOauthPage click CreateAvatar", null);
        SDKOAuthUI sDKOAuthUI = this.f173978e;
        Intent intent = new Intent(sDKOAuthUI, (Class<?>) CreateAvatarUI.class);
        intent.putExtra("0", sDKOAuthUI.f173663e);
        intent.putExtra("default_fileid", sDKOAuthUI.f173680y);
        jj5 jj5Var = this.f173977d;
        zl4 zl4Var = jj5Var.f402460y;
        if (zl4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(zl4Var.f416169e)) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, jj5Var.f402460y.f416169e);
        }
        sDKOAuthUI.startActivityForResult(intent, 6);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
