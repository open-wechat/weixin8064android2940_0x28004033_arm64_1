package vm1;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f384591d;

    public d(e eVar) {
        this.f384591d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f384591d;
        int iB = (is4.a.B(eVar.f384582b) - is4.a.h(eVar.f384582b, R.dimen.cn)) - is4.a.h(eVar.f384582b, R.dimen.d7);
        if (eVar.f384584d.isShown()) {
            iB -= is4.a.b(eVar.f384582b, 48);
        }
        if (eVar.f384602q.isShown()) {
            iB -= eVar.f384602q.getWidth();
        }
        if (eVar.f384599n.isShown()) {
            iB -= is4.a.b(eVar.f384582b, 20);
        }
        if (iB > 0) {
            eVar.f384585e.setMaxWidth(iB);
        }
    }
}
