package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.ContentValues;
import java.util.List;
import wq4.cg;

/* loaded from: classes4.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f78783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a4 f78784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f78785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(di5.l lVar, a4 a4Var, di5.l lVar2) {
        super(1);
        this.f78783d = lVar;
        this.f78784e = a4Var;
        this.f78785f = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        cg cgVar = (cg) obj;
        di5.l lVar = this.f78783d;
        if (cgVar == null) {
            lVar.invoke("get contact fail response is null");
        } else {
            h21.c5.f258142b.getClass();
            List list = null;
            try {
                byte[] byteArray = cgVar.toByteArray();
                ContentValues contentValues = new ContentValues();
                contentValues.put("CONTENT_KEY_BATCH_SYNC_SCENE", (Integer) 107);
                contentValues.put("CONTENT_KEY_BATCH_SYNC_PROTO", byteArray);
                com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().insert(h21.c5.f258141a, contentValues);
                z16 = true;
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaAttrsContentResolver", "batchUpdateWithProto insert failed", null);
                z16 = false;
            }
            if (z16) {
                List listA = h21.c5.f258142b.a(this.f78784e.f74272c, new String[0]);
                if (listA != null) {
                    this.f78785f.invoke(listA);
                    list = listA;
                }
                if (list == null) {
                    lVar.invoke("get contact fail");
                }
            } else {
                lVar.invoke("update contacts fail");
            }
        }
        return oh5.f0.f319900a;
    }
}
