package com.tencent.mm.plugin.profile.half_screen;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144714d;

    /* renamed from: e */
    public final /* synthetic */ Activity f144715e;

    /* renamed from: f */
    public final /* synthetic */ List f144716f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(kotlin.jvm.internal.h0 h0Var, Activity activity, List list) {
        super(0);
        this.f144714d = h0Var;
        this.f144715e = activity;
        this.f144716f = list;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.ModImageDescriptionUI", "loading show", null);
        Activity activity = this.f144715e;
        this.f144714d.f292782d = tw4.e1.P(activity, activity.getString(R.string.yv), activity.getString(this.f144716f.isEmpty() ? R.string.n_2 : R.string.bcs), true, true, null);
        return oh5.f0.f319900a;
    }
}
