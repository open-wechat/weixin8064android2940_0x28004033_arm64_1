package qo;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f338305d;

    public a(b bVar) {
        this.f338305d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m2.j("MicroMsg.SafeDismissDialog", "run on hijack runnable", null);
            this.f338305d.f338306d.run();
        } catch (Exception e16) {
            m2.e("MicroMsg.SafeDismissDialog", "protect : " + e16.getMessage(), null);
        }
    }
}
