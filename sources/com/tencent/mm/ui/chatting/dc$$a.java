package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.wework.api.IWWAPI;
import com.tencent.wework.api.WWAPIFactory;
import com.tencent.wework.api.model.WWMediaMiniProgram;

/* loaded from: classes7.dex */
public final /* synthetic */ class dc$$a implements kc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WWMediaMiniProgram f188471a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f188472b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f188473c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f188474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f188475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IWWAPI.WWAppType f188476f;

    public /* synthetic */ dc$$a(WWMediaMiniProgram wWMediaMiniProgram, String str, String str2, int i16, Context context, IWWAPI.WWAppType wWAppType) {
        this.f188471a = wWMediaMiniProgram;
        this.f188472b = str;
        this.f188473c = str2;
        this.f188474d = i16;
        this.f188475e = context;
        this.f188476f = wWAppType;
    }

    public final void a(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[1];
        }
        WWMediaMiniProgram wWMediaMiniProgram = this.f188471a;
        wWMediaMiniProgram.f204158h = bArr;
        if (bArr.length > 1048576) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "miniProgram.hdImageData.length > 1M", null);
            wWMediaMiniProgram.f204158h = new byte[1];
        }
        wWMediaMiniProgram.f204160j = this.f188472b;
        wWMediaMiniProgram.f204153c = this.f188473c;
        wWMediaMiniProgram.f204161k = this.f188474d;
        int length = wWMediaMiniProgram.f204158h.length;
        WWAPIFactory.a(this.f188475e).a(wWMediaMiniProgram, this.f188476f);
    }
}
