package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;

/* loaded from: classes6.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.o f135041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j6 f135043f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(com.tencent.mm.plugin.lite.api.o oVar, String str, j6 j6Var) {
        super(2);
        this.f135041d = oVar;
        this.f135042e = str;
        this.f135043f = j6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d6 d6Var = (d6) obj2;
        com.tencent.mm.plugin.lite.api.o oVar = this.f135041d;
        if (zBooleanValue) {
            String str = this.f135042e;
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppSendVideoMessage", "doShare, thumbPath is empty", null);
                oVar.a("sendFileMessage fail, illegal video");
            } else if (d6Var != null) {
                j6 j6Var = this.f135043f;
                j6Var.getClass();
                j6Var.f135096a = d6Var;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppSendVideoMessage", "doShare, fail since video illegal", null);
            oVar.a("sendFileMessage fail, fail since video illegal");
        }
        return oh5.f0.f319900a;
    }
}
