package ce5;

import android.util.Printer;
import java.util.List;

/* loaded from: classes11.dex */
public class o implements Printer {

    /* renamed from: d, reason: collision with root package name */
    public int f23292d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f23293e;

    public o(p pVar, List list) {
        this.f23293e = list;
    }

    @Override // android.util.Printer
    public void println(String str) {
        if (this.f23292d > 1) {
            this.f23293e.add(str.trim());
        }
        this.f23292d++;
    }
}
