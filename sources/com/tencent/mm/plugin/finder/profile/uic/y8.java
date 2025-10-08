package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y8 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f117509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f117510b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f117511c;

    public y8(lb lbVar, FinderJumpInfo finderJumpInfo, kotlin.jvm.internal.c0 c0Var) {
        this.f117509a = lbVar;
        this.f117510b = finderJumpInfo;
        this.f117511c = c0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            lb lbVar = this.f117509a;
            long longExtra = lbVar.getIntent().getLongExtra("finder_from_feed_id", 0L);
            fk2.p5 p5Var = fk2.p5.f230556a;
            Activity context = lbVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "profile_shopwindow_link", 0, lb.C3(lbVar, this.f117510b, this.f117511c.f292771d, longExtra), false, 16, null);
        }
    }
}
