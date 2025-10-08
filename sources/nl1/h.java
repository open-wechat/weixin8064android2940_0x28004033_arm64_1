package nl1;

import android.os.Message;
import java.util.LinkedList;
import java.util.Map;
import ol1.x;

/* loaded from: classes7.dex */
public final class h implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f312659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Message f312660b;

    public h(Map.Entry entry, Message message) {
        this.f312659a = entry;
        this.f312660b = message;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((x) nVar).Ig((LinkedList) this.f312659a.getValue(), this.f312660b.arg1 == 1);
        return false;
    }
}
