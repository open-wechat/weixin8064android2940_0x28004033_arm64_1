package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.widget.zm;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import pp2.f5;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", d4.COL_USERNAME, "Loh5/f0;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class FinderLiveWeCoinHotConstract$ViewCallback$initView$4$1 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveWeCoinHotConstract.ViewCallback f115900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zm f115901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveWeCoinHotConstract$ViewCallback$initView$4$1(FinderLiveWeCoinHotConstract.ViewCallback viewCallback, zm zmVar) {
        super(1);
        this.f115900d = viewCallback;
        this.f115901e = zmVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String finderUsername = (String) obj;
        if (finderUsername == null || finderUsername.length() == 0) {
            m2.e(this.f115901e.I, "gotoProfileCallback username:" + finderUsername, null);
        } else {
            FinderLiveWeCoinHotConstract.ViewCallback viewCallback = this.f115900d;
            if (viewCallback.f115886e != null) {
                MMActivity context = viewCallback.f115885d;
                o.g(context, "context");
                o.g(finderUsername, "finderUsername");
                Intent intent = new Intent();
                intent.putExtra("report_scene", 0);
                intent.putExtra("finder_username", finderUsername);
                intent.putExtra("key_enter_profile_type", 11);
                ((f5) n0.c(f5.class)).getClass();
                a1.f11528a.t(context, intent);
            }
        }
        return f0.f319900a;
    }
}
