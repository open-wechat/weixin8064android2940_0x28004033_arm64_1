package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class gi implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f100948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tw4.h4 f100949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderItem f100950c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f100951d;

    public gi(AppCompatActivity appCompatActivity, tw4.h4 h4Var, FinderItem finderItem, di5.l lVar) {
        this.f100948a = appCompatActivity;
        this.f100949b = h4Var;
        this.f100950c = finderItem;
        this.f100951d = lVar;
    }

    @Override // ds2.x
    public final void a(boolean z16, String str, Bundle bundle) {
        kotlin.jvm.internal.o.g(bundle, "<anonymous parameter 2>");
        hi hiVar = hi.f101066a;
        if (!z16) {
            hi.b(hiVar);
            return;
        }
        AppCompatActivity appCompatActivity = this.f100948a;
        if (str == null) {
            str = "";
        }
        String str2 = this.f100949b.f367670z;
        kotlin.jvm.internal.o.f(str2, "getWebUrl(...)");
        hi.a(hiVar, appCompatActivity, str, str2, this.f100950c, this.f100951d);
    }
}
