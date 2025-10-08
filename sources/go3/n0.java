package go3;

import android.content.Context;
import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import dl.eo;

/* loaded from: classes9.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f254952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PayAuthNativeEvent f254953e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f254954f;

    public n0(p pVar, Context context, PayAuthNativeEvent payAuthNativeEvent) {
        this.f254954f = pVar;
        this.f254952d = context;
        this.f254953e = payAuthNativeEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        eo eoVar;
        if (this.f254952d == null || (eoVar = this.f254953e.f51957h) == null) {
            return;
        }
        int i16 = eoVar.f212726a;
        p pVar = this.f254954f;
        if (i16 == 1) {
            pVar.z(true);
        } else if (i16 == 2) {
            pVar.z(false);
        }
    }
}
