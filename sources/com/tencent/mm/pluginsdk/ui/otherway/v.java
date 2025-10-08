package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public class v implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public ResolveInfo f180591d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f180592e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f180593f;

    /* renamed from: g, reason: collision with root package name */
    public String f180594g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f180595h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f180596i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f180597m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f180598n;

    /* renamed from: o, reason: collision with root package name */
    public Intent f180599o;

    public v(ResolveInfo resolveInfo, CharSequence charSequence, boolean z16, boolean z17, boolean z18) {
        this.f180591d = resolveInfo;
        this.f180592e = charSequence;
        this.f180595h = z16;
        this.f180596i = z17;
        this.f180597m = z18;
    }

    public boolean a(Object obj) {
        ResolveInfo resolveInfo;
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        ResolveInfo resolveInfo2 = vVar.f180591d;
        if (resolveInfo2 == null || (resolveInfo = this.f180591d) == null || !resolveInfo2.activityInfo.packageName.equals(resolveInfo.activityInfo.packageName)) {
            return vVar.f180595h && this.f180595h;
        }
        return true;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
