package hf3;

import aw0.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dm.n;
import gb0.e1;
import hb0.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k extends i {

    /* renamed from: h, reason: collision with root package name */
    public final n f261276h;

    /* renamed from: i, reason: collision with root package name */
    public String f261277i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(jf3.a msgDbItem) {
        super(msgDbItem);
        o.g(msgDbItem, "msgDbItem");
        this.f261276h = new n();
        this.f261277i = "";
    }

    @Override // hf3.a
    public void a(int i16) {
        if (x8.K0(this.f261276h.field_mediaId)) {
            return;
        }
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        m2.ga().f(this.f261277i, null);
        i.e(this, i16, 0, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoMsgTask", "c2c pre download video task cancel: msgSvrId:" + this.f261273f + ", msgId:" + this.f261272e.getMsgId(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01fd  */
    @Override // hf3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            Method dump skipped, instructions count: 818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hf3.k.c():void");
    }
}
