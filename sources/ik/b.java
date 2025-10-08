package ik;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements n3 {

    /* renamed from: d */
    public final /* synthetic */ c f270555d;

    public b(c cVar) {
        this.f270555d = cVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        o.g(it, "it");
        this.f270555d.f270556k.invoke(Boolean.FALSE);
        return false;
    }
}
