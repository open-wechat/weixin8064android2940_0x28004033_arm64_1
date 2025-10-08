package com.tencent.mm.storage;

import java.util.Map;

/* loaded from: classes7.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f183787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(y0 y0Var) {
        super(0);
        this.f183787d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Map mapO = d2.o(this.f183787d);
        if (mapO == null || com.tencent.mm.sdk.platformtools.x8.K0((String) mapO.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            return "";
        }
        String str = (String) mapO.get(".msg.appmsg.mmreader.notify_msg.title");
        if (str == null) {
            str = "";
        }
        int i16 = 0;
        String str2 = "";
        while (i16 < 11) {
            StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.notify_msg.msg.item");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            sb6.append(".content");
            String str3 = (String) mapO.get(sb6.toString());
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                break;
            }
            str2 = str2 + str3;
            i16++;
        }
        return str.concat(":") + str2;
    }
}
