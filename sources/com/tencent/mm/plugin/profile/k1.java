package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.autogen.mmdata.rpt.UserProfileItemClickLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.d4;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f144797d;

    /* renamed from: e */
    public final /* synthetic */ int f144798e;

    /* renamed from: f */
    public final /* synthetic */ int f144799f;

    /* renamed from: g */
    public final /* synthetic */ String f144800g;

    public k1(Intent intent, int i16, int i17, String str) {
        this.f144797d = intent;
        this.f144798e = i16;
        this.f144799f = i17;
        this.f144800g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        UserProfileItemClickLogStruct userProfileItemClickLogStruct = new UserProfileItemClickLogStruct();
        Intent intent = this.f144797d;
        userProfileItemClickLogStruct.f58609d = l1.aa(intent);
        userProfileItemClickLogStruct.f58615j = intent.getIntExtra("CONTACT_INFO_UI_SUB_SOURCE", 0);
        userProfileItemClickLogStruct.f58610e = this.f144798e;
        userProfileItemClickLogStruct.f58611f = this.f144799f;
        String str = this.f144800g;
        userProfileItemClickLogStruct.f58612g = userProfileItemClickLogStruct.b(d4.COL_USERNAME, str, true);
        userProfileItemClickLogStruct.f58614i = userProfileItemClickLogStruct.b("TextStatusID", ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).sa(str), true);
        if (intent.getIntExtra("key_label_click_source", 0) > 0) {
            userProfileItemClickLogStruct.f58609d = 22L;
        }
        if (l1.aa(intent) == 60) {
            String stringExtra = intent.getStringExtra("key_text_status_comment_id");
            if (!x8.K0(stringExtra)) {
                try {
                    lf0.g gVar = new lf0.g();
                    gVar.h("from_status_comment", stringExtra);
                    userProfileItemClickLogStruct.f58620o = userProfileItemClickLogStruct.b("ExtraSourceInfo", gVar.toString(), true);
                } catch (Exception e16) {
                    m2.e("MicroMsg.SubCoreProfile", "report16055, exp=" + e16.toString(), null);
                }
            }
        }
        d3 d3Var = l1.f144839e;
        if (d3Var != null && d3Var.h1().equals(str)) {
            Boolean bool = l1.f144840f;
            if (bool == null) {
                userProfileItemClickLogStruct.f58616k = 0L;
            } else {
                userProfileItemClickLogStruct.f58616k = bool.booleanValue() ? 1L : 2L;
            }
            Boolean bool2 = l1.f144841g;
            if (bool2 == null) {
                userProfileItemClickLogStruct.f58617l = 0L;
            } else {
                userProfileItemClickLogStruct.f58617l = bool2.booleanValue() ? 1L : 2L;
            }
            userProfileItemClickLogStruct.f58618m = x8.K0(l1.f144839e.V) ? 2L : 1L;
            d3 d3Var2 = l1.f144839e;
            int i16 = d3Var2.I;
            if (i16 == 0) {
                userProfileItemClickLogStruct.f58619n = 0L;
            } else {
                userProfileItemClickLogStruct.f58619n = i16 == 1 ? 1L : 2L;
            }
            userProfileItemClickLogStruct.f58618m = x8.K0(d3Var2.V) ? 2L : 1L;
        }
        userProfileItemClickLogStruct.k();
    }
}
