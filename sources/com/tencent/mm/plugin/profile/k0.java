package com.tencent.mm.plugin.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.mmdata.rpt.NewFriendAssistActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;

/* loaded from: classes7.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f144794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f144795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f144796f;

    public k0(l lVar, Context context, long j16) {
        this.f144796f = lVar;
        this.f144794d = context;
        this.f144795e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        Context context = this.f144794d;
        if (context instanceof Activity) {
            intent = ((Activity) context).getIntent();
        }
        if (!intent.hasExtra("Contact_Conversation_IsFromNewFriendToProfile")) {
            m2.j("MicroMsg.NewContactWidgetNormal", "doReportClick , is no from new friend add.", null);
            return;
        }
        NewFriendAssistActionStruct newFriendAssistActionStruct = new NewFriendAssistActionStruct();
        long j16 = this.f144795e;
        newFriendAssistActionStruct.f56771h = j16;
        newFriendAssistActionStruct.f56767d = intent.getBooleanExtra("Contact_Conversation_IsSelfSendAdd", false) ? 1L : 2L;
        newFriendAssistActionStruct.f56769f = intent.getBooleanExtra("Contact_Conversation_Isexpired", false) ? 2L : 1L;
        newFriendAssistActionStruct.f56770g = intent.getIntExtra("Contact_Scene", 0);
        newFriendAssistActionStruct.f56768e = intent.getBooleanExtra("Contact_Conversation_IsContact", false) ? 1L : 2L;
        newFriendAssistActionStruct.f56772i = newFriendAssistActionStruct.b(d4.COL_USERNAME, this.f144796f.f144802e.h1(), true);
        newFriendAssistActionStruct.k();
        m2.j("MicroMsg.NewContactWidgetNormal", "24723 type_ = " + newFriendAssistActionStruct.f56767d + ",status_ = " + newFriendAssistActionStruct.f56768e + ",is_expired_ = " + newFriendAssistActionStruct.f56769f + ",source_ = " + newFriendAssistActionStruct.f56770g + ",action = " + j16, null);
    }
}
