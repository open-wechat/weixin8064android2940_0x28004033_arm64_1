package h81;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f259777d;

    public b(f fVar, String str) {
        this.f259777d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(a3.f181960a, this.f259777d, 0).show();
    }
}
