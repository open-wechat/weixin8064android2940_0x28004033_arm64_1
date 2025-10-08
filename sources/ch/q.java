package ch;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class q extends s {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f23756f;

    public q(View view) {
        super(view);
        this.f23756f = (TextView) view.findViewById(R.id.oqh);
    }

    @Override // ch.s
    public void h(h hVar) {
        f fVar = (f) hVar;
        this.f23759d = fVar;
        this.f23756f.setText(fVar.f23727d);
    }
}
