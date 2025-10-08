package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f75288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f75289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f75290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f75291g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75292h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, Context context, String str2, Bitmap bitmap, kb1.z zVar) {
        super(0);
        this.f75288d = str;
        this.f75289e = context;
        this.f75290f = str2;
        this.f75291g = bitmap;
        this.f75292h = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wd1.h1(0, this.f75288d, this.f75289e.getResources().getString(R.string.a07), this.f75290f, this.f75291g, false, "", 0));
        this.f75292h.setSelectListItem(arrayList);
        return oh5.f0.f319900a;
    }
}
