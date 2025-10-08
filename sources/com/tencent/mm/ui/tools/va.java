package com.tencent.mm.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class va implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f197468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f197469b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197470c;

    public va(ShowVideoUI showVideoUI, String str, Context context) {
        this.f197470c = showVideoUI;
        this.f197468a = str;
        this.f197469b = context;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "save video now video path %s out path %s", this.f197468a, str2);
        ((rd5.t0) rd5.t0.f344539d).D(new ua(this));
        mt4.c.f(str2, this.f197470c.getContext());
        if (this.f197470c.getIntent().hasExtra("jumpChat")) {
            ql3.f.INSTANCE.c(25464, 27, 0, 4);
        }
        ShowVideoUI showVideoUI = this.f197470c;
        if (showVideoUI.f196981r) {
            aw0.t2 t2VarG = aw0.b3.g(showVideoUI.f196979p);
            if (t2VarG == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteVideoPlayUI", "save video", null);
                return;
            }
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
            if (i8VarCh != null) {
                v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
                v40.a[] aVarArr = v40.a.f378199d;
                ((u40.u) wVar).sa(i8VarCh, 2, str2);
                ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Ca(i8VarCh.V0(), i8VarCh.getMsgId(), 2);
            }
        }
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteVideoPlayUI", "save video now video path %s out path %s", this.f197468a, str2);
        Context context = this.f197469b;
        co.a.makeText(context, context.getString(R.string.k7a), 1).show();
    }
}
