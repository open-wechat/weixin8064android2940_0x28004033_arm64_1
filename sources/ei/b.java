package ei;

import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ii.a f221363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f221364e;

    public b(e eVar, ii.a aVar) {
        this.f221364e = eVar;
        this.f221363d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f221364e;
        Toast toast = new Toast(eVar.f221366a);
        toast.setDuration(1);
        toast.setGravity(16, 0, 0);
        toast.setView(LayoutInflater.from(eVar.f221366a).inflate(R.layout.cgq, (ViewGroup) null));
        toast.show();
        Looper.myQueue().addIdleHandler(new a(this, toast));
    }
}
