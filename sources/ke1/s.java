package ke1;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f288809d;

    public s(v vVar) {
        this.f288809d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f288809d;
        View view = vVar.f288818o;
        Context context = vVar.getContext();
        Object obj = u3.j.f369215a;
        view.setBackground(u3.e.b(context, R.drawable.f37619d3));
        vVar.f288812f.setTextColor(u3.f.a(vVar.getContext(), R.color.BW_0_Alpha_0_9));
        vVar.f288814h.setBackgroundColor(u3.f.a(vVar.getContext(), R.color.f35335f));
        ((Button) vVar.f288814h.findViewById(R.id.azh)).setTextColor(u3.f.a(vVar.getContext(), R.color.f35675io));
        ((Button) vVar.f288814h.findViewById(R.id.azh)).setBackground(u3.e.b(vVar.getContext(), R.drawable.f37860jk));
        ((Button) vVar.f288814h.findViewById(R.id.azg)).setTextColor(u3.f.a(vVar.getContext(), R.color.aax));
        ((Button) vVar.f288814h.findViewById(R.id.azg)).setBackground(u3.e.b(vVar.getContext(), R.drawable.f37871jy));
    }
}
