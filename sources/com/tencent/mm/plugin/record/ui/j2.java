package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import oh3.f3;
import wq4.zk0;

/* loaded from: classes4.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f146202d;

    /* renamed from: e */
    public final /* synthetic */ int f146203e;

    /* renamed from: f */
    public final /* synthetic */ TranslateMessageResultEvent f146204f;

    /* renamed from: g */
    public final /* synthetic */ TranslateHelper$2 f146205g;

    public j2(TranslateHelper$2 translateHelper$2, String str, int i16, TranslateMessageResultEvent translateMessageResultEvent) {
        this.f146205g = translateHelper$2;
        this.f146202d = str;
        this.f146203e = i16;
        this.f146204f = translateMessageResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean zFind;
        String str = this.f146202d;
        TranslateMessageResultEvent translateMessageResultEvent = this.f146204f;
        TranslateHelper$2 translateHelper$2 = this.f146205g;
        try {
            f3 f3VarA = translateHelper$2.f146118d.a(new Integer(str).intValue());
            int i17 = this.f146203e;
            if (i17 != 0) {
                if (i17 == 3) {
                    Context context = translateHelper$2.f146118d.f146213a;
                    tw4.e1.S(context, context.getResources().getString(R.string.b6n));
                } else if (i17 != 5) {
                    Context context2 = translateHelper$2.f146118d.f146213a;
                    tw4.e1.S(context2, context2.getResources().getString(R.string.b6c));
                }
                translateHelper$2.f146118d.f146214b.notifyDataSetChanged();
                return;
            }
            String str2 = translateMessageResultEvent.f52244g.f213100c;
            x8.n(str2);
            f3VarA.f319689f = str2;
            String str3 = translateMessageResultEvent.f52244g.f213104g;
            if (str3 == null) {
                str3 = "";
            }
            x8.n(str3);
            f3VarA.f319690g = str3;
            byte[] bArr = translateMessageResultEvent.f52244g.f213105h;
            if (bArr == null) {
                bArr = new byte[0];
            }
            f3VarA.f319691h = new com.tencent.mm.protobuf.g(bArr);
            f3VarA.f319692i = translateMessageResultEvent.f52244g.f213106i;
            f3VarA.f319688e = 2;
            translateHelper$2.f146118d.f146214b.notifyDataSetChanged();
            k2 k2Var = translateHelper$2.f146118d;
            if (!k2Var.f146216d || (i16 = f3VarA.f319687d + 1) >= k2Var.f146215c.f146120a.size()) {
                return;
            }
            String strSubstring = ((zk0) translateHelper$2.f146118d.f146215c.f146120a.get(i16)).f416081f;
            if (x8.K0(strSubstring)) {
                zFind = false;
            } else {
                int iIndexOf = strSubstring.indexOf(58);
                if (iIndexOf != -1) {
                    strSubstring = strSubstring.substring(iIndexOf + 1);
                }
                zFind = com.tencent.mm.sdk.platformtools.k2.j() ? k2.f146209h.matcher(strSubstring).find() : k2.f146210i.matcher(strSubstring).find();
            }
            if (zFind) {
                x3.h(new i2(this, i16));
            }
        } catch (Exception e16) {
            Object[] objArr = new Object[3];
            boolean z16 = x8.f182599a;
            objArr[0] = str != null ? str : "";
            objArr[1] = e16.getClass().getSimpleName();
            objArr[2] = e16.getMessage();
            m2.e("MicroMsg.TranslateHelper", "translateListener id:%s Exception:%s %s", objArr);
        }
    }
}
