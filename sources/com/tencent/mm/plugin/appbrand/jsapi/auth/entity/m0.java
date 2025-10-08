package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import wd1.h1;

/* loaded from: classes8.dex */
public final class m0 implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Context f75054a;

    /* renamed from: b, reason: collision with root package name */
    public final MMUserAvatarInfo f75055b;

    /* renamed from: c, reason: collision with root package name */
    public final String f75056c;

    /* renamed from: d, reason: collision with root package name */
    public final n f75057d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f75058e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicInteger f75059f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75060g;

    /* renamed from: h, reason: collision with root package name */
    public l f75061h;

    /* renamed from: i, reason: collision with root package name */
    public o55.r f75062i;

    public m0(Context context, MMUserAvatarInfo mUserAvatarInfo, String scope, n mListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mUserAvatarInfo, "mUserAvatarInfo");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(mListener, "mListener");
        this.f75054a = context;
        this.f75055b = mUserAvatarInfo;
        this.f75056c = scope;
        this.f75057d = mListener;
        ArrayList arrayList = new ArrayList();
        this.f75058e = arrayList;
        this.f75059f = new AtomicInteger(mUserAvatarInfo.f75002g);
        this.f75060g = je.a.a(this);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = mUserAvatarInfo.f74999d;
        int size = arrayList3.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = arrayList3.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            MMUserAvatarInfo.MMUserAvatarItem mMUserAvatarItem = (MMUserAvatarInfo.MMUserAvatarItem) obj;
            String str = mMUserAvatarItem.f75011e;
            String str2 = mMUserAvatarItem.f75013g;
            int i17 = mMUserAvatarItem.f75010d;
            arrayList2.add(new h1(0, str, str2, scope, mUserAvatarInfo.f75002g == i17, mMUserAvatarItem.f75012f, i17));
        }
        arrayList.addAll(arrayList2);
        e(this.f75058e);
        this.f75057d.a(m.f75049e);
    }

    public static final void c(m0 m0Var, Intent intent) {
        m0Var.getClass();
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra(d4.COL_ID, -1);
        String stringExtra = intent.getStringExtra("nickname");
        String stringExtra2 = intent.getStringExtra("avatarurl");
        ArrayList arrayList = m0Var.f75058e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((h1) it.next()).f390666f = false;
        }
        String str = m0Var.f75056c;
        kotlin.jvm.internal.o.d(stringExtra2);
        arrayList.add(new h1(0, stringExtra, "", str, null, true, stringExtra2, intExtra));
        m0Var.f75057d.a(m.f75051g);
        m0Var.e(arrayList);
        m2.j("WxaUserInfoListOperationController", "mmOnActivityResult nickname=" + stringExtra + " avatarurl=" + stringExtra2, null);
    }

    public static final void d(m0 m0Var, int i16, Intent intent) {
        m0Var.getClass();
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra(d4.COL_ID, -1);
        String stringExtra = intent.getStringExtra("nickname");
        String stringExtra2 = intent.getStringExtra("avatarurl");
        kotlin.jvm.internal.o.d(stringExtra2);
        String stringExtra3 = intent.getStringExtra("desc");
        if (intExtra == -1) {
            return;
        }
        ArrayList arrayList = m0Var.f75058e;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        h1 h1Var = (h1) obj;
        h1Var.f390662b = stringExtra;
        h1Var.f390667g = stringExtra2;
        h1Var.f390663c = stringExtra3;
        m0Var.e(arrayList);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p
    public void a(h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f75059f.set(item.f390668h);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p
    public void b(View view, int i16, int i17, int i18) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        o55.r rVar = new o55.r(view.getContext());
        this.f75062i = rVar;
        if (i16 == 0) {
            return;
        }
        rVar.g(view, i16, 0L, new k0(view), new l0(this, i16), i17, i18);
    }

    public final void e(ArrayList arrayList) {
        this.f75057d.b(arrayList);
        n nVar = this.f75057d;
        MMUserAvatarInfo mMUserAvatarInfo = this.f75055b;
        boolean z16 = mMUserAvatarInfo.f75000e;
        boolean z17 = mMUserAvatarInfo.f75001f <= arrayList.size();
        String str = mMUserAvatarInfo.f75006n;
        if (str == null) {
            str = "";
        }
        String str2 = mMUserAvatarInfo.f75005m;
        nVar.c(z16, z17, str, str2 == null ? "" : str2, new j0(this));
    }
}
