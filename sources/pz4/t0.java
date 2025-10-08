package pz4;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ChatListTopLoadStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class t0 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f332013d;

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(view, "view");
        if (zBooleanValue || this.f332013d != 0) {
            if (zBooleanValue) {
                this.f332013d = System.currentTimeMillis();
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f332013d;
                this.f332013d = 0L;
                if (w0.f332019a) {
                    ChatListTopLoadStruct chatListTopLoadStruct = new ChatListTopLoadStruct();
                    chatListTopLoadStruct.f52919d = 0;
                    chatListTopLoadStruct.f52920e = (int) jCurrentTimeMillis;
                    chatListTopLoadStruct.o();
                    chatListTopLoadStruct.k();
                } else {
                    m2.j("MicroMsg.TopLoadExpReport", "no need rpt", null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
