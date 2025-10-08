package lv0;

import tq4.mg;
import tq4.og;
import wq4.mq4;

/* loaded from: classes4.dex */
public class h extends og implements mg {

    /* renamed from: a */
    public final mq4 f300835a = new mq4();

    @Override // tq4.mg
    public int getFuncId() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        return this.f300835a.toByteArray();
    }
}
