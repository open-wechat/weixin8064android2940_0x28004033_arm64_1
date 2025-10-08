package gj4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes6.dex */
public class x extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f247546a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(m mVar, Looper looper) {
        super(looper);
        this.f247546a = mVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            Objects.toString(message.obj);
        } else {
            String str = (String) message.obj;
            boolean zK0 = x8.K0(str);
            m mVar = this.f247546a;
            if (!zK0) {
                ((LinkedList) mVar.f247426d).add(str);
            }
            m.g(mVar);
        }
    }
}
