package com.tencent.mm.plugin.music.model.notification;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes9.dex */
public class d implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ia3.a f141819a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f141820b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f141821c;

    public d(e eVar, ia3.a aVar, String str) {
        this.f141821c = eVar;
        this.f141819a = aVar;
        this.f141820b = str;
    }

    @Override // xu0.d
    public void a(boolean z16, Object... objArr) throws Throwable {
        ia3.a aVar = this.f141819a;
        m2.j("MicroMsg.Music.MMMusicNotification", "music.field_songAlbumUrl:%s, success:%b", aVar.field_songAlbumUrl, Boolean.valueOf(z16));
        if (z16) {
            Bitmap bitmapF = x.F(this.f141820b, null);
            if (bitmapF == null) {
                m2.e("MicroMsg.Music.MMMusicNotification", "bitmap is null, return", null);
            } else {
                vu0.a.b().o(aVar.field_songAlbumUrl, bitmapF);
                this.f141821c.f141824c.c();
            }
        }
    }
}
