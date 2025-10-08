package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f172932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f172933e;

    public k2(u2 u2Var, b3 b3Var) {
        this.f172932d = u2Var;
        this.f172933e = b3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/model/OauthMultiAccountMgr$OauthDialog$enableAddNewAvatarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        u2 u2Var = this.f172932d;
        intent.putExtra("0", u2Var.f173073j);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, u2Var.f173074k);
        Context context = u2Var.f173064a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.mmSetOnActivityResultCallback(new j2(this.f172933e, activity));
        }
        oq4.l.v(activity, ".plugin.webview.ui.tools.CreateAvatarUI", intent, 204);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/model/OauthMultiAccountMgr$OauthDialog$enableAddNewAvatarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
