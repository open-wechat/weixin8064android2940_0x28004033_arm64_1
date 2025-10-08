package com.tencent.mm.plugin.profile;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;

/* loaded from: classes7.dex */
public class r0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f144867a;

    public r0(l lVar) {
        this.f144867a = lVar;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        m2.j("MicroMsg.NewContactWidgetNormal", "username:%s mRoomId:%s succ:%s", str, this.f144867a.f144811q, Boolean.valueOf(z16));
    }
}
