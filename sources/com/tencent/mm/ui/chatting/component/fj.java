package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.ui.chatting.viewitems.kq;
import dl.hz;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class fj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TranslateMessageResultEvent f187385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f187386g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TranslateComponent$2 f187387h;

    public fj(TranslateComponent$2 translateComponent$2, int i16, String str, TranslateMessageResultEvent translateMessageResultEvent, String str2) {
        this.f187387h = translateComponent$2;
        this.f187383d = i16;
        this.f187384e = str;
        this.f187385f = translateMessageResultEvent;
        this.f187386g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        kq kqVar = kq.NoTransform;
        String str = this.f187384e;
        TranslateComponent$2 translateComponent$2 = this.f187387h;
        int i16 = this.f187383d;
        if (i16 != 0) {
            if (i16 == 3) {
                tw4.e1.S(translateComponent$2.f186937d.f186947d.g(), translateComponent$2.f186937d.f186947d.q().getString(R.string.b6n));
            } else if (i16 != 5) {
                tw4.e1.S(translateComponent$2.f186937d.f186947d.g(), translateComponent$2.f186937d.f186947d.q().getString(R.string.b6c));
            }
            translateComponent$2.f186937d.i0(com.tencent.mm.sdk.platformtools.x8.E1(str), kqVar);
            translateComponent$2.f186937d.f186947d.G();
            return;
        }
        cj cjVar = translateComponent$2.f186937d;
        long jE1 = com.tencent.mm.sdk.platformtools.x8.E1(str);
        cjVar.getClass();
        HashMap map = cj.f187202v;
        if (!(map.get(Long.valueOf(jE1)) == null ? false : ((Boolean) map.get(Long.valueOf(jE1))).booleanValue())) {
            hz hzVar = this.f187385f.f52244g;
            if (hzVar.f213099b.equals(hzVar.f213100c)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TranslateComponent", "translateListener callback id: %s, original text equal  translated text", str);
                translateComponent$2.f186937d.i0(com.tencent.mm.sdk.platformtools.x8.E1(str), kqVar);
                return;
            }
        }
        cj cjVar2 = translateComponent$2.f186937d;
        cjVar2.f187208m++;
        cjVar2.i0(com.tencent.mm.sdk.platformtools.x8.E1(str), kq.Transformed);
        cj cjVar3 = translateComponent$2.f186937d;
        long jE12 = com.tencent.mm.sdk.platformtools.x8.E1(str);
        cjVar3.getClass();
        cjVar3.f187203e.a(new ej(cjVar3, this.f187386g, jE12));
    }
}
