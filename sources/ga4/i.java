package ga4;

import bv4.n0;
import com.tencent.mm.autogen.events.TranslateMessageEvent;
import dl.ez;
import ha4.f0;
import ha4.g0;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TranslateMessageEvent f236981d;

    public i(j jVar, TranslateMessageEvent translateMessageEvent) {
        this.f236981d = translateMessageEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        da4.g gVar = (da4.g) n0.c(da4.g.class);
        gVar.requireAccountInitialized();
        ez ezVar = this.f236981d.f52241g;
        String str = ezVar.f212755a;
        String str2 = ezVar.f212756b;
        String str3 = ezVar.f212757c;
        int i16 = ezVar.f212758d;
        String str4 = ezVar.f212759e;
        byte[] bArr = ezVar.f212760f;
        g0 g0Var = gVar.f209562d;
        if (g0Var.f260289e.containsKey(str3)) {
            return;
        }
        f0 f0Var = new f0(str, str2, str3, i16, str4, bArr);
        ((LinkedList) g0Var.f260288d).add(f0Var);
        g0Var.f260289e.put(str3, Integer.valueOf(f0Var.f260279j));
        g0Var.a();
    }
}
