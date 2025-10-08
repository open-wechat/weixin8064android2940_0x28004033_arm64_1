package com.tencent.mm.plugin.profile.half_screen;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class r implements pv0.m {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f144761a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144762b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f144763c;

    /* renamed from: d */
    public final /* synthetic */ List f144764d;

    /* renamed from: e */
    public final /* synthetic */ List f144765e;

    /* renamed from: f */
    public final /* synthetic */ String f144766f;

    public r(WeakReference weakReference, kotlin.jvm.internal.h0 h0Var, di5.l lVar, List list, List list2, String str) {
        this.f144761a = weakReference;
        this.f144762b = h0Var;
        this.f144763c = lVar;
        this.f144764d = list;
        this.f144765e = list2;
        this.f144766f = str;
    }

    @Override // pv0.m
    public void a(boolean z16, LinkedList imgInfoList) {
        kotlin.jvm.internal.o.g(imgInfoList, "imgInfoList");
        m2.j("MicroMsg.ModImageDescriptionUI", "upload cdn finish, succeed:%s", Boolean.valueOf(z16));
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).B(new q(this.f144764d, imgInfoList, this.f144765e, this.f144766f, this.f144762b, this.f144761a, this.f144763c));
            return;
        }
        Activity activity = (Activity) this.f144761a.get();
        if (activity == null) {
            return;
        }
        r3 r3Var = (r3) this.f144762b.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        s65.a1.f(new o(activity));
        this.f144763c.invoke(Boolean.FALSE);
    }
}
