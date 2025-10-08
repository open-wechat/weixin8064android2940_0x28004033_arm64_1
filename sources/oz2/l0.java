package oz2;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public final class l0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323359a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ContactEditLabel contactEditLabel, Looper looper) {
        super(looper);
        this.f323359a = contactEditLabel;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        ContactEditLabel contactEditLabel = this.f323359a;
        if (i16 != 6001) {
            if (i16 != 6002) {
                com.tencent.mm.sdk.platformtools.m2.s(contactEditLabel.f134716e, "unknow message. what is:%d", Integer.valueOf(i16));
                return;
            } else {
                ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
                return;
            }
        }
        y yVar = contactEditLabel.B;
        if (yVar != null) {
            yVar.s();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
