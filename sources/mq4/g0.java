package mq4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes7.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f306262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f306263e;

    public g0(String str, di5.a aVar) {
        this.f306262d = str;
        this.f306263e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("addOutTimeCheck task:");
        String str = this.f306262d;
        sb6.append(str);
        sb6.append(" size:");
        Map map = h0.f306266a;
        Map map2 = h0.f306266a;
        sb6.append(map2.size());
        sb6.append(", out time happen");
        m2.j("MicroMsg.WxPayUtil", sb6.toString(), null);
        map2.remove(str);
        this.f306263e.invoke();
    }
}
