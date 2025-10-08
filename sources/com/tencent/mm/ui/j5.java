package com.tencent.mm.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.autogen.events.QueryGameMessageEvent;

/* loaded from: classes9.dex */
public class j5 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QueryGameMessageEvent f195818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f195819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GameMsgDownloadImgEvent f195820c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameIconViewTipPreference f195821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f195822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f195823f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f195824g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f195825h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f195826i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195827j;

    public j5(FindMoreFriendsUI findMoreFriendsUI, QueryGameMessageEvent queryGameMessageEvent, boolean z16, GameMsgDownloadImgEvent gameMsgDownloadImgEvent, GameIconViewTipPreference gameIconViewTipPreference, int i16, long j16, String str, boolean z17, String str2) {
        this.f195827j = findMoreFriendsUI;
        this.f195818a = queryGameMessageEvent;
        this.f195819b = z16;
        this.f195820c = gameMsgDownloadImgEvent;
        this.f195821d = gameIconViewTipPreference;
        this.f195822e = i16;
        this.f195823f = j16;
        this.f195824g = str;
        this.f195825h = z17;
        this.f195826i = str2;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        GameMsgDownloadImgEvent gameMsgDownloadImgEvent = this.f195820c;
        dl.te teVar = gameMsgDownloadImgEvent.f51712g;
        teVar.f214156a = 2;
        teVar.f214157b = str;
        gameMsgDownloadImgEvent.e();
        if (bVar == null) {
            return;
        }
        int i16 = bVar.f439713b;
        if (bVar.f439712a != 0 || (bitmap = bVar.f439715d) == null) {
            com.tencent.mm.sdk.platformtools.x3.h(new i5(this, i16));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new h5(this, bitmap, i16));
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        Bitmap bitmapO0;
        Bitmap bitmap = bVar.f439715d;
        if (bitmap == null || bitmap.isRecycled() || !this.f195819b || (bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bVar.f439715d, true, s65.x.a(this.f195827j.thisActivity(), 2.0f))) == null) {
            return null;
        }
        return bitmapO0;
    }

    @Override // xu0.h
    public void c(String str, View view) {
        com.tencent.mm.sdk.platformtools.x3.h(new g5(this));
    }
}
